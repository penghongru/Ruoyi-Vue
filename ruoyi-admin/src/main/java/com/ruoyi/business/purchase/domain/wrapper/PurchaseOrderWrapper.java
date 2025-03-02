package com.ruoyi.business.purchase.domain.wrapper;

import com.ruoyi.business.purchase.domain.PurchaseOrder;
import com.ruoyi.business.purchase.domain.PurchaseOrderContainer;
import com.ruoyi.business.purchase.domain.PurchaseOrderFinanceContract;
import com.ruoyi.business.purchase.domain.PurchaseOrderPayment;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("采购订单包装类")
public class PurchaseOrderWrapper extends PurchaseOrder {
    @ApiModelProperty("集装箱")
    private List<PurchaseOrderContainer> containers;
    @ApiModelProperty("融资协议")
    private List<PurchaseOrderFinanceContract> financeContracts;
    @ApiModelProperty("付款记录")
    private List<PurchaseOrderPayment> payments;

    public PurchaseOrderWrapper(PurchaseOrder purchaseOrder) {
        super();
        if (purchaseOrder == null) {
            return;
        }
        BeanUtils.copyBeanProp(this, purchaseOrder);
    }

    public List<PurchaseOrderContainer> getContainers() {
        return containers;
    }

    public void setContainers(List<PurchaseOrderContainer> containers) {
        this.containers = containers;
    }

    public List<PurchaseOrderFinanceContract> getFinanceContracts() {
        return financeContracts;
    }

    public void setFinanceContracts(List<PurchaseOrderFinanceContract> financeContracts) {
        this.financeContracts = financeContracts;
    }

    public List<PurchaseOrderPayment> getPayments() {
        return payments;
    }

    public void setPayments(List<PurchaseOrderPayment> payments) {
        this.payments = payments;
    }
}
