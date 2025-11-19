-- =============================================
-- 订单/采购单完成状态功能 - 数据库更新脚本
-- =============================================

-- 1. 订单表添加完成标识
ALTER TABLE ym_order
    ADD COLUMN is_completed CHAR(1) DEFAULT '0' COMMENT '是否完成(0:未完成,1:已完成)';

-- 2. 采购单表添加完成标识
ALTER TABLE ym_purchase
    ADD COLUMN is_completed CHAR(1) DEFAULT '0' COMMENT '是否完成(0:未完成,1:已完成)';

-- 3. 添加数据字典类型
INSERT INTO sys_dict_type
VALUES (NULL, '完成状态', 'ym_completed_status', '0', 'admin', sysdate(), '', NULL, '订单/采购单完成状态');

-- 4. 添加数据字典数据
INSERT INTO sys_dict_data
VALUES (NULL, 0, '未完成', '0', 'ym_completed_status', '', 'info', 'N', '0', 'admin', sysdate(), '', NULL, '未完成');
INSERT INTO sys_dict_data
VALUES (NULL, 1, '已完成', '1', 'ym_completed_status', '', 'success', 'N', '0', 'admin', sysdate(), '', NULL, '已完成');

-- 5. 查询订单菜单ID
SET @order_menu_id = (SELECT menu_id
                      FROM sys_menu
                      WHERE menu_name = '订单'
                        AND parent_id != 0
                      LIMIT 1);

-- 6. 添加订单完成权限
INSERT INTO sys_menu
VALUES (NULL, '完成订单', @order_menu_id, 6, '#', '', '', 1, 0, 'F', '0', '0', 'order:order:complete', '#', 'admin',
        sysdate(), '', NULL, '');

-- 7. 添加订单取消完成权限
INSERT INTO sys_menu
VALUES (NULL, '取消完成订单', @order_menu_id, 7, '#', '', '', 1, 0, 'F', '0', '0', 'order:order:uncomplete', '#',
        'admin', sysdate(), '', NULL, '');

-- 8. 查询采购单菜单ID
SET @purchase_menu_id = (SELECT menu_id
                         FROM sys_menu
                         WHERE menu_name = '采购单'
                           AND parent_id != 0
                         LIMIT 1);

-- 9. 添加采购单完成权限
INSERT INTO sys_menu
VALUES (NULL, '完成采购单', @purchase_menu_id, 6, '#', '', '', 1, 0, 'F', '0', '0', 'order:purchase:complete', '#',
        'admin', sysdate(), '', NULL, '');

-- 10. 添加采购单取消完成权限
INSERT INTO sys_menu
VALUES (NULL, '取消完成采购单', @purchase_menu_id, 7, '#', '', '', 1, 0, 'F', '0', '0', 'order:purchase:uncomplete',
        '#', 'admin', sysdate(), '', NULL, '');

