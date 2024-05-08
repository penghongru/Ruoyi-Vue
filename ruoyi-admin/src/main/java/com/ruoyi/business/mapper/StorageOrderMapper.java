package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.StorageOrder;
import com.ruoyi.business.domain.request.body.RelOutboundWrapper;
import com.ruoyi.business.domain.request.body.RelStorageWrapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 入库单Mapper接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface StorageOrderMapper {
    /**
     * 查询入库单
     *
     * @param storageOrderId 入库单主键
     * @return 入库单
     */
    StorageOrder selectStorageOrderByStorageOrderId(Long storageOrderId);

    /**
     * 查询入库单列表
     *
     * @param storageOrder 入库单
     * @return 入库单集合
     */
    List<StorageOrder> selectStorageOrderList(StorageOrder storageOrder);

    /**
     * 新增入库单
     *
     * @param storageOrder 入库单
     * @return 结果
     */
    int insertStorageOrder(StorageOrder storageOrder);

    /**
     * 修改入库单
     *
     * @param storageOrder 入库单
     * @return 结果
     */
    int updateStorageOrder(StorageOrder storageOrder);

    /**
     * 删除入库单
     *
     * @param storageOrderId 入库单主键
     * @return 结果
     */
    int deleteStorageOrderByStorageOrderId(Long storageOrderId);

    /**
     * 批量删除入库单
     *
     * @param storageOrderIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorageOrderByStorageOrderIds(Long[] storageOrderIds);

    List<StorageOrder> selectStorageOrderByContainerId(@Param("containerId") Long containerId);

    int addContainer(@Param("storageOrderId") Long storageOrderId, @Param("containerIds") List<Long> containerIdList);

    int deleteContainer(@Param("storageOrderId") Long storageOrderId, @Param("containerIds") List<Long> containerIdList);

    List<StorageOrder> selectUseableStorageOrderByProductId(@Param("companyId") Long companyId, @Param("productId") Long productId);

    Double sumStorageOrderStack(@Param("storageOrderId") Long storageOrderId);

    Double sumStorageOrderOutbound(@Param("storageOrderId") Long storageOrderId);

    Double selectStorageOrderProductPrice(@Param("storageOrderId") Long storageOrderId);

    int addOutbound(@Param("storageOrderId") Long storageOrderId, @Param("outboundOrders") List<RelOutboundWrapper> outboundOrders);

    int deleteOutbound(@Param("storageOrderId") Long storageOrderId);

    List<RelStorageWrapper> selectRelStorageOrderByOutBoundOrderId(@Param("outboundOrderId") Long outboundOrderId);

    List<StorageOrder> selectStorageOrderByPurchaseOrderId(@Param("purchaseOrderId") Long purchaseOrderId);

    Double selectStorageProductStock(@Param("companyId") Long companyId,@Param("productId") Long productId);

    List<StorageOrder> selectStorageOrderBySalesId(@Param("salesOrderId") Long salesOrderId);
}
