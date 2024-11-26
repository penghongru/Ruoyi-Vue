@echo off
start C:\workspace\jdk\bin\javaw  -Xmx1024M -Xms256M  -Dspring.config.location=C:\workspace\server\application.yml -jar C:\workspace\server\ruoyi-admin.jar
exit
