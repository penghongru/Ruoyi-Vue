-- 供应商角色功能初始化脚本

-- 1. 创建用户与供应商关联表
DROP TABLE IF EXISTS `sys_user_supplier`;
CREATE TABLE `sys_user_supplier`
(
    `user_id`     bigint(20) NOT NULL COMMENT '用户ID',
    `supplier_id` bigint(20) NOT NULL COMMENT '供应商ID',
    PRIMARY KEY (`user_id`, `supplier_id`),
    KEY `idx_user_supplier_user` (`user_id`),
    KEY `idx_user_supplier_supplier` (`supplier_id`)
) ENGINE = InnoDB COMMENT = '用户和供应商关联表';

-- 2. 创建供应商角色
INSERT INTO sys_role (role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status,
                      del_flag, create_by, create_time, update_by, update_time, remark)
VALUES ('供应商', 'supplier', 4, '5', 1, 1, '0', '0', 'admin', NOW(), 'admin', NOW(),
        '供应商角色，只能查看与自己相关的采购单和采购分析');

-- 获取刚创建的供应商角色ID（假设为3，实际使用时需要查询获取）
SET @supplier_role_id = (SELECT role_id
                         FROM sys_role
                         WHERE role_key = 'supplier');

-- 3. 添加供应商用户管理菜单
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible,
                      status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES ('供应商用户管理', 1, 6, 'supplier-user', 'system/supplier-user/index', '', 1, 0, 'C', '0', '0',
        'system:user:list', 'peoples', 'admin', NOW(), 'admin', NOW(), '供应商用户管理菜单');

-- 获取刚创建的菜单ID
SET @supplier_user_menu_id = (SELECT menu_id
                              FROM sys_menu
                              WHERE path = 'supplier-user');

-- 4. 为供应商角色分配菜单权限
-- 基础菜单权限
INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (@supplier_role_id, 1),   -- 系统管理
       (@supplier_role_id, 2),   -- 系统监控（可选）
       (@supplier_role_id, 3),   -- 系统工具（可选）
       (@supplier_role_id, 100), -- 用户管理（查看）
       (@supplier_role_id, 101), -- 角色管理（查看）
       (@supplier_role_id, 103), -- 部门管理（查看）
       (@supplier_role_id, @supplier_user_menu_id);
-- 供应商用户管理

-- 采购相关菜单权限（需要根据实际菜单结构调整）
-- 这里需要根据实际的菜单ID进行配置
-- 示例：
-- INSERT INTO sys_role_menu (role_id, menu_id) VALUES
-- (@supplier_role_id, 2000), -- 采购管理主菜单
-- (@supplier_role_id, 2001), -- 采购单管理
-- (@supplier_role_id, 2002), -- 采购分析
-- (@supplier_role_id, 2003); -- 采购统计

-- 4. 创建数据权限相关的触发器或存储过程（可选）
-- 这里可以添加一些数据权限控制的辅助功能

-- 5. 示例：创建一个供应商用户并关联供应商
INSERT INTO sys_user (user_name, nick_name, email, phonenumber, sex, password, status, create_by, create_time, remark)
VALUES ('supplier_test', '测试供应商', 'supplier@test.com', '13800000000', '0',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', 'admin', NOW(), '测试供应商用户');

-- 获取用户ID并分配角色
SET @test_user_id = LAST_INSERT_ID();
INSERT INTO sys_user_role (user_id, role_id)
VALUES (@test_user_id, @supplier_role_id);

-- 关联供应商（假设供应商ID为1）
INSERT INTO sys_user_supplier (user_id, supplier_id)
VALUES (@test_user_id, 1);
