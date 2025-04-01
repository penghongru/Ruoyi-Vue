package com.ruoyi.order.domain.dto;

import java.io.Serializable;

/**
 * 订单统计数据传输对象
 *
 * @author 
 */
public class OrderStatisticsDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 订单总数 */
    private Integer totalCount;

    /** 现货订单数量 */
    private Integer spotOrderCount;

    /** 待出货订单数量（制单中状态） */
    private Integer pendingCount;

    /** 本月订单数量 */
    private Integer monthlyCount;

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getSpotOrderCount() {
        return spotOrderCount;
    }

    public void setSpotOrderCount(Integer spotOrderCount) {
        this.spotOrderCount = spotOrderCount;
    }

    public Integer getPendingCount() {
        return pendingCount;
    }

    public void setPendingCount(Integer pendingCount) {
        this.pendingCount = pendingCount;
    }

    public Integer getMonthlyCount() {
        return monthlyCount;
    }

    public void setMonthlyCount(Integer monthlyCount) {
        this.monthlyCount = monthlyCount;
    }
} 