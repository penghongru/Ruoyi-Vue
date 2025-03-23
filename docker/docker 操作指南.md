### 项目初始化部署
1. 首先在 windows 环境下, 在 docker 目录下执行 build.bat, 构建 docker-compose 的基础文件
2. 将 docker 目录下的内容上传至服务器的 /www/wwwroot/docker 下
3. 运行 ./deploy.sh 脚本, 项目即部署成功

### 项目更新

##### 更新后端

1. 重新构建后端项目 执行 mvn clean package
2. 将项目打包文件 admin.jar 上传至服务器的 /www/wwwroot/workspace/docker/jar 目录下
3. 在 /www/wwwroot/workspace/docker 目录下执行指令
    ```shell
    # 停止并删除指定容器
    docker-compose stop hongru-server
    docker-compose rm -f hongru-server
    
    # 重新构建镜像并启动容器（仅针对带 build 配置的服务）
    docker-compose up -d --build hongru-server
    ```

##### 更新前端

1. 重新打包前端项目, 在 ruoyi-ui 目录下执行 npm run build:prod
2. 将 dist 目录下的文件上传至服务器的 /www/wwwroot/workspace/docker/html 目录下
3. 在 /www/wwwroot/workspace/docker 目录下执行指令
   ```shell
   # 停止并删除指定容器
   docker-compose stop hongru-nginx
   docker-compose rm -f hongru-nginx

   # 重新构建镜像并启动容器（仅针对带 build 配置的服务）
   docker-compose up -d --build hongru-nginx
   ```
