package com.ruoyi.production.service.impl;

import java.util.List;
import java.util.Date;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.production.domain.CyDesignOrderItem;
import com.ruoyi.production.mapper.CyDesignOrderMapper;
import com.ruoyi.production.domain.CyDesignOrder;
import com.ruoyi.production.service.ICyDesignOrderService;
import com.ruoyi.order.domain.CustomQuotation;
import com.ruoyi.order.domain.CustomQuotationItem;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.wrapper.OrderWrapper;
import com.ruoyi.order.service.ICustomQuotationService;
import com.ruoyi.order.service.IOrderService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import com.ruoyi.common.core.service.BaseService;
import com.ruoyi.production.domain.ProductionOrder;
import com.ruoyi.production.domain.ProductionProduct;
import com.ruoyi.production.service.IProductionOrderService;

import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 设计单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-10
 */
@Service
public class CyDesignOrderServiceImpl extends BaseService<CyDesignOrder> implements ICyDesignOrderService {
    private static final Logger logger = LoggerFactory.getLogger(CyDesignOrderServiceImpl.class);
    
    @Resource
    private CyDesignOrderMapper cyDesignOrderMapper;

    @Resource
    private ICustomQuotationService customQuotationService;

    @Resource
    private IOrderService orderService;

    @Resource
    private IProductionOrderService productionOrderService;

