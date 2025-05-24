# 代码风格与命名规范

## 前端（Vue/JS）
- 变量、方法：小驼峰（userName, getUserList）
- 组件、类名：大驼峰（UserTable, OrderForm）
- 文件/页面：小写+中划线（user-list.vue）
- 常量：全大写下划线（API_BASE_URL）
- 注释：重要逻辑、接口、组件需加注释，推荐 JSDoc 风格
- 统一使用 ESLint 规范，自动格式化（Prettier）

## 后端（Java）
- 包名：全小写（com.ruoyi.business）
- 类名：大驼峰（UserOrderController）
- 方法、变量：小驼峰（getUserList, userName）
- 常量：全大写下划线（USER_STATUS_ACTIVE）
- SQL 表名：下划线分隔小写（user_order）
- 注释：类、方法、复杂逻辑需加注释，推荐 JavaDoc 风格
- 统一使用 IDEA/VSCode 格式化，缩进4空格

## 其他约定
- 前后端接口命名保持一致，见名知意
- 目录结构清晰，按功能/模块分层
- 代码提交前建议自查格式和注释

---

如需详细风格示例，可参考项目内已有代码实现。 