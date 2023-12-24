package com.ruoyi.sell.service.impl;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.domain.ReceiveBill;
import com.ruoyi.finance.service.IReceiveBillService;
import com.ruoyi.sell.domain.SalesOrder;
import com.ruoyi.sell.domain.SalesOrderWrapper;
import com.ruoyi.sell.mapper.SalesOrderMapper;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.beans.Transient;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * 销售订单Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-22
 */
@Service
public class SalesOrderServiceImpl implements ISalesOrderService {
    @Resource
    private SalesOrderMapper salesOrderMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private IProductService productService;

    @Resource
    private IReceiveBillService receiveBillService;

    @Override
    public SalesOrderWrapper wrapper(SalesOrder salesOrder) {
        SalesOrderWrapper wrapper = new SalesOrderWrapper();
        wrapper.copySource(salesOrder);
        if (Objects.nonNull(wrapper.getCustomerId())) {
            wrapper.setCustomerInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getCustomerId())));
        }
        if (Objects.nonNull(wrapper.getProductId())) {
            wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        }
        if (Objects.nonNull(wrapper.getDeliveryPortId())) {
            wrapper.setDeliveryPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getDeliveryPortId())));
        }
        if (Objects.nonNull(wrapper.getPrincipal())) {
            wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        }
        return wrapper;
    }

    /**
     * 查询销售订单
     * 
     * @param id 销售订单主键
     * @return 销售订单
     */
    @Override
    public SalesOrder selectSalesOrderById(Long id) {
        return salesOrderMapper.selectSalesOrderById(id);
    }

    /**
     * 查询销售订单列表
     * 
     * @param salesOrder 销售订单
     * @return 销售订单
     */
    @Override
    public List<SalesOrder> selectSalesOrderList(SalesOrder salesOrder) {
        return salesOrderMapper.selectSalesOrderList(salesOrder);
    }


    /**
     * 查询销售订单列表
     *
     * @param  ids
     * @return 销售订单集合
     */
    @Override
    public List<SalesOrder> selectSalesOrderListByIds(Long[] ids){
        return salesOrderMapper.selectSalesOrderListByIds(ids);
    }

    /**
     * 新增销售订单
     * 
     * @param salesOrder 销售订单
     * @return 结果
     */
    @Transient
    @Override
    public SalesOrder insertSalesOrder(SalesOrder salesOrder) {
        salesOrder.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrder.setCreateTime(DateUtils.getNowDate());
        salesOrder.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrder.setUpdateTime(DateUtils.getNowDate());
        salesOrderMapper.insertSalesOrder(salesOrder);
        ReceiveBill receiveBill = new ReceiveBill();
        receiveBill.setSalesOrderId(salesOrder.getId());
        receiveBillService.insertReceiveBill(receiveBill);
        return salesOrder;
    }

    /**
     * 修改销售订单
     * 
     * @param salesOrder 销售订单
     * @return 结果
     */
    @Override
    public SalesOrder updateSalesOrder(SalesOrder salesOrder) {
        salesOrder.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrder.setUpdateTime(DateUtils.getNowDate());
        salesOrderMapper.updateSalesOrder(salesOrder);
        return salesOrder;
    }

    /**
     * 批量删除销售订单
     * 
     * @param ids 需要删除的销售订单主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderByIds(Long[] ids) {
        Long[] receiveBillIds = Stream.of(ids)
                .flatMap(id -> {
                    ReceiveBill receiveBillQuery = new ReceiveBill();
                    receiveBillQuery.setSalesOrderId(id);
                    return StreamUtil.listStream(receiveBillService.selectReceiveBillList(receiveBillQuery));
                })
                .map(ReceiveBill::getId)
                .toArray(Long[]::new);
        receiveBillService.deleteReceiveBillByIds(receiveBillIds);
        return salesOrderMapper.deleteSalesOrderByIds(ids);
    }

    /**
     * 删除销售订单信息
     * 
     * @param id 销售订单主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderById(Long id) {
        ReceiveBill receiveBillQuery = new ReceiveBill();
        receiveBillQuery.setSalesOrderId(id);
        Long[] receiveBillIds = StreamUtil.listStream(receiveBillService.selectReceiveBillList(receiveBillQuery))
                .map(ReceiveBill::getId)
                .toArray(Long[]::new);
        receiveBillService.deleteReceiveBillByIds(receiveBillIds);
        return salesOrderMapper.deleteSalesOrderById(id);
    }

    @Override
    public int countTotal(Date date) {
        return salesOrderMapper.countTotal(date);
    }

    @Override
    public Long selectSalesOrderListByOrderNum(String orderNum) {
        return salesOrderMapper.selectSalesOrderListByOrderNum(orderNum);
    }
}
