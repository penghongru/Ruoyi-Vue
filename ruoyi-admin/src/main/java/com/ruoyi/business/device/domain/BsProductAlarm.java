package com.ruoyi.business.device.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 产品报警对象 bs_product_alarm
 * 
 * @author hongru
 * @date 2025-02-18
 */
@ApiModel(value = "产品报警")
public class BsProductAlarm extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "报警编号")
    @ApiModelProperty(value = "报警编号")
    private String code;

    @Excel(name = "报警名称")
    @ApiModelProperty(value = "报警名称")
    private String name;

    @Excel(name = "1级报警值")
    @ApiModelProperty(value = "1级报警值")
    private String alarm1;

    @Excel(name = "2级报警值")
    @ApiModelProperty(value = "2级报警值")
    private String alarm2;

    @Excel(name = "3级报警值")
    @ApiModelProperty(value = "3级报警值")
    private String alarm3;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setAlarm1(String alarm1) {
        this.alarm1 = alarm1;
    }

    public String getAlarm1() {
        return alarm1;
    }
    public void setAlarm2(String alarm2) {
        this.alarm2 = alarm2;
    }

    public String getAlarm2() {
        return alarm2;
    }
    public void setAlarm3(String alarm3) {
        this.alarm3 = alarm3;
    }

    public String getAlarm3() {
        return alarm3;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productId", getProductId())
            .append("code", getCode())
            .append("name", getName())
            .append("alarm1", getAlarm1())
            .append("alarm2", getAlarm2())
            .append("alarm3", getAlarm3())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