    @Override
    public boolean checkCodeUnique(String code) {
        CyDesignOrder query = new CyDesignOrder();
        query.setCode(code);
        return Optional.of(query)
                .map(cyDesignOrderMapper::selectCyDesignOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    /**
     * 查询设计单
     *
     * @param id 设计单主键
     * @return 设计单
     */
    @Override
    public CyDesignOrder selectCyDesignOrderById(Long id) {
        return cyDesignOrderMapper.selectCyDesignOrderById(id);
    }

    /**
     * 查询设计单列表
     *
     * @param cyDesignOrder 设计单
     * @return 设计单
     */
    @Override
    public List<CyDesignOrder> selectCyDesignOrderList(CyDesignOrder cyDesignOrder) {
        return cyDesignOrderMapper.selectCyDesignOrderList(cyDesignOrder);
    }

    /**
     * 新增设计单
     *
     * @param cyDesignOrder 设计单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCyDesignOrder(CyDesignOrder cyDesignOrder) {
        int rows = cyDesignOrderMapper.insertCyDesignOrder(cyDesignOrder);
        insertCyDesignOrderItem(cyDesignOrder);
        return rows;
    }

    @Transactional
    @Override
    public int insertCyDesignOrderBatch(List<CyDesignOrder> cyDesignOrderList) {
        return StreamUtil.of(cyDesignOrderList)
                .mapToInt(this::insertCyDesignOrder)
                .sum();
    }

    /**
     * 修改设计单
     *
     * @param cyDesignOrder 设计单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCyDesignOrder(CyDesignOrder cyDesignOrder) {
        // 获取原有的设计单信息以检查状态变化
        CyDesignOrder originalDesignOrder = cyDesignOrderMapper.selectCyDesignOrderById(cyDesignOrder.getId());
        
        cyDesignOrderMapper.deleteCyDesignOrderItemByDesignOrderId(cyDesignOrder.getId());
        insertCyDesignOrderItem(cyDesignOrder);
        cyDesignOrder.setVersion(cyDesignOrder.getVersion() + 1);

        int result = checkVersion(cyDesignOrderMapper.updateCyDesignOrder(cyDesignOrder));

        // 如果更新成功，检查是否需要进行状态联动
        if (result > 0 && originalDesignOrder != null) {
            handleStatusCascade(originalDesignOrder, cyDesignOrder);
        }

        return result;
    }

    /**
     * 处理设计单状态变更的联动逻辑
     *
     * @param originalDesignOrder 原设计单信息
     * @param updatedDesignOrder  更新后的设计单信息
     */
    private void handleStatusCascade(CyDesignOrder originalDesignOrder, CyDesignOrder updatedDesignOrder) {
        String originalStatus = originalDesignOrder.getStatus();
        String newStatus = updatedDesignOrder.getStatus();

        // 当设计单状态变为"已取消"时的联动处理
        if ("已取消".equals(newStatus) && !"已取消".equals(originalStatus)) {
            handleDesignOrderCancelled(updatedDesignOrder);
        }

        // 当设计单状态从"设计完成"变为"已下发生产"时的联动处理
        if ("已下发生产".equals(newStatus) && "设计完成".equals(originalStatus)) {
            handleDesignOrderToProduction(updatedDesignOrder);
        }
    }

    /**
     * 处理设计单被取消时的联动逻辑
     *
     * @param designOrder 被取消的设计单
     */
    private void handleDesignOrderCancelled(CyDesignOrder designOrder) {
        try {
            // 1. 更新定制核价单状态为"制单中"
            if (designOrder.getQuotationId() != null) {
                CustomQuotation quotation = customQuotationService.selectCustomQuotationById(designOrder.getQuotationId());
                if (quotation != null && !"制单中".equals(quotation.getStatus())) {
                    quotation.setStatus("制单中");
                    customQuotationService.updateCustomQuotationOrigin(quotation);
                }
            }

            // 2. 更新订单状态为"核价中"
            if (designOrder.getOrderId() != null) {
                OrderWrapper order = orderService.selectOrderById(designOrder.getOrderId());
                if (order != null && !"核价中".equals(order.getStatus())) {
                    order.setStatus("核价中");
                    orderService.updateOrderOrigin(order);
                }
            }
        } catch (Exception e) {
            // 记录异常但不影响主流程
            System.err.println("设计单取消时状态联动更新失败: " + e.getMessage());
        }
    }

    /**
     * 处理设计单下发生产时的联动逻辑
     *
     * @param designOrder 下发生产的设计单
     */
    private void handleDesignOrderToProduction(CyDesignOrder designOrder) {
        try {
            // 1. 更新订单状态为"已下发生产"
            if (designOrder.getOrderId() != null) {
                OrderWrapper order = orderService.selectOrderById(designOrder.getOrderId());
                if (order != null && !"已下发生产".equals(order.getStatus())) {
                    order.setStatus("已下发生产");
                    orderService.updateOrderOrigin(order);
                    logger.info("订单[{}]状态已同步更新为[已下发生产]", order.getCode());
                }
            }

            // 2. 更新核价单状态为"已下发生产"
            if (designOrder.getQuotationId() != null) {
                CustomQuotation quotation = customQuotationService.selectCustomQuotationById(designOrder.getQuotationId());
                if (quotation != null && !"已下发生产".equals(quotation.getStatus())) {
                    quotation.setStatus("已下发生产");
                    customQuotationService.updateCustomQuotationOrigin(quotation);
                    logger.info("核价单[{}]状态已同步更新为[已下发生产]", quotation.getCode());
                }
            }
        } catch (Exception e) {
            logger.error("设计单下发生产时状态联动更新失败: {}", e.getMessage(), e);
        }
    }

    /**
     * 修改设计单 不包含子表数据
     *
     * @param cyDesignOrder 设计单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCyDesignOrderOrigin(CyDesignOrder cyDesignOrder) {
        // 获取原有的设计单信息以检查状态变化
        CyDesignOrder originalDesignOrder = cyDesignOrderMapper.selectCyDesignOrderById(cyDesignOrder.getId());
        
        cyDesignOrder.setVersion(cyDesignOrder.getVersion() + 1);
        int result = checkVersion(cyDesignOrderMapper.updateCyDesignOrder(cyDesignOrder));

        // 如果更新成功，检查是否需要进行状态联动
        if (result > 0 && originalDesignOrder != null) {
            handleStatusCascade(originalDesignOrder, cyDesignOrder);
        }

        return result;
    }

    @Transactional
    @Override
    public int updateCyDesignOrderBatch(List<CyDesignOrder> cyDesignOrderList) {
        return StreamUtil.of(cyDesignOrderList)
                .mapToInt(cyDesignOrder -> {
                    // 获取原有的设计单信息以检查状态变化
                    CyDesignOrder originalDesignOrder = cyDesignOrderMapper.selectCyDesignOrderById(cyDesignOrder.getId());

                    cyDesignOrderMapper.deleteCyDesignOrderItemByDesignOrderId(cyDesignOrder.getId());
                    insertCyDesignOrderItem(cyDesignOrder);
                    cyDesignOrder.setVersion(cyDesignOrder.getVersion() + 1);
                    int result = checkVersion(cyDesignOrderMapper.updateCyDesignOrder(cyDesignOrder));

                    // 如果更新成功，检查是否需要进行状态联动
                    if (result > 0 && originalDesignOrder != null) {
                        handleStatusCascade(originalDesignOrder, cyDesignOrder);
                    }

                    return result;
                })
                .sum();
    }

    /**
     * 批量删除设计单 - (逻辑删除)
     *
     * @param ids 需要删除的设计单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCyDesignOrderByIds(Long[] ids) {
        return cyDesignOrderMapper.deleteCyDesignOrderByIds(ids);
    }

    /**
     * 批量删除设计单 - (物理删除)
     *
     * @param ids 需要删除的设计单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCyDesignOrderByIdsReal(Long[] ids) {
        Stream.of(ids).forEach(id -> {
            cyDesignOrderMapper.deleteCyDesignOrderItemByDesignOrderId(id);
        });
        return cyDesignOrderMapper.deleteCyDesignOrderByIdsReal(ids);
    }

    /**
     * 删除设计单信息 - (逻辑删除)
     *
     * @param id 设计单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCyDesignOrderById(Long id) {
        return cyDesignOrderMapper.deleteCyDesignOrderById(id);
    }

    /**
     * 删除设计单信息 - (物理删除)
     *
     * @param id 设计单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCyDesignOrderByIdReal(Long id) {
        cyDesignOrderMapper.deleteCyDesignOrderItemByDesignOrderId(id);
        return cyDesignOrderMapper.deleteCyDesignOrderByIdReal(id);
    }

    /**
     * 根据定制核价单创建设计单
     *
     * @param quotationId  定制核价单ID
     * @param businessUser 业务员
     * @return 结果
     */
    @Transactional
    @Override
    public int createDesignOrderFromQuotation(Long quotationId, String businessUser) {
        // 获取定制核价单信息
        CustomQuotation quotation = customQuotationService.selectCustomQuotationById(quotationId);
        if (quotation == null) {
            throw new RuntimeException("定制核价单不存在");
        }

        // 检查定制核价单状态
        if (!"制单中".equals(quotation.getStatus())) {
            throw new RuntimeException("只有状态为'制单中'的定制核价单才能下发设计");
        }

        // 检查是否已经创建过设计单
        CyDesignOrder existingDesignOrder = cyDesignOrderMapper.selectCyDesignOrderByQuotationId(quotationId);
        if (existingDesignOrder != null) {
            // 如果存在设计单且状态不是"已取消"，则不允许创建新的设计单
            if (!"已取消".equals(existingDesignOrder.getStatus())) {
                throw new RuntimeException("该定制核价单已经创建过设计单，当前状态为：" + existingDesignOrder.getStatus());
            }
            // 如果设计单状态为"已取消"，允许创建新的设计单，但需要先逻辑删除旧的设计单
            else {
                // 逻辑删除已取消的设计单，为新设计单让路
                cyDesignOrderMapper.deleteCyDesignOrderById(existingDesignOrder.getId());
            }
        }

        // 生成设计单号
        String designOrderCode = "DS" + System.currentTimeMillis();

        // 创建设计单主表
        CyDesignOrder designOrder = new CyDesignOrder();
        designOrder.setCode(designOrderCode);
        designOrder.setQuotationId(quotationId);
        designOrder.setQuotationCode(quotation.getCode()); // 设置定制核价单编码
        designOrder.setOrderId(quotation.getOrderId());
        designOrder.setOrderCode(quotation.getOrderCode()); // 设置订单编码
        designOrder.setBusinessUser(businessUser);
        designOrder.setDesignDate(new Date());
        designOrder.setStatus("设计中");

        // 复制定制核价单的产品列表到设计单明细
        List<CyDesignOrderItem> designOrderItemList = new ArrayList<>();
        if (quotation.getCustomQuotationItemList() != null) {
            for (CustomQuotationItem quotationItem : quotation.getCustomQuotationItemList()) {
                CyDesignOrderItem designOrderItem = new CyDesignOrderItem();
                designOrderItem.setProductId(quotationItem.getProductId());
                designOrderItem.setSpecModal(quotationItem.getSpecModal());
                designOrderItem.setProductName(quotationItem.getProductName());
                designOrderItem.setName(quotationItem.getName());
                designOrderItem.setSettle(quotationItem.getSettle());
                designOrderItem.setQuantity(quotationItem.getQuantity() != null ? quotationItem.getQuantity().longValue() : 1L);
                designOrderItem.setTotalPrice(quotationItem.getTotalPrice());
                designOrderItem.setProductParams(quotationItem.getProductParams());
                designOrderItem.setProductType(quotationItem.getProductType());
                designOrderItem.setStatus("设计中");
                // 生产工序配置初始为空，在设计单编辑时填充
                designOrderItem.setProductionProcess(null);

                designOrderItemList.add(designOrderItem);
            }
        }
        designOrder.setCyDesignOrderItemList(designOrderItemList);

        // 保存设计单
        int result = insertCyDesignOrder(designOrder);

        if (result > 0) {
            // 更新定制核价单状态为'设计中'
            quotation.setStatus("设计中");
            customQuotationService.updateCustomQuotationOrigin(quotation);

            // 同步更新关联订单状态为'设计中'
            if (quotation.getOrderId() != null) {
                Order order = orderService.selectOrderById(quotation.getOrderId());
                if (order != null) {
                    order.setStatus("设计中");
                    OrderWrapper orderWrapper = new OrderWrapper(order);
                    orderService.updateOrderOrigin(orderWrapper);
                }
            }
        }

        return result;
    }

    /**
     * 根据定制核价单ID查询设计单
     *
     * @param quotationId 定制核价单ID
     * @return 设计单
     */
    @Override
    public CyDesignOrder selectCyDesignOrderByQuotationId(Long quotationId) {
        return cyDesignOrderMapper.selectCyDesignOrderByQuotationId(quotationId);
    }

    /**
     * 从设计单创建生产单
     *
     * @param designOrderId 设计单ID
     * @param operator 操作人
     * @return 结果
     */
    @Transactional
    @Override
    public int createProductionOrderFromDesign(Long designOrderId, String operator) {
        // 获取设计单信息
        CyDesignOrder designOrder = cyDesignOrderMapper.selectCyDesignOrderById(designOrderId);
        if (designOrder == null) {
            throw new RuntimeException("设计单不存在");
        }

        // 检查设计单状态
        if (!"设计完成".equals(designOrder.getStatus())) {
            throw new RuntimeException("只有状态为'设计完成'的设计单才能下发生产");
        }

        // 生成生产单号
        String productionOrderCode = "PC" + System.currentTimeMillis();

        // 创建生产单主表
        ProductionOrder productionOrder = new ProductionOrder();
        productionOrder.setCode(productionOrderCode);
        productionOrder.setStatus("等待生产");
        productionOrder.setContactPerson(designOrder.getReceiver());
        productionOrder.setOrderDate(new Date());
        // 暂时不设置出货日期，可以后续在生产单中手动设置
        productionOrder.setOrderCreator(operator);

        // 设置关联信息
        productionOrder.setOrderId(designOrder.getOrderId());
        productionOrder.setOrderCode(designOrder.getOrderCode());
        productionOrder.setQuotationId(designOrder.getQuotationId());
        productionOrder.setQuotationCode(designOrder.getQuotationCode());
        productionOrder.setDesignOrderId(designOrder.getId());
        productionOrder.setDesignOrderCode(designOrder.getCode());

        // 设置基础字段
        Date currentTime = new Date();
        productionOrder.setCreateBy(operator);
        productionOrder.setCreateTime(currentTime);
        productionOrder.setUpdateBy(operator);
        productionOrder.setUpdateTime(currentTime);
        productionOrder.setDelFlag("0");

        // 从设计单产品列表创建生产单产品列表
        List<ProductionProduct> productionProductList = new ArrayList<>();
        if (designOrder.getCyDesignOrderItemList() != null) {
            for (CyDesignOrderItem designOrderItem : designOrder.getCyDesignOrderItemList()) {
                ProductionProduct productionProduct = new ProductionProduct();
                productionProduct.setProductName(designOrderItem.getProductName());
                productionProduct.setProductParams(designOrderItem.getProductParams());
                productionProduct.setQuantity(designOrderItem.getQuantity());
                productionProduct.setCompletedQuantity(0L);
                productionProduct.setMaterialQuantity(0L);
                productionProduct.setProductType(designOrderItem.getProductType());
                productionProduct.setSpecification(designOrderItem.getSettle()); // 规格配置

                // 复制生产工序配置到产品中（JSON格式）
                if (StringUtils.isNotEmpty(designOrderItem.getProductionProcess())) {
                    productionProduct.setProductionProcessList(designOrderItem.getProductionProcess());
                }

                // 设置基础字段
                productionProduct.setCreateBy(operator);
                productionProduct.setCreateTime(currentTime);
                productionProduct.setUpdateBy(operator);
                productionProduct.setUpdateTime(currentTime);
                productionProduct.setDelFlag("0");

                productionProductList.add(productionProduct);
            }
        }
        productionOrder.setProductionProductList(productionProductList);

        // 保存生产单
        int result = productionOrderService.insertProductionOrder(productionOrder);

        if (result > 0) {
            // 更新设计单状态为'已下发生产'
            designOrder.setStatus("已下发生产");
            updateCyDesignOrderOrigin(designOrder);
            // 注意：状态同步逻辑会在updateCyDesignOrderOrigin中通过handleStatusCascade方法自动处理
        }

        return result;
    }

    /**
     * 新增设计单明细信息
     *
     * @param cyDesignOrder 设计单对象
     */
    public void insertCyDesignOrderItem(CyDesignOrder cyDesignOrder) {
        List<CyDesignOrderItem> cyDesignOrderItemList = cyDesignOrder.getCyDesignOrderItemList();
        Long id = cyDesignOrder.getId();
        if (StringUtils.isNotNull(cyDesignOrderItemList)) {
            List<CyDesignOrderItem> list = new ArrayList<CyDesignOrderItem>();
            for (CyDesignOrderItem cyDesignOrderItem : cyDesignOrderItemList) {
                cyDesignOrderItem.setDesignOrderId(id);
                cyDesignOrderItem.setCreateBy(cyDesignOrder.getCreateBy());
                cyDesignOrderItem.setCreateTime(cyDesignOrder.getCreateTime());
                cyDesignOrderItem.setUpdateBy(cyDesignOrder.getUpdateBy());
                cyDesignOrderItem.setUpdateTime(cyDesignOrder.getUpdateTime());
                list.add(cyDesignOrderItem);
            }
            if (!list.isEmpty()) {
                cyDesignOrderMapper.batchCyDesignOrderItem(list);
            }
        }
    }
}
