package com.ruoyi.shipping.domain.dto;

import java.io.Serializable;

/**
 * 出货单统计数据传输对象
 *
 * @author 
 */
public class ShippingOrderStatisticsDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 出货单总数 */
    private Integer totalCount;

    /** 待出货出货单数量 */
    private Integer pendingCount;

    /** 已出货出货单数量 */
    private Integer shippedCount;

    /** 本月出货单数量 */
    private Integer monthlyCount;

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getPendingCount() {
        return pendingCount;
    }

    public void setPendingCount(Integer pendingCount) {
        this.pendingCount = pendingCount;
    }

    public Integer getShippedCount() {
        return shippedCount;
    }

    public void setShippedCount(Integer shippedCount) {
        this.shippedCount = shippedCount;
    }

    public Integer getMonthlyCount() {
        return monthlyCount;
    }

    public void setMonthlyCount(Integer monthlyCount) {
        this.monthlyCount = monthlyCount;
    }
} 