package com.ruoyi.transport.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 关系-陆路运输-集装箱对象 jiayuhua_rel_land_transport_package
 * 
 * @author hongru
 * @date 2023-12-14
 */
public class RelLandTransportPackage extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long shipPackageId;

    /** 陆路运输id */
    @Excel(name = "陆路运输id")
    private Long landTransportId;

    public void setShipPackageId(Long shipPackageId){
        this.shipPackageId = shipPackageId;
    }

    public Long getShipPackageId(){
        return shipPackageId;
    }
    public void setLandTransportId(Long landTransportId){
        this.landTransportId = landTransportId;
    }

    public Long getLandTransportId(){
        return landTransportId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("shipPackageId", getShipPackageId())
            .append("landTransportId", getLandTransportId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
