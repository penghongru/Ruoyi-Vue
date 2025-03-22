@echo off
chcp 65001 > nul
title 自动化构建脚本（实时显示版）

:: 初始化路径
set "DOCKER_DIR=%~dp0"
set "PROJECT_ROOT=%DOCKER_DIR%..\"
set "FRONTEND_DIR=%PROJECT_ROOT%ruoyi-ui"
set "BACKEND_JAR=%PROJECT_ROOT%ruoyi-admin\target\ruoyi-admin.jar"
set "HTML_SRC=%FRONTEND_DIR%\dist\"

:: 清理旧标志文件
del "%DOCKER_DIR%backend_done.flag" 2>nul
del "%DOCKER_DIR%frontend_done.flag" 2>nul

:: 启动后端编译（独立窗口）
echo 启动后端编译...
start "后端编译窗口" cmd /k "cd /d "%PROJECT_ROOT%" && (echo [%time%] 后端编译中... & mvn -T 4 clean package -Dmaven.test.skip=true) && (echo done > "%DOCKER_DIR%backend_done.flag") || (echo [ERROR] 后端编译失败！ & pause)"

:: 启动前端编译（独立窗口）
echo 启动前端编译...
start "前端编译窗口" cmd /k "cd /d "%FRONTEND_DIR%" && (echo [%time%] 前端编译中... & npm run build:prod -- --parallel) && (echo done > "%DOCKER_DIR%frontend_done.flag") || (echo [ERROR] 前端编译失败！ & pause)"

:: 超时检测循环（每5秒检查一次）
set TIMEOUT=1800
set COUNTER=0
:check
timeout /t 5 >nul
set /a COUNTER+=5
if %COUNTER% geq %TIMEOUT% (
    echo [ERROR] 编译超时！请检查前端/后端窗口的输出
    pause
    exit /b 1
)
if not exist "%DOCKER_DIR%backend_done.flag" goto check
if not exist "%DOCKER_DIR%frontend_done.flag" goto check

:: 后续步骤
echo 编译完成，开始复制构建产物...
copy "%BACKEND_JAR%" "%DOCKER_DIR%jar\" || (echo [ERROR] 复制JAR失败；pause；exit 1)
xcopy "%HTML_SRC%" "%DOCKER_DIR%html\" /E /Y || (echo [ERROR] 复制前端资源失败；pause；exit 1)
if not exist "%DOCKER_DIR%db\" mkdir "%DOCKER_DIR%db"
copy "%PROJECT_ROOT%sql\*.sql" "%DOCKER_DIR%db\" || (echo [ERROR] 复制SQL文件失败；pause；exit 1)

docker-compose build --no-cache
pause