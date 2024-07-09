package com.ruoyi.doc.domain;

import java.util.List;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 店铺对象 ym_store
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "店铺")
public class Store extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键id")
    private Long id;

    @Excel(name = "店名")
    @ApiModelProperty(value = "店名")
    private String name;

    @Excel(name = "地址")
    @ApiModelProperty(value = "地址")
    private String address;

    @Excel(name = "联系人")
    @ApiModelProperty(value = "联系人")
    private String contractPerson;

    @Excel(name = "联系人电话")
    @ApiModelProperty(value = "联系人电话")
    private String contractPhone;

    @Excel(name = "类型")
    @ApiModelProperty(value = "类型")
    private String type;

    @ApiModelProperty(value = "店铺商品")
    private List<StoreProduct> storeProductList;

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

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setContractPerson(String contractPerson) {
        this.contractPerson = contractPerson;
    }

    public String getContractPerson() {
        return contractPerson;
    }

    public void setContractPhone(String contractPhone) {
        this.contractPhone = contractPhone;
    }

    public String getContractPhone() {
        return contractPhone;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public List<StoreProduct> getStoreProductList() {
        return storeProductList;
    }

    public void setStoreProductList(List<StoreProduct> storeProductList) {
        this.storeProductList = storeProductList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("name", getName())
                .append("address", getAddress())
                .append("contractPerson", getContractPerson())
                .append("contractPhone", getContractPhone())
                .append("type", getType())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("storeProductList", getStoreProductList())
                .toString();
    }
}
