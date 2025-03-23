#!/bin/bash

# 创建目录并设置所有者
mkdir -p ./server/{logs,uploadPath}
sudo chmod 777 -R ./server


# 构建镜像
docker-compose build --no-cache

# 停止运行中的容器
docker-compose down

# 启动容器
docker-compose up -d
