package com.ruoyi.system.mapper;

import java.util.List;

import com.ruoyi.system.domain.SysUserSupplier;
import org.apache.ibatis.annotations.Param;

/**
 * 用户与供应商关联表 数据层
 *
 * @author ruoyi
 */
public interface SysUserSupplierMapper {
    /**
     * 通过用户ID删除用户和供应商关联
     *
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteUserSupplierByUserId(Long userId);

    /**
     * 批量删除用户和供应商关联
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteUserSupplier(Long[] ids);

    /**
     * 通过供应商ID查询用户和供应商关联
     *
     * @param supplierId 供应商ID
     * @return 用户和供应商关联列表
     */
    public List<SysUserSupplier> selectUserSupplierBySupplierId(Long supplierId);

    /**
     * 批量新增用户供应商信息
     *
     * @param userSupplierList 用户供应商列表
     * @return 结果
     */
    public int batchUserSupplier(List<SysUserSupplier> userSupplierList);

    /**
     * 删除用户和供应商关联信息
     *
     * @param userSupplier 用户和供应商关联信息
     * @return 结果
     */
    public int deleteUserSupplierInfo(SysUserSupplier userSupplier);

    /**
     * 批量取消授权用户供应商
     *
     * @param supplierId 供应商ID
     * @param userIds    需要删除的用户数据ID
     * @return 结果
     */
    public int deleteUserSupplierInfos(@Param("supplierId") Long supplierId, @Param("userIds") Long[] userIds);

    /**
     * 通过用户ID查询用户关联的供应商ID列表
     *
     * @param userId 用户ID
     * @return 供应商ID列表
     */
    public List<Long> selectSupplierIdsByUserId(Long userId);

    /**
     * 检查用户是否关联了指定供应商
     *
     * @param userId     用户ID
     * @param supplierId 供应商ID
     * @return 结果
     */
    public int checkUserSupplierExists(@Param("userId") Long userId, @Param("supplierId") Long supplierId);
}
