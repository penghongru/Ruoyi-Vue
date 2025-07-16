package com.ruoyi.common.utils;

import java.util.List;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.entity.SysRole;

/**
 * 供应商权限工具类
 *
 * @author ruoyi
 */
public class SupplierUtils {
    /**
     * 供应商角色权限字符串
     */
    public static final String SUPPLIER_ROLE_KEY = "supplier";

    /**
     * 判断用户是否为供应商角色
     *
     * @param user 用户信息
     * @return 结果
     */
    public static boolean isSupplierUser(SysUser user) {
        if (user == null || user.getRoles() == null) {
            return false;
        }

        for (SysRole role : user.getRoles()) {
            if (SUPPLIER_ROLE_KEY.equals(role.getRoleKey())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 判断当前登录用户是否为供应商角色
     *
     * @return 结果
     */
    public static boolean isCurrentUserSupplier() {
        SysUser user = SecurityUtils.getLoginUser().getUser();
        return isSupplierUser(user);
    }

    /**
     * 获取当前供应商用户关联的供应商ID列表
     *
     * @return 供应商ID列表
     */
    public static List<Long> getCurrentUserSupplierIds() {
        if (!isCurrentUserSupplier()) {
            return null;
        }

        // 这里需要调用Service获取用户关联的供应商ID
        // 由于工具类不能直接注入Service，建议在具体使用的地方调用Service方法
        return null;
    }

    /**
     * 检查用户是否有权限访问指定供应商的数据
     *
     * @param userId          用户ID
     * @param supplierId      供应商ID
     * @param userSupplierIds 用户关联的供应商ID列表
     * @return 结果
     */
    public static boolean hasSupplierPermission(Long userId, Long supplierId, List<Long> userSupplierIds) {
        // 管理员用户有所有权限
        if (SysUser.isAdmin(userId)) {
            return true;
        }

        // 检查是否在用户关联的供应商列表中
        return userSupplierIds != null && userSupplierIds.contains(supplierId);
    }
}
