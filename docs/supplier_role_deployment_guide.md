# 供应商角色功能部署指南

## 🎯 功能概述

本功能实现了供应商角色的完整管理体系，包括：

- 供应商角色创建和权限配置
- 用户与供应商的关联管理
- 数据权限控制（采购单、采购分析）
- 专门的供应商用户管理界面

## 📋 部署步骤

### 1. 数据库初始化

```sql
-- 执行初始化脚本
mysql -u root -p your_database < sql/supplier_role_init.sql
```

**脚本内容包括：**

- 创建 `sys_user_supplier` 用户供应商关联表
- 创建"供应商"角色
- 添加供应商用户管理菜单
- 配置基础菜单权限

### 2. 后端代码部署

**编译顺序（重要）：**

```bash
# 1. 编译并安装 common 模块
mvn install -pl ruoyi-common

# 2. 编译并安装 system 模块
mvn install -pl ruoyi-system

# 3. 编译并安装 framework 模块
mvn install -pl ruoyi-framework

# 4. 编译 admin 模块
mvn compile -pl ruoyi-admin
```

**新增文件清单：**

- `ruoyi-common/src/main/java/com/ruoyi/common/annotation/SupplierDataScope.java`
- `ruoyi-common/src/main/java/com/ruoyi/common/utils/SupplierUtils.java`
- `ruoyi-system/src/main/java/com/ruoyi/system/domain/SysUserSupplier.java`
- `ruoyi-system/src/main/java/com/ruoyi/system/mapper/SysUserSupplierMapper.java`
- `ruoyi-system/src/main/resources/mapper/system/SysUserSupplierMapper.xml`
- `ruoyi-framework/src/main/java/com/ruoyi/framework/aspectj/SupplierDataScopeAspect.java`

**修改文件清单：**

- `ruoyi-common/src/main/java/com/ruoyi/common/core/domain/entity/SysUser.java`
- `ruoyi-system/src/main/java/com/ruoyi/system/service/ISysUserService.java`
- `ruoyi-system/src/main/java/com/ruoyi/system/service/impl/SysUserServiceImpl.java`
- `ruoyi-admin/src/main/java/com/ruoyi/web/controller/system/SysUserController.java`
- `ruoyi-admin/src/main/java/com/ruoyi/business/service/IndexService.java`
- `ruoyi-admin/src/main/java/com/ruoyi/order/service/impl/PurchaseServiceImpl.java`
- `ruoyi-admin/src/main/resources/mapper/order/PurchaseMapper.xml`

### 3. 前端代码部署

**新增文件：**

- `ruoyi-ui/src/views/system/supplier-user/index.vue`
- `ruoyi-ui/src/router/supplier-user.js`

**修改文件：**

- `ruoyi-ui/src/api/system/user.js`
- `ruoyi-ui/src/views/system/user/index.vue`

### 4. 菜单权限配置

根据实际的菜单ID，调整 `sql/supplier_role_init.sql` 中的菜单权限配置：

```sql
-- 查询实际的菜单ID
SELECT menu_id, menu_name, path FROM sys_menu WHERE menu_name LIKE '%采购%';

-- 根据查询结果调整权限配置
INSERT INTO sys_role_menu (role_id, menu_id) VALUES 
(@supplier_role_id, 实际的采购管理菜单ID),
(@supplier_role_id, 实际的采购单管理菜单ID),
(@supplier_role_id, 实际的采购分析菜单ID);
```

## 🧪 功能测试

### 1. 创建测试供应商用户

**方式一：通过用户管理页面**

1. 登录系统管理员账号
2. 进入 `系统管理 -> 用户管理`
3. 点击"新增"按钮
4. 填写用户基本信息
5. 在角色选择中选择"供应商"角色
6. 系统自动显示"关联供应商"选择器
7. 选择该用户可以访问的供应商
8. 保存用户

**方式二：通过供应商用户管理页面**

1. 进入 `系统管理 -> 供应商用户管理`
2. 点击"新增供应商用户"按钮
3. 系统自动分配供应商角色
4. 填写用户信息并选择关联供应商
5. 保存用户

### 2. 权限验证测试

**测试步骤：**

1. 使用供应商用户账号登录系统
2. 访问采购单管理页面
3. 验证只能看到关联供应商的采购单
4. 访问采购分析页面
5. 验证只能看到相关供应商的统计数据
6. 使用管理员账号登录
7. 验证可以看到所有数据

### 3. 供应商授权测试

1. 进入供应商用户管理页面
2. 点击用户操作列的"供应商授权"按钮
3. 在弹出对话框中修改供应商关联
4. 保存后使用该用户登录验证权限变化

## 🔧 故障排除

### 1. 编译错误

**错误：找不到符号 SupplierDataScope**

```bash
# 解决方案：按顺序编译模块
mvn install -pl ruoyi-common
mvn install -pl ruoyi-system
mvn install -pl ruoyi-framework
mvn compile -pl ruoyi-admin
```

**错误：找不到方法 insertUserSupplier**

- 检查 `ISysUserService` 接口是否添加了方法声明
- 检查 `SysUserServiceImpl` 是否实现了方法

### 2. 数据权限不生效

**检查项：**

1. 确认 `@SupplierDataScope` 注解是否正确添加
2. 检查 `SupplierDataScopeAspect` 切面是否正确配置
3. 验证 Mapper XML 中是否添加了 `${params.supplierDataScope}`
4. 确认用户是否正确关联了供应商

### 3. 前端页面问题

**供应商选择器不显示：**

- 检查角色选择是否包含供应商角色
- 验证 `isSupplierRole` 计算属性逻辑
- 确认供应商API接口是否正常

## 📝 使用说明

### 管理员操作

1. **创建供应商用户**
    - 通过用户管理或专门的供应商用户管理页面
    - 分配供应商角色并关联相应供应商

2. **管理供应商权限**
    - 使用"供应商授权"功能调整用户权限
    - 支持批量修改供应商关联

### 供应商用户操作

1. **登录系统**
    - 使用分配的账号密码登录

2. **查看采购数据**
    - 只能查看关联供应商的采购单
    - 只能查看相关的采购分析数据

## 🚀 扩展建议

1. **多级供应商支持**：支持供应商层级关系
2. **时间权限控制**：添加数据访问时间范围限制
3. **操作权限细化**：区分查看、编辑、删除权限
4. **审计日志**：记录供应商用户的操作日志

## ⚠️ 注意事项

1. 执行SQL脚本前请备份数据库
2. 按照指定顺序编译模块，避免依赖问题
3. 测试时注意清理测试数据
4. 部署前进行充分的功能测试
5. 定期检查用户权限配置的合理性
