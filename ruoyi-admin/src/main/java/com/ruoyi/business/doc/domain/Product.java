package com.ruoyi.business.doc.domain;

import java.util.List;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 产品对象 cy_product
 *
 * @author hongru
 * @date 2024-09-06
 */
@ApiModel(value = "产品")
public class Product extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String name;

    @Excel(name = "规格模版")
    @ApiModelProperty(value = "规格模版")
    private String specModal;

    @Excel(name = "运算公式")
    @ApiModelProperty(value = "运算公式")
    private String operationFormula;

    @ApiModelProperty(value = "产品规格")
    private List<ProductSpec> productSpecList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSpecModal(String specModal) {
        this.specModal = specModal;
    }

    public String getSpecModal() {
        return specModal;
    }

    public void setOperationFormula(String operationFormula) {
        this.operationFormula = operationFormula;
    }

    public String getOperationFormula() {
        return operationFormula;
    }

    public List<ProductSpec> getProductSpecList() {
        return productSpecList;
    }

    public void setProductSpecList(List<ProductSpec> productSpecList) {
        this.productSpecList = productSpecList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("name", getName())
                .append("specModal", getSpecModal())
                .append("operationFormula", getOperationFormula())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .append("productSpecList", getProductSpecList())
                .toString();
    }
}
