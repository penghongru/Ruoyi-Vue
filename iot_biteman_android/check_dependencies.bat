@echo off
echo ========================================
echo 检查项目依赖
echo ========================================
echo.

echo 正在生成依赖报告...
echo.

echo [1/3] 检查Kotlin依赖版本...
call gradlew :app:dependencies --configuration debugRuntimeClasspath | findstr "kotlin-stdlib"

echo.
echo [2/3] 检查error_prone_annotations版本...
call gradlew :app:dependencies --configuration debugRuntimeClasspath | findstr "error_prone_annotations"

echo.
echo [3/3] 生成完整依赖树到文件...
call gradlew :app:dependencies --configuration debugRuntimeClasspath > dependencies_report.txt
echo 依赖树已保存到: dependencies_report.txt

echo.
echo ========================================
echo 检查完成!
echo ========================================
pause

