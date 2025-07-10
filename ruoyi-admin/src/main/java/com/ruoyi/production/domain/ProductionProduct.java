package com.ruoyi.production.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 生产单产品对象 cy_production_product
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-11
 */
@ApiModel(value = "生产单产品")
public class ProductionProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @ApiModelProperty(value = "编号")
    private Long id;

    /** 主表ID */
    @Excel(name = "主表ID")
    @ApiModelProperty(value = "主表ID")
    private Long productionOrderId;

    /** 名称 */
    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String productName;

    /** 产品参数 */
    @Excel(name = "产品参数")
    @ApiModelProperty(value = "产品参数")
    private String productParams;

    /** 数量 */
    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private Long quantity;

    /** 成品数量 */
    @Excel(name = "成品数量")
    @ApiModelProperty(value = "成品数量")
    private Long completedQuantity;

    /** 下料数量 */
    @Excel(name = "下料数量")
    @ApiModelProperty(value = "下料数量")
    private Long materialQuantity;

    /** 出货方式 */
    @Excel(name = "出货方式")
    @ApiModelProperty(value = "出货方式")
    private String shippingMethod;

    /** 重量 */
    @Excel(name = "重量")
    @ApiModelProperty(value = "重量")
    private BigDecimal weight;

    /** 负责人 */
    @Excel(name = "负责人")
    @ApiModelProperty(value = "负责人")
    private String responsiblePerson;

    /**
     * 产品类型
     */
    @Excel(name = "产品类型")
    @ApiModelProperty(value = "产品类型")
    private String productType;

    /**
     * 规格配置
     */
    @Excel(name = "规格配置")
    @ApiModelProperty(value = "规格配置")
    private String specification;

    /**
     * 生产工序列表(JSON格式)
     */
    @Excel(name = "生产工序列表")
    @ApiModelProperty(value = "生产工序列表(JSON格式)")
    private String productionProcessList;

    /** 拓展元数据 */
    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    /** 租户id */
    @ApiModelProperty(value = "租户id")
    private String tenantId;

    /** 乐观锁版本号 */
    @ApiModelProperty(value = "乐观锁版本号")
    private Long version;

    /** 删除标记 */
    @ApiModelProperty(value = "删除标记")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setProductionOrderId(Long productionOrderId) {
        this.productionOrderId = productionOrderId;
    }

    public Long getProductionOrderId() {
        return productionOrderId;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }
    public void setProductParams(String productParams) {
        this.productParams = productParams;
    }

    public String getProductParams() {
        return productParams;
    }
    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public Long getQuantity() {
        return quantity;
    }
    public void setCompletedQuantity(Long completedQuantity) {
        this.completedQuantity = completedQuantity;
    }

    public Long getCompletedQuantity() {
        return completedQuantity;
    }
    public void setMaterialQuantity(Long materialQuantity) {
        this.materialQuantity = materialQuantity;
    }

    public Long getMaterialQuantity() {
        return materialQuantity;
    }
    public void setShippingMethod(String shippingMethod) {
        this.shippingMethod = shippingMethod;
    }

    public String getShippingMethod() {
        return shippingMethod;
    }
    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public BigDecimal getWeight() {
        return weight;
    }
    public void setResponsiblePerson(String responsiblePerson) {
        this.responsiblePerson = responsiblePerson;
    }

    public String getResponsiblePerson() {
        return responsiblePerson;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getProductType() {
        return productType;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public String getSpecification() {
        return specification;
    }

    public void setProductionProcessList(String productionProcessList) {
        this.productionProcessList = productionProcessList;
    }

    public String getProductionProcessList() {
        return productionProcessList;
    }
    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return metadata;
    }
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantId() {
        return tenantId;
    }
    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getVersion() {
        return version;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("productionOrderId", getProductionOrderId())
                .append("productName", getProductName())
                .append("productParams", getProductParams())
                .append("quantity", getQuantity())
                .append("completedQuantity", getCompletedQuantity())
                .append("materialQuantity", getMaterialQuantity())
                .append("remark", getRemark())
                .append("shippingMethod", getShippingMethod())
                .append("weight", getWeight())
                .append("responsiblePerson", getResponsiblePerson())
                .append("productType", getProductType())
                .append("specification", getSpecification())
                .append("productionProcessList", getProductionProcessList())
                .append("metadata", getMetadata())
                .append("tenantId", getTenantId())
                .append("version", getVersion())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
