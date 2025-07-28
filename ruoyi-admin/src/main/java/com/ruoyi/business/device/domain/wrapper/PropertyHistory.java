package com.ruoyi.business.device.domain.wrapper;

import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import java.util.Date;
import java.util.List;

@ApiOperation("参数历史记录")
public class PropertyHistory extends BsHardwareProperty {

    @ApiModelProperty("产品参数配置")
    private BsProductProperty config;

    private Date loadDate;

    public PropertyHistory(BsHardwareProperty hardwareProperty) {
        if (hardwareProperty == null) {
            return;
        }
        BeanUtils.copyBeanProp(this, hardwareProperty);
    }

    @ApiModelProperty("历史数据")
    private List<BsDeviceData> history;

    public List<BsDeviceData> getHistory() {
        return history;
    }

    public void setHistory(List<BsDeviceData> history) {
        this.history = history;
    }

    public BsProductProperty getConfig() {
        return config;
    }

    public void setConfig(BsProductProperty config) {
        this.config = config;
    }

    public Date getLoadDate() {
        return loadDate;
    }

    public void setLoadDate(Date loadDate) {
        this.loadDate = loadDate;
    }
}
