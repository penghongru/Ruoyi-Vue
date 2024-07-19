package com.ruoyi.storage.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 仓库对象 ym_storehouse
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "仓库")
public class Storehouse extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键id")
    private Long id;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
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

    @ApiModelProperty(value = "库存")
    private List<StorehouseStock> storehouseStockList;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContractPerson() {
        return contractPerson;
    }

    public void setContractPerson(String contractPerson) {
        this.contractPerson = contractPerson;
    }

    public String getContractPhone() {
        return contractPhone;
    }

    public void setContractPhone(String contractPhone) {
        this.contractPhone = contractPhone;
    }

    public List<StorehouseStock> getStorehouseStockList() {
        return storehouseStockList;
    }

    public void setStorehouseStockList(List<StorehouseStock> storehouseStockList) {
        this.storehouseStockList = storehouseStockList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("name", getName())
                .append("address", getAddress())
                .append("contractPerson", getContractPerson())
                .append("contractPhone", getContractPhone())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("storehouseStockList", getStorehouseStockList())
                .toString();
    }
}
