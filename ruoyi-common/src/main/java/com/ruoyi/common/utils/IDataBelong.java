package com.ruoyi.common.utils;

public interface IDataBelong {
    void setCustomerId(Long customerId);

    Long getCustomerId();

    void setCustomerName(String customerName);

    String getCustomerName();

    void setAgentId(Long agentId);

    Long getAgentId();

    void setAgentName(String agentName);

    String getAgentName();

    /**
     * 设置销售人员用户ID（用于数据权限过滤）
     */
    void setSalesUserId(Long salesUserId);

    /**
     * 获取销售人员用户ID（用于数据权限过滤）
     */
    Long getSalesUserId();
}
