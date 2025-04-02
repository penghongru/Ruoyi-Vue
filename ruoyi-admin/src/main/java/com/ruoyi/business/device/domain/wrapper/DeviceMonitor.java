package com.ruoyi.business.device.domain.wrapper;

import com.ruoyi.business.device.domain.BsDevice;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("设备监控列表条目")
public class DeviceMonitor extends BsDevice {

    @ApiModelProperty("设备状态")
    private String status;
    @ApiModelProperty("设备标识")
    private String flag;


    @Override
    public String getStatus() {
        return status;
    }

    @Override
    public void setStatus(String status) {
        this.status = status;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }
}
