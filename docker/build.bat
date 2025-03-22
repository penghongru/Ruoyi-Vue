copy "..\ruoyi-admin\target\ruoyi-admin.jar" ".\jar\ruoyi-admin.jar"
copy "..\sql\*sql" ".\db\"
xcopy "..\ruoyi-ui\dist\" ".\html\" /E /Y
docker-compose build
pause