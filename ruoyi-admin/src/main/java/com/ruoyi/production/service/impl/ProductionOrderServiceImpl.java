package com.ruoyi.production.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.service.BaseService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.production.domain.ProductionOrder;
import com.ruoyi.production.domain.ProductionProduct;
import com.ruoyi.production.mapper.ProductionOrderMapper;
import com.ruoyi.production.service.IProductionOrderService;
import com.ruoyi.order.service.IOrderService;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.wrapper.OrderWrapper;
import com.ruoyi.order.service.ICustomQuotationService;
import com.ruoyi.order.domain.CustomQuotation;
import com.ruoyi.production.service.ICyDesignOrderService;
import com.ruoyi.production.domain.CyDesignOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-11
 */
@Service
public class ProductionOrderServiceImpl extends BaseService<ProductionOrder> implements IProductionOrderService {
    private static final Logger logger = LoggerFactory.getLogger(ProductionOrderServiceImpl.class);
    
    @Resource
    private ProductionOrderMapper productionOrderMapper;

    @Resource
    private IOrderService orderService;

    @Resource
    private ICustomQuotationService customQuotationService;

    @Resource
    private ICyDesignOrderService cyDesignOrderService;

    @Override
    public boolean checkCodeUnique(String code) {
        ProductionOrder query = new ProductionOrder();
        query.setCode(code);
        return Optional.of(query)
                .map(productionOrderMapper::selectProductionOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    /**
     * 查询生产单
     *
     * @param id 生产单主键
     * @return 生产单
     */
    @Override
    public ProductionOrder selectProductionOrderById(Long id) {
        return productionOrderMapper.selectProductionOrderById(id);
    }

    /**
     * 查询生产单列表
     *
     * @param productionOrder 生产单
     * @return 生产单
     */
    @Override
    public List<ProductionOrder> selectProductionOrderList(ProductionOrder productionOrder) {
        return productionOrderMapper.selectProductionOrderList(productionOrder);
    }

    /**
     * 新增生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionOrder(ProductionOrder productionOrder) {
        int rows = productionOrderMapper.insertProductionOrder(productionOrder);
        insertProductionProduct(productionOrder);
        return rows;
    }

    @Transactional
    @Override
    public int insertProductionOrderBatch(List<ProductionOrder> productionOrderList) {
        return StreamUtil.of(productionOrderList)
                .mapToInt(this::insertProductionOrder)
                .sum();
    }

    /**
     * 修改生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionOrder(ProductionOrder productionOrder) {
        // 获取更新前的状态
        ProductionOrder oldProductionOrder = productionOrderMapper.selectProductionOrderById(productionOrder.getId());
        String oldStatus = oldProductionOrder != null ? oldProductionOrder.getStatus() : null;
        
        productionOrderMapper.deleteProductionProductByProductionOrderId(productionOrder.getId());
        insertProductionProduct(productionOrder);
        productionOrder.setVersion(productionOrder.getVersion() + 1);

        int result = checkVersion(productionOrderMapper.updateProductionOrder(productionOrder));

        // 如果更新成功，检查状态变化并同步相关模块状态
        if (result > 0) {
            syncRelatedModuleStatus(productionOrder, oldStatus);
        }

        return result;
    }

    /**
     * 修改生产单 不包含子表数据
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionOrderOrigin(ProductionOrder productionOrder) {
        // 获取更新前的状态
        ProductionOrder oldProductionOrder = productionOrderMapper.selectProductionOrderById(productionOrder.getId());
        String oldStatus = oldProductionOrder != null ? oldProductionOrder.getStatus() : null;
        
        productionOrder.setVersion(productionOrder.getVersion() + 1);
        int result = checkVersion(productionOrderMapper.updateProductionOrder(productionOrder));

        // 如果更新成功，检查状态变化并同步相关模块状态
        if (result > 0) {
            syncRelatedModuleStatus(productionOrder, oldStatus);
        }

        return result;
    }

    @Transactional
    @Override
    public int updateProductionOrderBatch(List<ProductionOrder> productionOrderList) {
        return StreamUtil.of(productionOrderList)
                .mapToInt(this::updateProductionOrder)
                .sum();
    }

    /**
     * 批量删除生产单 - (逻辑删除)
     *
     * @param ids 需要删除的生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIds(Long[] ids) {
        return productionOrderMapper.deleteProductionOrderByIds(ids);
    }

    /**
     * 批量删除生产单 - (物理删除)
     *
     * @param ids 需要删除的生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIdsReal(Long[] ids) {
        Stream.of(ids).forEach(id -> {
            productionOrderMapper.deleteProductionProductByProductionOrderId(id);
        });
        return productionOrderMapper.deleteProductionOrderByIdsReal(ids);
    }

    /**
     * 删除生产单信息 - (逻辑删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderById(Long id) {
        return productionOrderMapper.deleteProductionOrderById(id);
    }

    /**
     * 删除生产单信息 - (物理删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIdReal(Long id) {
        productionOrderMapper.deleteProductionProductByProductionOrderId(id);
        return productionOrderMapper.deleteProductionOrderByIdReal(id);
    }

    /**
     * 新增生产单产品
     */
    public void insertProductionProduct(ProductionOrder productionOrder) {
        List<ProductionProduct> productionProductList = productionOrder.getProductionProductList();
        Long id = productionOrder.getId();
        if (productionProductList != null && productionProductList.size() > 0) {
            for (ProductionProduct productionProduct : productionProductList) {
                productionProduct.setProductionOrderId(id);
            }
            productionOrderMapper.batchProductionProduct(productionProductList);
        }
    }

    /**
     * 同步相关模块状态
     *
     * @param productionOrder 生产单
     * @param oldStatus       更新前的状态
     */
    private void syncRelatedModuleStatus(ProductionOrder productionOrder, String oldStatus) {
        String newStatus = productionOrder.getStatus();

        // 如果状态没有变化，不需要同步
        if (newStatus == null || newStatus.equals(oldStatus)) {
            return;
        }

        logger.info("生产单[{}]状态从[{}]变更为[{}]，开始同步相关模块状态",
                productionOrder.getCode(), oldStatus, newStatus);

        try {
            // 同步订单状态
            syncOrderStatus(productionOrder, newStatus);

            // 同步核价单状态
            syncQuotationStatus(productionOrder, newStatus);

            // 同步设计单状态
            syncDesignOrderStatus(productionOrder, newStatus);

            logger.info("生产单[{}]相关模块状态同步完成", productionOrder.getCode());

        } catch (Exception e) {
            logger.error("同步相关模块状态失败: {}", e.getMessage(), e);
            // 这里可以选择抛出异常或记录错误日志
            // throw new ServiceException("同步相关模块状态失败: " + e.getMessage());
        }
    }

    /**
     * 同步订单状态
     *
     * @param productionOrder 生产单
     * @param newStatus       新状态
     */
    private void syncOrderStatus(ProductionOrder productionOrder, String newStatus) {
        if (productionOrder.getOrderId() == null) {
            return;
        }

        try {
            OrderWrapper order = orderService.selectOrderById(productionOrder.getOrderId());
            if (order == null) {
                logger.warn("未找到关联的订单，订单ID: {}", productionOrder.getOrderId());
                return;
            }

            String targetOrderStatus = mapProductionStatusToOrderStatus(newStatus);
            if (targetOrderStatus != null && !targetOrderStatus.equals(order.getStatus())) {
                order.setStatus(targetOrderStatus);
                orderService.updateOrderOrigin(order);
                logger.info("订单[{}]状态已同步更新为[{}]", order.getCode(), targetOrderStatus);
            }

        } catch (Exception e) {
            logger.error("同步订单状态失败: {}", e.getMessage(), e);
        }
    }

    /**
     * 同步核价单状态
     *
     * @param productionOrder 生产单
     * @param newStatus       新状态
     */
    private void syncQuotationStatus(ProductionOrder productionOrder, String newStatus) {
        if (productionOrder.getQuotationId() == null) {
            return;
        }

        try {
            CustomQuotation quotation = customQuotationService.selectCustomQuotationById(productionOrder.getQuotationId());
            if (quotation == null) {
                logger.warn("未找到关联的核价单，核价单ID: {}", productionOrder.getQuotationId());
                return;
            }

            String targetQuotationStatus = mapProductionStatusToQuotationStatus(newStatus);
            if (targetQuotationStatus != null && !targetQuotationStatus.equals(quotation.getStatus())) {
                quotation.setStatus(targetQuotationStatus);
                customQuotationService.updateCustomQuotationOrigin(quotation);
                logger.info("核价单[{}]状态已同步更新为[{}]", quotation.getCode(), targetQuotationStatus);
            }

        } catch (Exception e) {
            logger.error("同步核价单状态失败: {}", e.getMessage(), e);
        }
    }

    /**
     * 同步设计单状态
     *
     * @param productionOrder 生产单
     * @param newStatus       新状态
     */
    private void syncDesignOrderStatus(ProductionOrder productionOrder, String newStatus) {
        if (productionOrder.getDesignOrderId() == null) {
            return;
        }

        try {
            CyDesignOrder designOrder = cyDesignOrderService.selectCyDesignOrderById(productionOrder.getDesignOrderId());
            if (designOrder == null) {
                logger.warn("未找到关联的设计单，设计单ID: {}", productionOrder.getDesignOrderId());
                return;
            }

            String targetDesignOrderStatus = mapProductionStatusToDesignOrderStatus(newStatus);
            if (targetDesignOrderStatus != null && !targetDesignOrderStatus.equals(designOrder.getStatus())) {
                designOrder.setStatus(targetDesignOrderStatus);
                cyDesignOrderService.updateCyDesignOrderOrigin(designOrder);
                logger.info("设计单[{}]状态已同步更新为[{}]", designOrder.getCode(), targetDesignOrderStatus);
            }

        } catch (Exception e) {
            logger.error("同步设计单状态失败: {}", e.getMessage(), e);
        }
    }

    /**
     * 映射生产单状态到订单状态
     *
     * @param productionStatus 生产单状态
     * @return 订单状态
     */
    private String mapProductionStatusToOrderStatus(String productionStatus) {
        switch (productionStatus) {
            case "等待生产":
                return null; // 等待生产时不同步订单状态
            case "生产中":
                return "生产中";
            case "生产完成":
                return "生产完成";
            default:
                return null;
        }
    }

    /**
     * 映射生产单状态到核价单状态
     *
     * @param productionStatus 生产单状态
     * @return 核价单状态
     */
    private String mapProductionStatusToQuotationStatus(String productionStatus) {
        switch (productionStatus) {
            case "等待生产":
                return null; // 等待生产时不同步核价单状态
            case "生产中":
                return "生产中";
            case "生产完成":
                return "生产完成";
            default:
                return null;
        }
    }

    /**
     * 映射生产单状态到设计单状态
     *
     * @param productionStatus 生产单状态
     * @return 设计单状态
     */
    private String mapProductionStatusToDesignOrderStatus(String productionStatus) {
        switch (productionStatus) {
            case "等待生产":
                return null; // 等待生产时不同步设计单状态，保持"已下发生产"
            case "生产中":
                return "生产中";
            case "生产完成":
                return "生产完成";
            default:
                return null;
        }
    }
}
