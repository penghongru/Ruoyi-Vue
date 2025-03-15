package com.ruoyi.shipping.mapper;

import java.util.List;

import com.ruoyi.shipping.domain.ShippingManagement;
import com.ruoyi.shipping.domain.ShippingManagementDetail;

/**
 * 出货管理Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ShippingManagementMapper {
    /**
     * 查询出货管理
     *
     * @param id 出货管理主键
     * @return 出货管理
     */
    ShippingManagement selectShippingManagementById(Long id);

    /**
     * 查询出货管理列表
     *
     * @param shippingManagement 出货管理
     * @return 出货管理集合
     */
    List<ShippingManagement> selectShippingManagementList(ShippingManagement shippingManagement);

    /**
     * 新增出货管理
     *
     * @param shippingManagement 出货管理
     * @return 结果
     */
    int insertShippingManagement(ShippingManagement shippingManagement);

    /**
     * 修改出货管理
     *
     * @param shippingManagement 出货管理
     * @return 结果
     */
    int updateShippingManagement(ShippingManagement shippingManagement);

    /**
     * 删除出货管理 - (逻辑删除)
     *
     * @param id 出货管理主键
     * @return 结果
     */
    int deleteShippingManagementById(Long id);

    /**
     * 删除出货管理 - (物理删除)
     *
     * @param id 出货管理主键
     * @return 结果
     */
    int deleteShippingManagementByIdReal(Long id);

    /**
     * 批量删除出货管理 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingManagementByIds(Long[] ids);

    /**
     * 批量删除出货管理 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingManagementByIdsReal(Long[] ids);

    /**
     * 批量删除出货管理明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingManagementDetailByManagementIds(Long[] ids);

    /**
     * 批量新增出货管理明细
     *
     * @param shippingManagementDetailList 出货管理明细列表
     * @return 结果
     */
    int batchShippingManagementDetail(List<ShippingManagementDetail> shippingManagementDetailList);


    /**
     * 通过出货管理主键删除出货管理明细信息
     *
     * @param id 出货管理ID
     * @return 结果
     */
    int deleteShippingManagementDetailByManagementId(Long id);
}
