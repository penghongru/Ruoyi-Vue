package com.ruoyi.shipping.service.impl;

import com.ruoyi.common.core.service.BaseService;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderProduct;
import com.ruoyi.order.service.IOrderService;
import com.ruoyi.shipping.domain.ShippingOrder;
import com.ruoyi.shipping.domain.ShippingOrderItem;
import com.ruoyi.shipping.domain.dto.ShippingOrderStatisticsDTO;
import com.ruoyi.shipping.domain.wrapper.ShippingOrderWrapper;
import com.ruoyi.shipping.mapper.ShippingOrderMapper;
import com.ruoyi.shipping.service.IShippingOrderService;
import com.ruoyi.stock.domain.InventoryStock;
import com.ruoyi.stock.service.IInventoryStockService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.alibaba.fastjson2.JSONObject;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 出货单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ShippingOrderServiceImpl extends BaseService<ShippingOrderWrapper> implements IShippingOrderService {
    @Resource
    private ShippingOrderMapper shippingOrderMapper;

    @Resource
    private IOrderService orderService;

    @Resource
    private IInventoryStockService inventoryStockService;

    @Override
    public boolean checkCodeUnique(String code) {
        ShippingOrder query = new ShippingOrder();
        query.setCode(code);
        return Optional.of(query)
                .map(shippingOrderMapper::selectShippingOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ShippingOrderWrapper wrapper(ShippingOrder shippingOrder) {
        ShippingOrderWrapper wrapper = new ShippingOrderWrapper(shippingOrder);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ShippingOrderWrapper wrapper, ServiceFunction<ShippingOrderWrapper> function) {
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
     * 查询出货单
     *
     * @param id 出货单主键
     * @return 出货单
     */
    @Override
    public ShippingOrderWrapper selectShippingOrderById(Long id) {
        return this.wrapper(shippingOrderMapper.selectShippingOrderById(id));
    }

    /**
     * 查询出货单列表
     *
     * @param shippingOrder 出货单
     * @return 出货单
     */
    @Override
    public List<ShippingOrder> selectShippingOrderList(ShippingOrder shippingOrder) {
        return shippingOrderMapper.selectShippingOrderList(shippingOrder);
    }

    /**
     * 新增出货单
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertShippingOrder(ShippingOrderWrapper shippingOrder) {
        // 只有当code为空时才生成新的编码
        if (shippingOrder.getCode() == null) {
            shippingOrder.setCode(Seq.getId("SHO"));
        }
        // 确保delFlag字段被设置
        if (shippingOrder.getDelFlag() == null) {
            shippingOrder.setDelFlag("0");
        }
        return this.addRel(shippingOrder, wrapper -> {
            int rows = shippingOrderMapper.insertShippingOrder(shippingOrder);
            insertShippingOrderItem(shippingOrder);
            return rows;
        });
    }

    @Transactional
    @Override
    public int insertShippingOrderBatch(List<ShippingOrderWrapper> shippingOrderList) {
        // 确保每个对象都设置了必要的字段
        shippingOrderList.forEach(shippingOrder -> {
            if (shippingOrder.getCode() == null) {
                shippingOrder.setCode(Seq.getId("SHO"));
            }
            if (shippingOrder.getDelFlag() == null) {
                shippingOrder.setDelFlag("0");
            }
        });
        return StreamUtil.of(shippingOrderList)
                .mapToInt(this::insertShippingOrder)
                .sum();
    }

    /**
     * 修改出货单
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingOrder(ShippingOrderWrapper shippingOrder) {
        this.deleteRel(shippingOrder.getId());
        shippingOrderMapper.deleteShippingOrderItemByOrderId(shippingOrder.getId());
        insertShippingOrderItem(shippingOrder);
        shippingOrder.setVersion(shippingOrder.getVersion() + 1);
        return checkVersion(this.addRel(shippingOrder, shippingOrderMapper::updateShippingOrder));
    }

    /**
     * 修改出货单 不包含子表数据
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingOrderOrigin(ShippingOrderWrapper shippingOrder) {
        shippingOrder.setVersion(shippingOrder.getVersion() + 1);
        return checkVersion(shippingOrderMapper.updateShippingOrder(shippingOrder));
    }

    @Transactional
    @Override
    public int updateShippingOrderBatch(List<ShippingOrderWrapper> shippingOrderList) {
        return StreamUtil.of(shippingOrderList)
                .mapToInt(this::updateShippingOrder)
                .sum();
    }

    /**
     * 批量删除出货单 - (逻辑删除)
     *
     * @param ids 需要删除的出货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingOrderMapper.deleteShippingOrderByIds(ids);
    }

    /**
     * 批量删除出货单 - (物理删除)
     *
     * @param ids 需要删除的出货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderByIdsReal(Long[] ids) {
        shippingOrderMapper.deleteShippingOrderItemByOrderIds(ids);
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingOrderMapper.deleteShippingOrderByIdsReal(ids);
    }

    /**
     * 删除出货单信息 - (逻辑删除)
     *
     * @param id 出货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderById(Long id) {
        this.deleteRel(id);
        return shippingOrderMapper.deleteShippingOrderById(id);
    }

    /**
     * 删除出货单信息 - (物理删除)
     *
     * @param id 出货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderByIdReal(Long id) {
        shippingOrderMapper.deleteShippingOrderItemByOrderId(id);
        this.deleteRel(id);
        return shippingOrderMapper.deleteShippingOrderByIdReal(id);
    }

    /**
     * 新增出货单明细信息
     *
     * @param shippingOrder 出货单对象
     */
    public void insertShippingOrderItem(ShippingOrder shippingOrder) {
        List<ShippingOrderItem> shippingOrderItemList = shippingOrder.getShippingOrderItemList();
        Long id = shippingOrder.getId();
        if (StringUtils.isNotNull(shippingOrderItemList)) {
            List<ShippingOrderItem> list = new ArrayList<ShippingOrderItem>();
            for (ShippingOrderItem shippingOrderItem : shippingOrderItemList) {
                shippingOrderItem.setOrderId(id);
                shippingOrderItem.setCreateBy(shippingOrder.getCreateBy());
                shippingOrderItem.setCreateTime(shippingOrder.getCreateTime());
                shippingOrderItem.setUpdateBy(shippingOrder.getUpdateBy());
                shippingOrderItem.setUpdateTime(shippingOrder.getUpdateTime());
                shippingOrderItem.setDelFlag("0"); // 设置删除标志为"0"，表示未删除
                list.add(shippingOrderItem);
            }
            if (!list.isEmpty()) {
                shippingOrderMapper.batchShippingOrderItem(list);
            }
        }
    }

    /**
     * 检查订单对应的产品库存是否充足
     *
     * @param orderId 订单ID
     * @return 库存是否充足
     */
    @Override
    public boolean checkStockSufficient(Long orderId) {
        // 获取订单信息
        Order order = orderService.selectOrderById(orderId);
        if (order == null || !"现货订单".equals(order.getType())) {
            return false;
        }

        List<OrderProduct> orderProductList = order.getOrderProductList();
        if (orderProductList == null || orderProductList.isEmpty()) {
            return false;
        }

        // 检查每个产品的库存是否充足
        for (OrderProduct orderProduct : orderProductList) {
            // 查询库存
            InventoryStock inventoryStockQuery = new InventoryStock();
            inventoryStockQuery.setProductName(orderProduct.getProductName());
            inventoryStockQuery.setSpecName(orderProduct.getName());

            List<InventoryStock> stockList = inventoryStockService.selectInventoryStockList(inventoryStockQuery);

            // 如果没有找到匹配的库存记录，或者库存不足
            if (stockList.isEmpty()) {
                return false;
            }

            // 累计库存数量
            long totalStock = stockList.stream()
                    .mapToLong(InventoryStock::getStockQuantity)
                    .sum();

            // 判断库存是否充足
            if (totalStock < orderProduct.getCount().longValue()) {
                return false;
            }
        }

        return true;
    }

    /**
     * 从订单创建出货单
     *
     * @param orderId 订单ID
     * @return 出货单包装数据
     */
    @Override
    @Transactional
    public ShippingOrderWrapper createFromOrder(Long orderId) {
        // 获取订单信息
        Order order = orderService.selectOrderById(orderId);
        if (order == null || !"现货订单".equals(order.getType())) {
            throw new RuntimeException("订单不存在或不是现货订单");
        }

        List<OrderProduct> orderProductList = order.getOrderProductList();
        if (orderProductList == null || orderProductList.isEmpty()) {
            throw new RuntimeException("订单产品列表为空");
        }

        // 创建出货单
        ShippingOrderWrapper shippingOrder = new ShippingOrderWrapper();
        shippingOrder.setCode(Seq.getId("SHO")); // 生成出货单号
        shippingOrder.setContactPerson(SecurityUtils.getUsername());
        shippingOrder.setProductType("现货");
        shippingOrder.setOrderDate(DateUtils.getNowDate());
        shippingOrder.setOrderCreator(SecurityUtils.getUsername());
        shippingOrder.setStatus("待出货");
        shippingOrder.setRemark("由订单 " + order.getCode() + " 生成");
        shippingOrder.setDelFlag("0");
        
        // 将订单信息存入metadata字段
        JSONObject metadataJson = new JSONObject();
        metadataJson.put("orderId", orderId.toString());
        metadataJson.put("sourceOrderCode", order.getCode());
        shippingOrder.setMetadata(metadataJson.toString());

        // 创建出货单明细
        List<ShippingOrderItem> shippingOrderItemList = new ArrayList<>();
        for (OrderProduct orderProduct : orderProductList) {
            ShippingOrderItem item = new ShippingOrderItem();
            item.setProductName(orderProduct.getProductName());
            item.setProductParams(orderProduct.getSettle());
            item.setQuantity(orderProduct.getCount().longValue());
            item.setCompletedQuantity(0L); // 初始完成数量为0
            item.setWeight(new BigDecimal(0)); // 初始重量为0
            item.setResponsiblePerson(SecurityUtils.getUsername());
            item.setDelFlag("0"); // 设置删除标志为"0"，表示未删除

            shippingOrderItemList.add(item);

            // 更新库存
            updateInventoryStock(orderProduct);
        }

        shippingOrder.setShippingOrderItemList(shippingOrderItemList);

        // 保存出货单
        insertShippingOrder(shippingOrder);

        return shippingOrder;
    }

    /**
     * 更新库存数量
     *
     * @param orderProduct 订单产品
     */
    private void updateInventoryStock(OrderProduct orderProduct) {
        // 查询库存
        InventoryStock inventoryStockQuery = new InventoryStock();
        inventoryStockQuery.setProductName(orderProduct.getProductName());
        inventoryStockQuery.setSpecName(orderProduct.getName()); // 产品规格

        List<InventoryStock> stockList = inventoryStockService.selectInventoryStockList(inventoryStockQuery);

        if (stockList.isEmpty()) {
            throw new RuntimeException("未找到匹配的库存记录：" + orderProduct.getProductName() + " - " + orderProduct.getName());
        }

        // 计算需要扣减的数量
        long remainingQuantity = orderProduct.getCount().longValue();

        for (InventoryStock stock : stockList) {
            if (remainingQuantity <= 0) {
                break;
            }

            long stockQuantity = stock.getStockQuantity();
            long deductQuantity = Math.min(stockQuantity, remainingQuantity);

            // 更新库存
            stock.setStockQuantity(stockQuantity - deductQuantity);
            inventoryStockService.updateInventoryStockOrigin(inventoryStockService.wrapper(stock));

            // 减少剩余需要扣减的数量
            remainingQuantity -= deductQuantity;
        }

        if (remainingQuantity > 0) {
            throw new RuntimeException("库存不足：" + orderProduct.getProductName() + " - " + orderProduct.getName());
        }
    }

    /**
     * 获取出货单统计数据
     * 
     * @param shippingOrder 出货单查询条件
     * @return 统计数据
     */
    @Override
    public ShippingOrderStatisticsDTO selectShippingOrderStatistics(ShippingOrder shippingOrder) {
        return shippingOrderMapper.selectShippingOrderStatistics(shippingOrder);
    }
}
