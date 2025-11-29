package com.ruoyi.business.basic.domain;

import com.ruoyi.common.utils.IDataBelong;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * FQC不良原因预设项配置对象 bs_defect_reason_preset
 *
 * @author ruoyi
 * @date 2025-11-04
 */
@ApiModel(value = "FQC不良原因预设项配置")
public class BsDefectReasonPreset extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @ApiModelProperty(value = "主键ID")
    private Long id;

    /** 渠道伙伴ID */
    @ApiModelProperty(value = "渠道伙伴ID")
    private Long agentId;

    /** 终端用户ID */
    @ApiModelProperty(value = "终端用户ID")
    private Long customerId;

    /** 预设项内容(JSON数组格式) */
    @ApiModelProperty(value = "预设项内容(JSON数组格式,如:[\"原因1\",\"原因2\",\"原因3\"])")
    private String presetItems;

    /** 删除标志（0代表存在 2代表删除） */
    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public Long getAgentId() {
        return agentId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setPresetItems(String presetItems) {
        this.presetItems = presetItems;
    }

    public String getPresetItems() {
        return presetItems;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    // 实现IDataBelong接口方法
    @Override
    public void setCustomerName(String customerName) {
        // 预设项配置不需要客户名称，留空实现
    }

    @Override
    public String getCustomerName() {
        // 预设项配置不需要客户名称，返回null
        return null;
    }

    @Override
    public void setAgentName(String agentName) {
        // 预设项配置不需要代理商名称，留空实现
    }

    @Override
    public String getAgentName() {
        // 预设项配置不需要代理商名称，返回null
        return null;
    }

    /** 销售人员用户ID（查询参数，不持久化到数据库） */
    private Long salesUserId;

    @Override
    public void setSalesUserId(Long salesUserId) {
        this.salesUserId = salesUserId;
    }

    @Override
    public Long getSalesUserId() {
        return salesUserId;
    }

    @Override
    public String toString() {
        return "BsDefectReasonPreset{" +
                "id=" + id +
                ", agentId=" + agentId +
                ", customerId=" + customerId +
                ", presetItems='" + presetItems + '\'' +
                ", delFlag='" + delFlag + '\'' +
                '}';
    }
}

