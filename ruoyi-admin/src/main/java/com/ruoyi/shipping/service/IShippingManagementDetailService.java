package com.ruoyi.shipping.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.domain.ShippingManagementDetail;
import com.ruoyi.shipping.domain.wrapper.ShippingManagementDetailWrapper;

/**
 * 出货管理明细Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IShippingManagementDetailService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取出货管理明细包装数据
     *
     * @return
     */
    ShippingManagementDetailWrapper wrapper(ShippingManagementDetail shippingManagementDetail);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ShippingManagementDetailWrapper wrapper, ServiceFunction<ShippingManagementDetailWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询出货管理明细
     *
     * @param id 出货管理明细主键
     * @return 出货管理明细
     */
    ShippingManagementDetailWrapper selectShippingManagementDetailById(Long id);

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
    int insertShippingManagementDetail(ShippingManagementDetailWrapper shippingManagementDetail);

    /**
     * 批量新增出货管理明细
     *
     * @param shippingManagementDetailList 出货管理明细集合
     * @return 结果
     */
    int insertShippingManagementDetailBatch(List<ShippingManagementDetailWrapper> shippingManagementDetailList);

    /**
     * 修改出货管理明细
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 结果
     */
    int updateShippingManagementDetail(ShippingManagementDetailWrapper shippingManagementDetail);

    /**
     * 修改出货管理明细 不包含子表数据
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 结果
     */
    int updateShippingManagementDetailOrigin(ShippingManagementDetailWrapper shippingManagementDetail);

    /**
     * 批量修改出货管理明细
     *
     * @param shippingManagementDetailList 出货管理明细集合
     * @return 结果
     */
    int updateShippingManagementDetailBatch(List<ShippingManagementDetailWrapper> shippingManagementDetailList);

    /**
     * 批量删除出货管理明细 - (逻辑删除)
     *
     * @param ids 需要删除的出货管理明细主键集合
     * @return 结果
     */
    int deleteShippingManagementDetailByIds(Long[] ids);

    /**
     * 批量删除出货管理明细 - (物理删除)
     *
     * @param ids 需要删除的出货管理明细主键集合
     * @return 结果
     */
    int deleteShippingManagementDetailByIdsReal(Long[] ids);

    /**
     * 删除出货管理明细信息 - (逻辑删除)
     *
     * @param id 出货管理明细主键
     * @return 结果
     */
    int deleteShippingManagementDetailById(Long id);

    /**
     * 删除出货管理明细信息 - (物理删除)
     *
     * @param id 出货管理明细主键
     * @return 结果
     */
    int deleteShippingManagementDetailByIdReal(Long id);
}
