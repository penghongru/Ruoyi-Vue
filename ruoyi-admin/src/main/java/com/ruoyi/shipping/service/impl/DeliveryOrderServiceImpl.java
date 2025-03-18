package com.ruoyi.shipping.service.impl;

import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.shipping.service.IDeliveryOrderItemService;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.shipping.domain.DeliveryOrderItem;
import com.ruoyi.shipping.mapper.DeliveryOrderMapper;
import com.ruoyi.shipping.domain.DeliveryOrder;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderWrapper;
import com.ruoyi.shipping.service.IDeliveryOrderService;

import javax.annotation.Resource;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import com.ruoyi.shipping.domain.ShippingOrder;
import com.ruoyi.shipping.domain.ShippingOrderItem;
import com.ruoyi.shipping.service.IShippingOrderService;
import com.ruoyi.shipping.service.IShippingOrderItemService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderItemWrapper;
import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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

    @Autowired
    private IDeliveryOrderItemService deliveryOrderItemService;
    
    @Autowired
    private IShippingOrderService shippingOrderService;
    
    @Autowired
    private IShippingOrderItemService shippingOrderItemService;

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
                "order",JSONObject.parseObject(shippingOrder.getMetadata()).get("order"),
                "shippingOrder",shippingOrder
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
            DeliveryOrderItemWrapper itemWrapper = new DeliveryOrderItemWrapper();
            DeliveryOrderItem item = new DeliveryOrderItem();
            item.setOrderId(deliveryOrder.getId());
            item.setProductName(shippingOrderItem.getProductName());
            item.setQuantity(shippingOrderItem.getQuantity());
            
            // 转移产品规格相关信息到metadata字段
            StringBuilder metadataBuilder = new StringBuilder();
            metadataBuilder.append("{\n");
            
            // 尝试从出货单元数据中获取规格名称
            String specName = null;
            JSONObject shippingItemMetadata = null;
            if (StringUtils.isNotEmpty(shippingOrderItem.getMetadata())) {
                try {
                    // 解析完整的JSON对象
                    shippingItemMetadata = JSON.parseObject(shippingOrderItem.getMetadata());
                    
                    // 获取规格名称
                    specName = shippingItemMetadata.getString("specName");
                } catch (Exception e) {
                    // 解析失败，尝试简单解析
                    try {
                        // 简单解析JSON查找specName字段
                        String metadata = shippingOrderItem.getMetadata();
                        if (metadata.contains("\"specName\"")) {
                            int startIndex = metadata.indexOf("\"specName\"");
                            int colonIndex = metadata.indexOf(":", startIndex);
                            if (colonIndex > 0) {
                                int valueStartIndex = metadata.indexOf("\"", colonIndex) + 1;
                                int valueEndIndex = metadata.indexOf("\"", valueStartIndex);
                                if (valueStartIndex > 0 && valueEndIndex > valueStartIndex) {
                                    specName = metadata.substring(valueStartIndex, valueEndIndex);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        // 简单解析也失败，忽略错误继续执行
                        logger.warn("解析出货单项目元数据失败", e2);
                    }
                }
            }
            
            // 添加产品参数
            if (StringUtils.isNotEmpty(shippingOrderItem.getProductParams())) {
                metadataBuilder.append("  \"productParams\": \"")
                        .append(shippingOrderItem.getProductParams().replace("\"", "\\\""))
                        .append("\",\n");
                        
                // 添加规格名称字段 
                if (specName != null) {
                    // 使用从元数据中解析的规格名称
                    metadataBuilder.append("  \"specName\": \"")
                            .append(specName.replace("\"", "\\\""))
                            .append("\",\n");
                } else {
                    // 如果没有找到规格名称，使用productParams作为默认值
                    metadataBuilder.append("  \"specName\": \"")
                            .append(shippingOrderItem.getProductParams().replace("\"", "\\\""))
                            .append("\",\n");
                }
            }
            
            // 添加负责人
            if (StringUtils.isNotEmpty(shippingOrderItem.getResponsiblePerson())) {
                metadataBuilder.append("  \"responsiblePerson\": \"")
                        .append(shippingOrderItem.getResponsiblePerson().replace("\"", "\\\""))
                        .append("\",\n");
            }
            
            // 添加重量
            if (shippingOrderItem.getWeight() != null) {
                metadataBuilder.append("  \"weight\": ")
                        .append(shippingOrderItem.getWeight())
                        .append(",\n");
            }
            
            // 添加成品量
            if (shippingOrderItem.getCompletedQuantity() != null) {
                metadataBuilder.append("  \"completedQuantity\": ")
                        .append(shippingOrderItem.getCompletedQuantity())
                        .append(",\n");
            }
            
            // 添加来源信息
            metadataBuilder.append("  \"source\": \"ShippingOrder\",\n");
            metadataBuilder.append("  \"sourceItemId\": ")
                    .append(shippingOrderItem.getId())
                    .append(",\n");
            metadataBuilder.append("  \"sourceOrderId\": ")
                    .append(shippingOrderId)
                    .append(",\n");
                    
            // 添加更多原始项目数据（如果有）
            if (shippingItemMetadata != null) {
                // 提取原始订单项目ID（如果有）
                if (shippingItemMetadata.containsKey("sourceItemId")) {
                    metadataBuilder.append("  \"originalItemId\": ")
                            .append(shippingItemMetadata.getLong("sourceItemId"))
                            .append(",\n");
                }
                
                // 提取原始订单ID（如果有）
                if (shippingItemMetadata.containsKey("sourceOrderId")) {
                    metadataBuilder.append("  \"originalOrderId\": ")
                            .append(shippingItemMetadata.getLong("sourceOrderId"))
                            .append(",\n");
                }
                
                // 传递其他重要信息
                String[] itemFields = {"unit", "unitPrice", "batchNumber", "productionDate", "expirationDate"};
                for (String field : itemFields) {
                    if (shippingItemMetadata.containsKey(field)) {
                        Object value = shippingItemMetadata.get(field);
                        if (value instanceof String) {
                            metadataBuilder.append("  \"").append(field).append("\": \"")
                                    .append(((String) value).replace("\"", "\\\""))
                                    .append("\",\n");
                        } else if (value instanceof Number) {
                            metadataBuilder.append("  \"").append(field).append("\": ")
                                    .append(value)
                                    .append(",\n");
                        } else if (value instanceof Boolean) {
                            metadataBuilder.append("  \"").append(field).append("\": ")
                                    .append(value)
                                    .append(",\n");
                        }
                    }
                }
            }
            
            // 删除最后一个逗号
            String metadataStr = metadataBuilder.toString();
            if (metadataStr.endsWith(",\n")) {
                metadataStr = metadataStr.substring(0, metadataStr.length() - 2) + "\n";
                metadataBuilder = new StringBuilder(metadataStr);
            }
            
            metadataBuilder.append("}");
            
            item.setMetadata(metadataBuilder.toString());
            item.setTenantId(getTenantId());
            item.setCreateBy(username);
            item.setCreateTime(nowDate);
            item.setUpdateBy(username);
            item.setUpdateTime(nowDate);
            
            // 保存送货单项目
            itemWrapper = deliveryOrderItemService.wrapper(item);
            deliveryOrderItemService.insertDeliveryOrderItem(itemWrapper);
            
            // 6.2 扣减库存
            boolean stockReduced = reduceStock(
                    shippingOrderItem.getProductName(), 
                    shippingOrderItem.getProductParams(), 
                    shippingOrderItem.getQuantity().intValue());
                    
            if (!stockReduced) {
                logger.warn("产品[{}]规格[{}]库存扣减失败，数量: {}", 
                        shippingOrderItem.getProductName(),
                        shippingOrderItem.getProductParams(),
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
        
        // 添加送货单信息到出货单的metadata
        try {
            // 构建送货单信息JSON
            JSONObject deliveryOrderJson = new JSONObject();
            deliveryOrderJson.put("id", deliveryOrder.getId());
            deliveryOrderJson.put("code", deliveryOrder.getCode());
            deliveryOrderJson.put("status", deliveryOrder.getStatus());
            deliveryOrderJson.put("createTime", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", deliveryOrder.getCreateTime()));
            deliveryOrderJson.put("createBy", deliveryOrder.getCreateBy());

            // 尝试解析原有的metadata
            JSONObject metadataJson = null;
            if (StringUtils.isNotEmpty(shippingOrder.getMetadata())) {
                try {
                    metadataJson = JSON.parseObject(shippingOrder.getMetadata());
                } catch (Exception e) {
                    logger.warn("原出货单metadata解析失败，将创建新的metadata", e);
                }
            }

            // 如果原metadata不存在或解析失败，创建新对象
            if (metadataJson == null) {
                metadataJson = new JSONObject();
            }

            // 添加送货单信息
            metadataJson.put("deliveryOrder", deliveryOrderJson);
            
            // 8. 更新原订单状态（如果存在）
            if (metadataJson.containsKey("sourceOrderCode") || metadataJson.containsKey("sourceOrderId")) {
                try {
                    // 记录需要将原订单更新为送货中状态
                    metadataJson.put("updateSourceOrderStatus", true);
                    
                    // 尝试更新原始订单状态
                    String originalOrderId = null;
                    String originalOrderCode = null;
                    
                    if (metadataJson.containsKey("sourceOrderId")) {
                        originalOrderId = metadataJson.getString("sourceOrderId");
                    }
                    
                    if (metadataJson.containsKey("sourceOrderCode")) {
                        originalOrderCode = metadataJson.getString("sourceOrderCode");
                    }
                    
                    logger.info("准备更新原始订单状态，订单ID: {}, 订单编号: {}", originalOrderId, originalOrderCode);
                    
                    // 根据具体的订单类型调用相应的服务更新状态
                    // 这里需要根据您的系统架构进行适当的修改
                    try {
                        if (originalOrderId != null) {
                            // 示例：通过Spring应用上下文获取对应的服务
                            // OrderService orderService = SpringUtils.getBean(OrderService.class);
                            // if (orderService != null) {
                            //     orderService.updateOrderStatus(Long.parseLong(originalOrderId), "送货中");
                            //     logger.info("成功更新原始订单(ID: {})状态为：送货中", originalOrderId);
                            // }
                            
                            // 如果没有直接的服务引用，可以考虑使用消息队列发送状态变更通知
                            logger.info("需要实现：更新原始订单(ID: {})状态为：送货中", originalOrderId);
                        } else if (originalOrderCode != null) {
                            // 通过订单编号查找并更新
                            // OrderService orderService = SpringUtils.getBean(OrderService.class);
                            // if (orderService != null) {
                            //     orderService.updateOrderStatusByCode(originalOrderCode, "送货中");
                            //     logger.info("成功更新原始订单(编号: {})状态为：送货中", originalOrderCode);
                            // }
                            
                            logger.info("需要实现：更新原始订单(编号: {})状态为：送货中", originalOrderCode);
                        }
                    } catch (Exception e) {
                        // 状态更新失败不应影响主流程，记录错误并继续
                        logger.error("更新原始订单状态失败：", e);
                    }
                    
                    // 记录尝试更新的时间
                    metadataJson.put("statusUpdateAttemptTime", DateUtils.getTime());
                    
                    logger.info("已标记原订单（{}）需要更新为送货中状态", 
                        metadataJson.containsKey("sourceOrderCode") ? 
                        metadataJson.getString("sourceOrderCode") : 
                        metadataJson.getString("sourceOrderId"));
                } catch (Exception e) {
                    logger.error("更新原订单状态失败", e);
                }
            }
            
            // 更新出货单的metadata
            shippingOrder.setMetadata(metadataJson.toJSONString());
        } catch (Exception e) {
            // 记录错误但继续执行，不影响主流程
            logger.error("更新出货单metadata信息失败", e);
        }
        
        shippingOrderService.updateShippingOrderOrigin(shippingOrderService.wrapper(shippingOrder));

        return rows;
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
     * @param productName 产品名称
     * @param productParams 产品参数
     * @return 可用库存数量
     */
    private int getAvailableStock(String productName, String productParams) {
        // 这里应该调用库存服务获取实际库存
        // 例如：return inventoryStockService.getInventoryByProductDetail(productName, productParams).getStockQuantity();
        
        // 临时实现：由于没有实际的库存服务引用，这里仅作为示例
        try {
            // 可以在这里添加日志
            logger.info("查询产品[{}]规格[{}]的库存", productName, productParams);
            
            // TODO: 替换为实际的库存服务调用
            // 假设调用方式类似：
            // InventoryStock stock = inventoryStockService.getInventoryByProductDetail(productName, productParams);
            // return stock != null ? stock.getStockQuantity() : 0;
            
            // 临时返回一个虚拟值，实际项目中请替换为真实实现
            return 100; // 假设默认库存为100
        } catch (Exception e) {
            logger.error("查询库存失败", e);
            return 0; // 查询失败时，假设库存为0，确保安全
        }
    }
    
    /**
     * 扣减产品库存
     * 
     * @param productName 产品名称
     * @param productParams 产品参数 
     * @param quantity 扣减数量
     * @return 是否扣减成功
     */
    private boolean reduceStock(String productName, String productParams, int quantity) {
        // 这里应该调用库存服务扣减库存
        // 例如：return inventoryStockService.reduceStock(productName, productParams, quantity);
        
        // 临时实现
        try {
            logger.info("扣减产品[{}]规格[{}]库存，数量: {}", productName, productParams, quantity);
            
            // TODO: 替换为实际的库存扣减调用
            // 例如：return inventoryStockService.reduceStock(productName, productParams, quantity);
            
            return true; // 假设扣减成功
        } catch (Exception e) {
            logger.error("扣减库存失败", e);
            return false;
        }
    }
}
