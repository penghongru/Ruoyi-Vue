package com.ruoyi.shipping.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.core.service.BaseService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.order.domain.wrapper.OrderWrapper;
import com.ruoyi.order.service.IOrderService;
import com.ruoyi.shipping.domain.DeliveryOrder;
import com.ruoyi.shipping.domain.DeliveryOrderItem;
import com.ruoyi.shipping.domain.ShippingOrder;
import com.ruoyi.shipping.domain.ShippingOrderItem;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderItemWrapper;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderWrapper;
import com.ruoyi.shipping.domain.wrapper.ShippingOrderWrapper;
import com.ruoyi.shipping.mapper.DeliveryOrderMapper;
import com.ruoyi.shipping.service.IDeliveryOrderItemService;
import com.ruoyi.shipping.service.IDeliveryOrderService;
import com.ruoyi.shipping.service.IShippingOrderItemService;
import com.ruoyi.shipping.service.IShippingOrderService;
import com.ruoyi.stock.domain.InventoryStock;
import com.ruoyi.stock.domain.wrapper.InventoryStockWrapper;
import com.ruoyi.stock.service.IInventoryStockService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 送货单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class DeliveryOrderServiceImpl extends BaseService<DeliveryOrderWrapper> implements IDeliveryOrderService {
    private static final Logger logger = LoggerFactory.getLogger(DeliveryOrderServiceImpl.class);

    @Resource
    private DeliveryOrderMapper deliveryOrderMapper;

    @Resource
    private IDeliveryOrderItemService deliveryOrderItemService;

    @Resource
    private IShippingOrderService shippingOrderService;

    @Resource
    private IShippingOrderItemService shippingOrderItemService;
    @Resource
    private IOrderService orderService;
    @Resource
    private IInventoryStockService inventoryStockService;

    @Override
    public boolean checkCodeUnique(String code) {
        DeliveryOrder query = new DeliveryOrder();
        query.setCode(code);
        return Optional.of(query)
                .map(deliveryOrderMapper::selectDeliveryOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public DeliveryOrderWrapper wrapper(DeliveryOrder deliveryOrder) {
        DeliveryOrderWrapper wrapper = new DeliveryOrderWrapper(deliveryOrder);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(DeliveryOrderWrapper wrapper, ServiceFunction<DeliveryOrderWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询送货单
     *
     * @param id 送货单主键
     * @return 送货单
     */
    @Override
    public DeliveryOrderWrapper selectDeliveryOrderById(Long id) {
        return this.wrapper(deliveryOrderMapper.selectDeliveryOrderById(id));
    }

    /**
     * 查询送货单列表
     *
     * @param deliveryOrder 送货单
     * @return 送货单
     */
    @Override
    public List<DeliveryOrder> selectDeliveryOrderList(DeliveryOrder deliveryOrder) {
        return deliveryOrderMapper.selectDeliveryOrderList(deliveryOrder);
    }

    /**
     * 新增送货单
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertDeliveryOrder(DeliveryOrderWrapper deliveryOrder) {
        return this.addRel(deliveryOrder, wrapper -> {
            int rows = deliveryOrderMapper.insertDeliveryOrder(deliveryOrder);
            insertDeliveryOrderItem(deliveryOrder);
            return rows;
        });
    }

    @Transactional
    @Override
    public int insertDeliveryOrderBatch(List<DeliveryOrderWrapper> deliveryOrderList) {
        return StreamUtil.of(deliveryOrderList)
                .mapToInt(this::insertDeliveryOrder)
                .sum();
    }

    /**
     * 修改送货单
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateDeliveryOrder(DeliveryOrderWrapper deliveryOrder) {
        // 获取原始数据进行状态流转验证
        DeliveryOrder oldDeliveryOrder = deliveryOrderMapper.selectDeliveryOrderById(deliveryOrder.getId());
        if (oldDeliveryOrder != null && deliveryOrder.getStatus() != null
                && !oldDeliveryOrder.getStatus().equals(deliveryOrder.getStatus())) {
            // 验证状态流转是否合法
            validateStatusTransition(oldDeliveryOrder.getStatus(), deliveryOrder.getStatus());
        }

        this.deleteRel(deliveryOrder.getId());
        deliveryOrderMapper.deleteDeliveryOrderItemByOrderId(deliveryOrder.getId());
        insertDeliveryOrderItem(deliveryOrder);
        deliveryOrder.setVersion(oldDeliveryOrder.getVersion() + 1);
        return checkVersion(this.addRel(deliveryOrder, deliveryOrderMapper::updateDeliveryOrder));
    }

    /**
     * 验证状态流转是否合法
     *
     * @param oldStatus 原状态
     * @param newStatus 新状态
     */
    private void validateStatusTransition(String oldStatus, String newStatus) {
        if (oldStatus == null || newStatus == null) {
            return;
        }

        boolean isValid = false;

        switch (oldStatus) {
            case "待送货":
                // 待送货状态只能流转到送货中
                isValid = "送货中".equals(newStatus) || "待送货".equals(newStatus);
                break;
            case "送货中":
                // 送货中状态只能流转到已送达
                isValid = "已送达".equals(newStatus) || "送货中".equals(newStatus);
                break;
            case "已送达":
                // 已送达状态不能再修改
                isValid = "已送达".equals(newStatus);
                break;
            default:
                isValid = true;
                break;
        }

        if (!isValid) {
            throw new ServiceException("送货单状态流转不合法，" + oldStatus + "状态不能直接变更为" + newStatus);
        }
    }

    /**
     * 修改送货单 不包含子表数据
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateDeliveryOrderOrigin(DeliveryOrderWrapper deliveryOrder) {
        // 获取原始数据进行状态流转验证
        DeliveryOrder oldDeliveryOrder = deliveryOrderMapper.selectDeliveryOrderById(deliveryOrder.getId());
        if (oldDeliveryOrder != null && deliveryOrder.getStatus() != null
                && !oldDeliveryOrder.getStatus().equals(deliveryOrder.getStatus())) {
            // 验证状态流转是否合法
            validateStatusTransition(oldDeliveryOrder.getStatus(), deliveryOrder.getStatus());
        }

        deliveryOrder.setVersion(deliveryOrder.getVersion() + 1);
        return checkVersion(deliveryOrderMapper.updateDeliveryOrder(deliveryOrder));
    }

    @Transactional
    @Override
    public int updateDeliveryOrderBatch(List<DeliveryOrderWrapper> deliveryOrderList) {
        return StreamUtil.of(deliveryOrderList)
                .mapToInt(this::updateDeliveryOrder)
                .sum();
    }

    /**
     * 批量删除送货单 - (逻辑删除)
     *
     * @param ids 需要删除的送货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return deliveryOrderMapper.deleteDeliveryOrderByIds(ids);
    }

    /**
     * 批量删除送货单 - (物理删除)
     *
     * @param ids 需要删除的送货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderByIdsReal(Long[] ids) {
        deliveryOrderMapper.deleteDeliveryOrderItemByOrderIds(ids);
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return deliveryOrderMapper.deleteDeliveryOrderByIdsReal(ids);
    }

    /**
     * 删除送货单信息 - (逻辑删除)
     *
     * @param id 送货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderById(Long id) {
        this.deleteRel(id);
        return deliveryOrderMapper.deleteDeliveryOrderById(id);
    }

    /**
     * 删除送货单信息 - (物理删除)
     *
     * @param id 送货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderByIdReal(Long id) {
        deliveryOrderMapper.deleteDeliveryOrderItemByOrderId(id);
        this.deleteRel(id);
        return deliveryOrderMapper.deleteDeliveryOrderByIdReal(id);
    }

    /**
     * 新增送货单子信息
     *
     * @param deliveryOrder 送货单对象
     */
    public void insertDeliveryOrderItem(DeliveryOrder deliveryOrder) {
        List<DeliveryOrderItem> deliveryOrderItemList = deliveryOrder.getDeliveryOrderItemList();
        Long id = deliveryOrder.getId();
        if (StringUtils.isNotNull(deliveryOrderItemList)) {
            List<DeliveryOrderItem> list = new ArrayList<DeliveryOrderItem>();
            for (DeliveryOrderItem deliveryOrderItem : deliveryOrderItemList) {
                deliveryOrderItem.setOrderId(id);
                deliveryOrderItem.setCreateBy(deliveryOrder.getCreateBy());
                deliveryOrderItem.setCreateTime(deliveryOrder.getCreateTime());
                deliveryOrderItem.setUpdateBy(deliveryOrder.getUpdateBy());
                deliveryOrderItem.setUpdateTime(deliveryOrder.getUpdateTime());
                list.add(deliveryOrderItem);
            }
            if (!list.isEmpty()) {
                deliveryOrderMapper.batchDeliveryOrderItem(list);
            }
        }
    }

    /**
     * 根据出货单创建送货单
     *
     * @param shippingOrderId 出货单ID
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int createFromShippingOrder(Long shippingOrderId) {
        // 1. 获取出货单信息
        ShippingOrder shippingOrder = shippingOrderService.selectShippingOrderById(shippingOrderId);
        if (shippingOrder == null) {
            logger.error("未找到指定出货单, ID: {}", shippingOrderId);
            throw new ServiceException("未找到指定出货单");
        }
        logger.info("开始根据出货单[{}]创建送货单", shippingOrder.getCode());
        // 获取订单信息
        JSONObject orderMetadataObj = JSONObject.parseObject(shippingOrder.getMetadata());
        Long orderId = orderMetadataObj.getLong("orderId");
        String orderCode = orderMetadataObj.getString("orderCode");
        OrderWrapper order = orderService.selectOrderById(orderId);

        // 2. 验证出货单状态
        if (!"待出货".equals(shippingOrder.getStatus())) {
            logger.error("出货单[{}]状态为[{}]，不是'待出货'状态，无法创建送货单",
                    shippingOrder.getCode(), shippingOrder.getStatus());
            throw new ServiceException("只能基于'待出货'状态的出货单创建送货单");
        }
        logger.info("出货单[{}]状态验证通过", shippingOrder.getCode());

        // 3. 查询出货单产品列表
        ShippingOrderItem queryParam = new ShippingOrderItem();
        queryParam.setOrderId(shippingOrderId);
        List<ShippingOrderItem> shippingOrderItems = shippingOrderItemService.selectShippingOrderItemList(queryParam);
        if (shippingOrderItems == null || shippingOrderItems.isEmpty()) {
            logger.error("出货单[{}]中没有产品信息", shippingOrder.getCode());
            throw new ServiceException("出货单中没有产品信息");
        }
        logger.info("出货单[{}]包含{}个产品项目", shippingOrder.getCode(), shippingOrderItems.size());

        // 3.1 验证联系人信息
        if (StringUtils.isEmpty(shippingOrder.getContactPerson())) {
            logger.error("出货单[{}]的联系人信息未填写", shippingOrder.getCode());
            throw new ServiceException("出货单的联系人信息未填写，无法创建送货单");
        }
        logger.info("出货单[{}]联系人信息验证通过: {}", shippingOrder.getCode(), shippingOrder.getContactPerson());

        // 3.2 验证负责人信息
        for (ShippingOrderItem item : shippingOrderItems) {
            if (StringUtils.isEmpty(item.getResponsiblePerson())) {
                logger.error("出货单[{}]中产品[{}]的负责人信息未填写",
                        shippingOrder.getCode(), item.getProductName());
                throw new ServiceException("出货单明细中存在未填写负责人信息的项目，无法创建送货单");
            }
        }
        logger.info("出货单[{}]所有产品项目的负责人信息验证通过", shippingOrder.getCode());

        // 3.3 验证库存是否充足
        StringBuilder insufficientStockMessages = new StringBuilder();
        logger.info("开始验证出货单[{}]中各产品的库存是否充足", shippingOrder.getCode());

        for (ShippingOrderItem item : shippingOrderItems) {
            // 查询当前库存
            int availableStock = getAvailableStock(item.getProductName(), item.getProductParams());
            logger.info("产品[{}]规格[{}]的可用库存为: {}，需求数量: {}",
                    item.getProductName(),
                    item.getProductParams(),
                    availableStock,
                    item.getQuantity());

            if (availableStock < item.getQuantity()) {
                String message = String.format("产品[%s]规格[%s]库存不足，需要: %d，实际库存: %d。\n",
                        item.getProductName(),
                        item.getProductParams(),
                        item.getQuantity(),
                        availableStock);
                insufficientStockMessages.append(message);
                logger.error(message.trim());
            }
        }

        if (insufficientStockMessages.length() > 0) {
            String errorMessage = "库存不足，无法创建送货单：\n" + insufficientStockMessages.toString();
            logger.error("出货单[{}]库存验证失败: {}", shippingOrder.getCode(), errorMessage);
            throw new ServiceException(errorMessage);
        }

        logger.info("出货单[{}]所有产品库存验证通过", shippingOrder.getCode());

        // 4. 创建送货单
        DeliveryOrderWrapper deliveryOrder = new DeliveryOrderWrapper();

        // 设置送货单基本信息
        deliveryOrder.setCode(generateDeliveryCode()); // 生成送货单编号
        deliveryOrder.setCompanyName(shippingOrder.getContactPerson()); // 使用出货单联系人作为公司名称
        deliveryOrder.setReceiver(shippingOrder.getContactPerson()); // 使用出货单联系人作为收货人
        deliveryOrder.setReceiverPhone(""); // 默认为空，需要用户补充
        deliveryOrder.setDeliveryAddress(""); // 默认为空，需要用户补充
        deliveryOrder.setDeliveryDate(DateUtils.getNowDate()); // 设置为当前日期
        deliveryOrder.setStatus("待送货"); // 设置初始状态为待送货
        deliveryOrder.setRemark("由出货单[" + shippingOrder.getCode() + "]自动创建");

        // 保存出货单相关信息到元数据
        deliveryOrder.setMetadata(JSONObject.toJSONString(ImmutableMap.of(
                "orderId", orderId,
                "orderCode", orderCode,
                "shippingOrderId", shippingOrder.getId(),
                "shippingOrderCode", shippingOrder.getCode()
        )));

        // 设置创建人信息
        String username = SecurityUtils.getUsername();
        Date nowDate = DateUtils.getNowDate();
        deliveryOrder.setCreateBy(username);
        deliveryOrder.setCreateTime(nowDate);
        deliveryOrder.setUpdateBy(username);
        deliveryOrder.setUpdateTime(nowDate);
        deliveryOrder.setTenantId(getTenantId());

        // 5. 保存送货单
        int rows = insertDeliveryOrder(deliveryOrder);
        if (rows <= 0) {
            throw new ServiceException("创建送货单失败");
        }

        // 6. 创建送货单项目
        for (ShippingOrderItem shippingOrderItem : shippingOrderItems) {
            // 6.1 创建送货单项目
            DeliveryOrderItem item = new DeliveryOrderItem();
            item.setOrderId(deliveryOrder.getId());
            item.setProductName(shippingOrderItem.getProductName());
            item.setSpecName(shippingOrderItem.getSpecName());
            item.setProductParams(shippingOrderItem.getProductParams());
            item.setQuantity(shippingOrderItem.getQuantity());
            item.setTenantId(getTenantId());
            item.setCreateBy(username);
            item.setCreateTime(nowDate);
            item.setUpdateBy(username);
            item.setUpdateTime(nowDate);

            // 保存送货单项目
            DeliveryOrderItemWrapper itemWrapper = deliveryOrderItemService.wrapper(item);
            deliveryOrderItemService.insertDeliveryOrderItem(itemWrapper);

            // 6.2 扣减库存
            boolean stockReduced = reduceStock(
                    shippingOrderItem.getProductName(),
                    shippingOrderItem.getSpecName(),
                    shippingOrderItem.getQuantity().intValue());

            if (!stockReduced) {
                logger.warn("产品[{}]规格[{}]库存扣减失败，数量: {}",
                        shippingOrderItem.getProductName(),
                        shippingOrderItem.getSpecName(),
                        shippingOrderItem.getQuantity());
                // 注意：这里可以选择是否要抛出异常中断流程
                // 如果为了数据一致性，应该抛出异常并回滚事务
                // throw new ServiceException("库存扣减失败，请联系管理员");

                // 或者只记录警告，后续由人工处理
            }
        }
        // 7. 更新出货单状态为"已出货"
        shippingOrder.setStatus("已出货");
        shippingOrder.setUpdateBy(username);
        shippingOrder.setUpdateTime(nowDate);

        shippingOrder.setMetadata(JSONObject.toJSONString(ImmutableMap.of(
                "orderId", orderId,
                "orderCode", orderCode,
                "deliveryOrderId", deliveryOrder.getId(),
                "deliveryOrderCode", deliveryOrder.getCode()
        )));
        shippingOrderService.updateShippingOrderOrigin(shippingOrderService.wrapper(shippingOrder));
        order.setMetadata(JSONObject.toJSONString(ImmutableMap.of(
                "shippingOrderId", shippingOrder.getId(),
                "shippingOrderCode", shippingOrder.getCode(),
                "deliveryOrderId", deliveryOrder.getId(),
                "deliveryOrderCode", deliveryOrder.getCode()
        )));
        order.setStatus("送货中");
        orderService.updateOrderOrigin(order);
        return rows;
    }

    @Transactional
    @Override
    public String cancel(Long id) {
        DeliveryOrderWrapper deliveryOrder = selectDeliveryOrderById(id);
        JSONObject metadata = JSONObject.parseObject(deliveryOrder.getMetadata());
        Long orderId = metadata.getLong("orderId");
        OrderWrapper order = orderService.selectOrderById(orderId);
        JSONObject orderMetadata = JSONObject.parseObject(order.getMetadata());
        orderMetadata.remove("deliverOrderId");
        orderMetadata.remove("deliverOrderCode");
        order.setStatus("出货中");
        Long shippingOrderId = metadata.getLong("shippingOrderId");
        ShippingOrderWrapper shippingOrder = shippingOrderService.selectShippingOrderById(shippingOrderId);
        JSONObject shippingOrderMetadata = JSONObject.parseObject(shippingOrder.getMetadata());
        shippingOrderMetadata.remove("deliverOrderId");
        shippingOrderMetadata.remove("deliverOrderCode");
        shippingOrder.setStatus("待出货");
        deliveryOrder.setStatus("已取消");
        for (DeliveryOrderItem item : deliveryOrder.getDeliveryOrderItemList()) {
            InventoryStock query = new InventoryStock();
            query.setProductName(item.getProductName());
            query.setSpecName(item.getSpecName());
            StreamUtil.of(inventoryStockService.selectInventoryStockList(query))
                    .findFirst()
                    .map(InventoryStockWrapper::new)
                    .ifPresent(stock -> {
                        stock.setStockQuantity(stock.getStockQuantity() + item.getQuantity());
                        inventoryStockService.updateInventoryStock(stock);
                    });
        }
        order.setMetadata(JSONObject.toJSONString(orderMetadata));
        orderService.updateOrderOrigin(order);
        shippingOrder.setMetadata(JSONObject.toJSONString(shippingOrderMetadata));
        shippingOrderService.updateShippingOrderOrigin(shippingOrder);
        updateDeliveryOrderOrigin(deliveryOrder);
        return "success";
    }

    /**
     * 生成送货单编号
     *
     * @return 送货单编号
     */
    private String generateDeliveryCode() {
        return "DL" + DateUtils.dateTimeNow() + Seq.getId("SEQ_DL");
    }

    /**
     * 获取产品可用库存
     *
     * @param productName   产品名称
     * @param productParams 产品参数
     * @return 可用库存数量
     */
    private int getAvailableStock(String productName, String productParams) {
        try {
            // 可以在这里添加日志
            logger.info("查询产品[{}]规格[{}]的库存", productName, productParams);
            InventoryStock query = new InventoryStock();
            query.setProductName(productName);
            query.setProductParams(productParams);
            Optional<InventoryStock> stockOpt = StreamUtil.of(inventoryStockService.selectInventoryStockList(query))
                    .findFirst();
            if (!stockOpt.isPresent()) {
                return 0;
            }
            return stockOpt.map(InventoryStock::getStockQuantity).map(Long::intValue).orElse(0);
        } catch (Exception e) {
            logger.error("查询库存失败", e);
            return 0; // 查询失败时，假设库存为0，确保安全
        }
    }

    /**
     * 扣减产品库存
     *
     * @param productName 产品名称
     * @param specName    规格
     * @param quantity    扣减数量
     * @return 是否扣减成功
     */
    private boolean reduceStock(String productName, String specName, int quantity) {
        InventoryStock query = new InventoryStock();
        query.setProductName(productName);
        query.setSpecName(specName);
        StreamUtil.of(inventoryStockService.selectInventoryStockList(query))
                .findFirst()
                .map(InventoryStockWrapper::new)
                .ifPresent(stock -> {
                    stock.setStockQuantity(stock.getStockQuantity() - quantity);
                    inventoryStockService.updateInventoryStock(stock);
                });
        return true;
    }
}
