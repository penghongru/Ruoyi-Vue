# 后端二开规则

## 1. 业务扩展推荐
- 新业务建议在 `ruoyi-business` 模块开发，便于升级和维护。
- 通用功能建议抽取到 `ruoyi-common`，系统相关放 `ruoyi-system`。

## 2. Controller 开发
- Controller 建议放在 `com.ruoyi.business.controller` 包下。
- 命名规范：业务+Controller（如：UserOrderController）。
- 使用 `@RestController`，接口风格统一返回 Result/Response 对象。
- 路径建议加 `/api/business/` 前缀，便于前端区分。

## 3. Service 层
- Service 建议放在 `com.ruoyi.business.service`。
- 命名规范：业务+Service（如：UserOrderService）。
- 业务逻辑尽量写在 Service，Controller 只做参数校验和转发。

## 4. Mapper 层
- Mapper 建议放在 `com.ruoyi.business.mapper`。
- 命名规范：业务+Mapper（如：UserOrderMapper）。
- 建议使用 MyBatis-Plus，简化 CRUD。

## 5. 配置扩展
- 全局配置在 `application.yml`，模块配置可用 `application-xxx.yml`。
- 敏感信息用环境变量或加密配置。

## 6. 权限与安全
- 权限注解用 `@PreAuthorize`，与前端权限码保持一致。
- 统一异常处理，返回标准错误码和信息。

## 7. 命名与规范
- 包名小写，类名大驼峰，方法小驼峰。
- 重要类、方法需加注释，说明用途和参数。
- 统一使用 Lombok 简化实体类。

## 8. 常见二开场景
- 新增业务模块：business/controller + service + mapper + entity
- 扩展系统功能：system/ 下按模块扩展
- 集成第三方：推荐新建 platform/ 或 wechat/ 子模块
- 新增定时任务：quartz/ 下新建 Job 类并配置

---

如需更详细的二开示例，可参考已有业务模块实现。 