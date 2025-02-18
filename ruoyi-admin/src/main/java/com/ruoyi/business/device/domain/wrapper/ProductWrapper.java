package com.ruoyi.business.device.domain.wrapper;

import com.ruoyi.business.device.domain.*;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("产品包装类")
public class ProductWrapper extends BsProduct {
    @ApiModelProperty("产品参数")
    private List<BsProductProperty> properties;
    @ApiModelProperty("产品型号")
    private List<BsProductModel> models;
    @ApiModelProperty("产品配件")
    private List<BsProductFit> fits;
    @ApiModelProperty("产品报警")
    private List<BsProductAlarm> alarms;

    public ProductWrapper() {

    }

    public ProductWrapper(BsProduct product) {
        BeanUtils.copyBeanProp(this, product);
    }

    public List<BsProductProperty> getProperties() {
        return properties;
    }

    public void setProperties(List<BsProductProperty> properties) {
        this.properties = properties;
    }

    public List<BsProductModel> getModels() {
        return models;
    }

    public void setModels(List<BsProductModel> models) {
        this.models = models;
    }

    public List<BsProductFit> getFits() {
        return fits;
    }

    public void setFits(List<BsProductFit> fits) {
        this.fits = fits;
    }

    public List<BsProductAlarm> getAlarms() {
        return alarms;
    }

    public void setAlarms(List<BsProductAlarm> alarms) {
        this.alarms = alarms;
    }
}
