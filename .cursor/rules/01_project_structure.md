# 项目结构与模块说明

本项目为基于若依（RuoYi）前后端分离架构的二次开发基座，目录结构如下：

## 顶层目录
- ruoyi-ui/         # 前端 Vue 项目
- ruoyi-admin/      # 后端主控模块（Spring Boot）
- ruoyi-business/   # 业务扩展模块（推荐自定义业务放此）
- ruoyi-system/     # 系统管理模块（用户、角色、权限等）
- ruoyi-common/     # 通用工具与基础类库
- ruoyi-framework/  # 框架核心（安全、配置、拦截器等）
- ruoyi-generator/  # 代码生成模块
- ruoyi-quartz/     # 定时任务模块
- ruoyi-platform/   # 平台扩展模块
- ruoyi-wechat/     # 微信相关模块
- sql/              # 数据库脚本
- doc/              # 项目文档

## 前端主要目录（ruoyi-ui/src）
- views/        # 页面视图
- components/   # 通用组件
- api/          # 前端接口定义
- router/       # 路由配置
- store/        # 状态管理
- utils/        # 工具方法

## 后端主要目录（以 ruoyi-admin 为例）
- src/main/java/com/ruoyi/   # Java 源码
- src/main/resources/        # 配置文件、资源文件

## 业务扩展推荐
- 后端业务建议放在 ruoyi-business 模块，便于升级和维护。
- 前端业务页面建议放在 views/business/ 下，API 放在 api/business/ 下。

## 主要扩展点
- 前端：页面、组件、API、路由、权限指令
- 后端：Controller、Service、Mapper、配置、拦截器、定时任务、第三方集成

---

后续规则文档将详细说明各模块的二开方式与最佳实践。 