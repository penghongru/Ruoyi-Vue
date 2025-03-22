#!/bin/bash
# 自动化构建脚本（实时显示版）

# 初始化路径
DOCKER_DIR=$(dirname "$0")
PROJECT_ROOT=$(realpath "$DOCKER_DIR/..")
FRONTEND_DIR="$PROJECT_ROOT/ruoyi-ui"
BACKEND_JAR="$PROJECT_ROOT/ruoyi-admin/target/ruoyi-admin.jar"
HTML_SRC="$FRONTEND_DIR/dist"

# 清理旧标志文件
rm -f "$DOCKER_DIR/backend_done.flag" "$DOCKER_DIR/frontend_done.flag"

# 并行执行编译任务
compile_backend() {
    echo "启动后端编译..."
    (cd "$PROJECT_ROOT" && {
        echo "[$(date +%T)] 后端编译中..."
        mvn -T 4 clean package -Dmaven.test.skip=true
        if [ $? -eq 0 ]; then
            touch "$DOCKER_DIR/backend_done.flag"
        else
            echo "[ERROR] 后端编译失败！"
            exit 1
        fi
    }) | tee "$DOCKER_DIR/backend_build.log" &
}

compile_frontend() {
    echo "启动前端编译..."
    (cd "$FRONTEND_DIR" && {
        echo "[$(date +%T)] 前端编译中..."
        npm run build:prod -- --parallel
        if [ $? -eq 0 ]; then
            touch "$DOCKER_DIR/frontend_done.flag"
        else
            echo "[ERROR] 前端编译失败！"
            exit 1
        fi
    }) | tee "$DOCKER_DIR/frontend_build.log" &
}

# 启动编译任务
compile_backend
compile_frontend

# 超时检测（30分钟）
TIMEOUT=1800
start_time=$(date +%s)
while true; do
    current_time=$(date +%s)
    elapsed=$((current_time - start_time))

    if [ $elapsed -ge $TIMEOUT ]; then
        echo "[ERROR] 编译超时！请检查日志文件："
        echo "后端日志: $DOCKER_DIR/backend_build.log"
        echo "前端日志: $DOCKER_DIR/frontend_build.log"
        exit 1
    fi

    if [ -f "$DOCKER_DIR/backend_done.flag" ] && [ -f "$DOCKER_DIR/frontend_done.flag" ]; then
        break
    fi
    sleep 5
done

# 复制构建产物
echo "编译完成，开始复制构建产物..."
mkdir -p "$DOCKER_DIR/jar" || { echo "[ERROR] 创建jar目录失败"; exit 1; }
cp "$BACKEND_JAR" "$DOCKER_DIR/jar/" || { echo "[ERROR] 复制JAR失败"; exit 1; }

mkdir -p "$DOCKER_DIR/html" || { echo "[ERROR] 创建html目录失败"; exit 1; }
rsync -a --delete "$HTML_SRC/" "$DOCKER_DIR/html/" || { echo "[ERROR] 同步前端资源失败"; exit 1; }

mkdir -p "$DOCKER_DIR/db" || { echo "[ERROR] 创建db目录失败"; exit 1; }
cp "$PROJECT_ROOT/sql/"*.sql "$DOCKER_DIR/db/" || { echo "[ERROR] 复制SQL文件失败"; exit 1; }

# 执行Docker构建
docker-compose build --no-cache