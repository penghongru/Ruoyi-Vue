package com.ruoyi.shipping.mapper;

import java.util.List;

import com.ruoyi.shipping.domain.ShippingManagementDetail;

/**
 * 出货管理明细Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ShippingManagementDetailMapper {
    /**
     * 查询出货管理明细
     *
     * @param id 出货管理明细主键
     * @return 出货管理明细
     */
    ShippingManagementDetail selectShippingManagementDetailById(Long id);

    /**
     * 查询出货管理明细列表
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 出货管理明细集合
     */
    List<ShippingManagementDetail> selectShippingManagementDetailList(ShippingManagementDetail shippingManagementDetail);

    /**
     * 新增出货管理明细
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 结果
     */
    int insertShippingManagementDetail(ShippingManagementDetail shippingManagementDetail);

    /**
     * 修改出货管理明细
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 结果
     */
    int updateShippingManagementDetail(ShippingManagementDetail shippingManagementDetail);

    /**
     * 删除出货管理明细 - (逻辑删除)
     *
     * @param id 出货管理明细主键
     * @return 结果
     */
    int deleteShippingManagementDetailById(Long id);

    /**
     * 删除出货管理明细 - (物理删除)
     *
     * @param id 出货管理明细主键
     * @return 结果
     */
    int deleteShippingManagementDetailByIdReal(Long id);

    /**
     * 批量删除出货管理明细 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingManagementDetailByIds(Long[] ids);

    /**
     * 批量删除出货管理明细 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingManagementDetailByIdsReal(Long[] ids);
}
