#!/bin/bash

# 创建目录并设置所有者
mkdir -p ./server/{logs,uploadPath}
sudo chmod 777 -R ./server

# 构建镜像
docker-compose build --no-cache

# 启动容器
CURRENT_UID=$(id -u) CURRENT_GID=$(id -g) docker-compose up -d
