package com.ruoyi.statistic.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * 数据分析请求对象
 *
 * @author system
 * @date 2025-01-20
 */
public class DataAnalysisRequest {
    
    /**
     * 开始时间
     */
    @NotNull(message = "开始时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;
    
    /**
     * 结束时间
     */
    @NotNull(message = "结束时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;
    
    /**
     * 时间分组选项：hour、day、month
     */
    @NotBlank(message = "时间分组选项不能为空")
    private String groupOption;
    
    /**
     * 数据标识集合
     */
    @NotNull(message = "数据标识不能为空")
    private Set<String> dataFlags;
    
    /**
     * 部门ID
     */
    private Long deptId;
    
    /**
     * 设备ID列表
     */
    private List<Long> deviceIds;
    
    /**
     * 客户ID
     */
    private Long customerId;
    
    /**
     * 代理商ID
     */
    private Long agentId;
    
    /**
     * 请求唯一标识（用于缓存）
     */
    private String requestId;
    
    /**
     * 是否强制刷新缓存
     */
    private boolean forceRefresh = false;

    // Getter and Setter methods
    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getGroupOption() {
        return groupOption;
    }

    public void setGroupOption(String groupOption) {
        this.groupOption = groupOption;
    }

    public Set<String> getDataFlags() {
        return dataFlags;
    }

    public void setDataFlags(Set<String> dataFlags) {
        this.dataFlags = dataFlags;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public List<Long> getDeviceIds() {
        return deviceIds;
    }

    public void setDeviceIds(List<Long> deviceIds) {
        this.deviceIds = deviceIds;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getAgentId() {
        return agentId;
    }

    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public boolean isForceRefresh() {
        return forceRefresh;
    }

    public void setForceRefresh(boolean forceRefresh) {
        this.forceRefresh = forceRefresh;
    }
}
