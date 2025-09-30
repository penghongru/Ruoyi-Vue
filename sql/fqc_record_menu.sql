-- =============================================
-- FQC不良记录模块菜单权限SQL脚本
-- 创建时间: 2025-09-30
-- 说明: 为FQC不良记录模块添加菜单和权限配置
-- =============================================

-- ----------------------------
-- 1. 查询基础数据父菜单ID（执行前先运行此查询确认父菜单存在）
-- ----------------------------
-- SELECT menu_id, menu_name, perms FROM sys_menu WHERE menu_name LIKE '%基础数据%' ORDER BY menu_id;
-- 假设基础数据父菜单ID为 2005，请根据实际情况调整

-- ----------------------------
-- 2. 插入FQC不良记录主菜单
-- ----------------------------
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES('FQC不良记录', '2005', '17', 'fqc_record', 'basic/fqc_record/index', 1, 0, 'C', '0', '0', 'basic:fqc_record:list', 'documentation', 'admin', NOW(), '', NULL, 'FQC不良记录菜单');

-- ----------------------------
-- 3. 获取主菜单ID
-- ----------------------------
SET @parentId = LAST_INSERT_ID();

-- ----------------------------
-- 4. 插入FQC不良记录按钮权限
-- ----------------------------
-- 查询按钮
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES('FQC不良记录查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'basic:fqc_record:query', '#', 'admin', NOW(), '', NULL, '');

-- 新增按钮
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES('FQC不良记录新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'basic:fqc_record:add', '#', 'admin', NOW(), '', NULL, '');

-- 修改按钮
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES('FQC不良记录修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'basic:fqc_record:edit', '#', 'admin', NOW(), '', NULL, '');

-- 删除按钮
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES('FQC不良记录删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'basic:fqc_record:remove', '#', 'admin', NOW(), '', NULL, '');

-- 导出按钮
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES('FQC不良记录导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'basic:fqc_record:export', '#', 'admin', NOW(), '', NULL, '');

-- ----------------------------
-- 5. 为管理员角色分配权限（可选）
-- ----------------------------
-- 查看管理员角色ID
-- SELECT role_id, role_name FROM sys_role WHERE role_key = 'admin' OR role_name LIKE '%管理员%';

-- 设置管理员角色ID（请根据实际情况调整）
SET @admin_role_id = 1;

-- 分配主菜单权限
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (@admin_role_id, @parentId);

-- 分配按钮权限
INSERT INTO sys_role_menu (role_id, menu_id) 
SELECT @admin_role_id, menu_id FROM sys_menu WHERE parent_id = @parentId;

-- ----------------------------
-- 6. 添加FQC不良审批类型到数据字典
-- ----------------------------
-- 检查字典类型是否存在
INSERT INTO sys_dict_type (dict_name, dict_type, status, create_by, create_time, remark)
SELECT 'FQC不良审批类型', 'fqc_approval_type', '0', 'admin', NOW(), 'FQC不良记录审批类型'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_type WHERE dict_type = 'fqc_approval_type');

-- 添加FQC不良到租户审批类型字典
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 6, 'FQC不良', 'fqc_record', 'tenant_approval_type', '', 'danger', 'N', '0', 'admin', NOW(), 'FQC不良记录审批'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'tenant_approval_type' AND dict_value = 'fqc_record');

-- 添加FQC不良到模块类型字典
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 6, 'FQC不良', 'fqc_record', 'bs_module_type', '', 'danger', 'N', '0', 'admin', NOW(), 'FQC不良记录模块'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'bs_module_type' AND dict_value = 'fqc_record');

-- ----------------------------
-- 7. 验证创建结果
-- ----------------------------
-- 查看新创建的菜单
SELECT 
    menu_id,
    menu_name,
    parent_id,
    order_num,
    path,
    perms,
    menu_type
FROM sys_menu 
WHERE menu_id = @parentId OR parent_id = @parentId
ORDER BY parent_id, order_num;

-- 验证权限分配
SELECT 
    r.role_name,
    m.menu_name,
    m.perms
FROM sys_role r
JOIN sys_role_menu rm ON r.role_id = rm.role_id
JOIN sys_menu m ON rm.menu_id = m.menu_id
WHERE (m.menu_id = @parentId OR m.parent_id = @parentId)
ORDER BY m.order_num;

-- 验证字典数据
SELECT 
    dict_type,
    dict_label,
    dict_value,
    dict_sort,
    status
FROM sys_dict_data 
WHERE dict_value = 'fqc_record'
ORDER BY dict_type, dict_sort;

-- ----------------------------
-- 说明：
-- 1. 执行前请先确认基础数据父菜单ID（默认为2005）
-- 2. 执行前请先确认管理员角色ID（默认为1）
-- 3. 菜单权限标识遵循 basic:fqc_record:操作 的命名规范
-- 4. 已添加FQC不良到审批类型和模块类型字典
-- 5. 菜单图标使用 'documentation'，可根据需要调整
-- ----------------------------

