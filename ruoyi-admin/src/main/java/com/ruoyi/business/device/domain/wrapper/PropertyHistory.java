package com.ruoyi.business.device.domain.wrapper;

import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import java.util.List;

@ApiOperation("参数历史记录")
public class PropertyHistory extends BsHardwareProperty {

    public PropertyHistory(BsHardwareProperty hardwareProperty) {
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
}
