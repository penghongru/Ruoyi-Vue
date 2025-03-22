@echo off
chcp 65001 > nul
title 自动化构建脚本
set PYTHONIOENCODING=utf-8
set JAVA_TOOL_OPTIONS=-Dfile.encoding=UTF-8

:: 初始化路径
set "DOCKER_DIR=%~dp0"
set "PROJECT_ROOT=%DOCKER_DIR%..\"
set "FRONTEND_DIR=%PROJECT_ROOT%ruoyi-ui"
set "BACKEND_JAR=%PROJECT_ROOT%ruoyi-admin\target\ruoyi-admin.jar"
set "HTML_SRC=%FRONTEND_DIR%\dist\"

:: 清理旧标志文件
del "%DOCKER_DIR%backend_done.flag" 2>nul
del "%DOCKER_DIR%frontend_done.flag" 2>nul

:: 并行启动编译任务
echo 启动后端编译...
start "后端编译" cmd /c "cd /d "%PROJECT_ROOT%" && mvn clean package -Dmaven.test.skip=true > "%DOCKER_DIR%backend.log" 2>&1 && (echo done > "%DOCKER_DIR%backend_done.flag" || exit 1)"

echo 启动前端编译...
start "前端编译" cmd /c "cd /d "%FRONTEND_DIR%" && npm run build:prod > "%DOCKER_DIR%frontend.log" 2>&1 && (echo done > "%DOCKER_DIR%frontend_done.flag" || exit 1)"

:: 超时检测循环
set TIMEOUT=1800
set COUNTER=0
:check
timeout /t 5 >nul
set /a COUNTER+=5
if %COUNTER% geq %TIMEOUT% (
    echo [ERROR] 编译超时！请检查日志：backend.log 和 frontend.log
    pause
    exit /b 1
)
if not exist "%DOCKER_DIR%backend_done.flag" goto check
if not exist "%DOCKER_DIR%frontend_done.flag" goto check

:: 后续步骤
echo 复制构建产物...
copy "%BACKEND_JAR%" "%DOCKER_DIR%jar\" || (echo [ERROR] 复制 JAR 失败；pause；exit 1)
xcopy "%HTML_SRC%" "%DOCKER_DIR%html\" /E /Y || (echo [ERROR] 复制前端资源失败；pause；exit 1)

:: 复制 SQL 文件到 db 目录
if not exist "%DOCKER_DIR%db\" mkdir "%DOCKER_DIR%db"
copy "%PROJECT_ROOT%sql\*.sql" "%DOCKER_DIR%db\" || (
    echo [ERROR] 复制 SQL 文件失败！请检查路径：%PROJECT_ROOT%sql\
    pause
    exit /b 1
)

:: 构建docker-compose
docker-compose build
pause