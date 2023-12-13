package com.ruoyi.transport.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 关系-集装箱-港口过磅对象 jiayuhua_rel_package_port_pound
 * 
 * @author hongru
 * @date 2023-12-13
 */
public class RelPackagePortPound extends BaseEntity{
    private static final long serialVersionUID = 1L;



    public RelPackagePortPound() {
    }

    public RelPackagePortPound(Long packageId, Long portPoundId) {
        this.packageId = packageId;
        this.portPoundId = portPoundId;
    }

    /** 集装箱id */
    private Long packageId;

    /** 港磅id */
    private Long portPoundId;

    public void setPackageId(Long packageId){
        this.packageId = packageId;
    }

    public Long getPackageId(){
        return packageId;
    }
    public void setPortPoundId(Long portPoundId){
        this.portPoundId = portPoundId;
    }

    public Long getPortPoundId(){
        return portPoundId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("packageId", getPackageId())
            .append("portPoundId", getPortPoundId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
