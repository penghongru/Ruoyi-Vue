package com.ruoyi.shipping.domain.dto;

import java.io.Serializable;

/**
 * 送货单统计数据传输对象
 *
 * @author 
 */
public class DeliveryOrderStatisticsDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 送货单总数 */
    private Integer totalCount;

    /** 待送货送货单数量 */
    private Integer pendingCount;

    /** 已送达送货单数量 */
    private Integer completedCount;

    /** 本月送货单数量 */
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

    public Integer getCompletedCount() {
        return completedCount;
    }

    public void setCompletedCount(Integer completedCount) {
        this.completedCount = completedCount;
    }

    public Integer getMonthlyCount() {
        return monthlyCount;
    }

    public void setMonthlyCount(Integer monthlyCount) {
        this.monthlyCount = monthlyCount;
    }
} 