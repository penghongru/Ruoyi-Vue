package com.ruoyi.shipping.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.domain.ShippingManagement;
import com.ruoyi.shipping.domain.wrapper.ShippingManagementWrapper;

/**
 * 出货管理Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IShippingManagementService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取出货管理包装数据
     *
     * @return
     */
    ShippingManagementWrapper wrapper(ShippingManagement shippingManagement);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ShippingManagementWrapper wrapper, ServiceFunction<ShippingManagementWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询出货管理
     *
     * @param id 出货管理主键
     * @return 出货管理
     */
    ShippingManagementWrapper selectShippingManagementById(Long id);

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
    int insertShippingManagement(ShippingManagementWrapper shippingManagement);

    /**
     * 批量新增出货管理
     *
     * @param shippingManagementList 出货管理集合
     * @return 结果
     */
    int insertShippingManagementBatch(List<ShippingManagementWrapper> shippingManagementList);

    /**
     * 修改出货管理
     *
     * @param shippingManagement 出货管理
     * @return 结果
     */
    int updateShippingManagement(ShippingManagementWrapper shippingManagement);

    /**
     * 修改出货管理 不包含子表数据
     *
     * @param shippingManagement 出货管理
     * @return 结果
     */
    int updateShippingManagementOrigin(ShippingManagementWrapper shippingManagement);

    /**
     * 批量修改出货管理
     *
     * @param shippingManagementList 出货管理集合
     * @return 结果
     */
    int updateShippingManagementBatch(List<ShippingManagementWrapper> shippingManagementList);

    /**
     * 批量删除出货管理 - (逻辑删除)
     *
     * @param ids 需要删除的出货管理主键集合
     * @return 结果
     */
    int deleteShippingManagementByIds(Long[] ids);

    /**
     * 批量删除出货管理 - (物理删除)
     *
     * @param ids 需要删除的出货管理主键集合
     * @return 结果
     */
    int deleteShippingManagementByIdsReal(Long[] ids);

    /**
     * 删除出货管理信息 - (逻辑删除)
     *
     * @param id 出货管理主键
     * @return 结果
     */
    int deleteShippingManagementById(Long id);

    /**
     * 删除出货管理信息 - (物理删除)
     *
     * @param id 出货管理主键
     * @return 结果
     */
    int deleteShippingManagementByIdReal(Long id);
}
