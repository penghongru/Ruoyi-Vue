#!/bin/bash

# 获取当前用户 UID/GID（假设为 1001）
export CURRENT_UID=$(id -u)
export CURRENT_GID=$(id -g)

# 创建目录并设置所有者
mkdir -p ./server/{logs,uploadPath}
sudo chown -R ${CURRENT_UID}:${CURRENT_GID} ./server

# 构建镜像
docker-compose build --no-cache

# 启动容器
CURRENT_UID=$(id -u) CURRENT_GID=$(id -g) docker-compose up -d