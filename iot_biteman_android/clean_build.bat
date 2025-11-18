@echo off
echo ========================================
echo 清理并重新构建项目
echo ========================================
echo.

echo [1/5] 停止Gradle守护进程...
call gradlew --stop

echo.
echo [2/5] 清理项目...
call gradlew clean

echo.
echo [3/5] 清理构建缓存...
rmdir /s /q .gradle 2>nul
rmdir /s /q build 2>nul
rmdir /s /q app\build 2>nul

echo.
echo [4/5] 清理Gradle缓存中的transforms...
rmdir /s /q %USERPROFILE%\.gradle\caches\transforms-3 2>nul
rmdir /s /q %USERPROFILE%\.gradle\caches\transforms-2 2>nul

echo.
echo [5/5] 重新构建项目...
call gradlew assembleDebug

echo.
echo ========================================
echo 构建完成!
echo ========================================
pause

