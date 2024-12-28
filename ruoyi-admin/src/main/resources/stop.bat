@echo off
chcp 65001 >null
setlocal enabledelayedexpansion
set  port=8080
for /f "tokens=1-5" %%a in ('netstat -ano ^| find ":%port%"') do (
	taskkill /f /pid %%e >null
	echo %port%已被关闭
	pause
	exit
)
echo 没有找到%port%端口的任务
pause
