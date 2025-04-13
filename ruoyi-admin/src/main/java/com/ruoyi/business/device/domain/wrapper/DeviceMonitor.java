package com.ruoyi.business.device.domain.wrapper;

import com.ruoyi.business.device.domain.BsDevice;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("设备监控列表条目")
public class DeviceMonitor extends BsDevice {


    @ApiModelProperty(value = "名称, 可同时模糊搜索'设备名称','客户名称','设备编号'")
    private String name;
    @ApiModelProperty("设备状态; 示例: 正常/离线/空闲/故障")
    private String gatewayStatus;
    @ApiModelProperty("设备标识; 示例: 空压机/干燥机/传感器")
    private String flag;
    @ApiModelProperty("产品id集合,逗号分隔, 通过'查询设备产品列表'接口获取到对应的产品列表,选择对应的产品id")
    private String productIds;
    @ApiModelProperty("产品图片路径")
    private String img;
    @ApiModelProperty("设备类型")
    private String modelType;

    private List<String> statusList;
    private List<Long> productIdList;



    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getModelType() {
        return modelType;
    }

    public void setModelType(String modelType) {
        this.modelType = modelType;
    }

    public String getGatewayStatus() {
        return gatewayStatus;
    }

    public void setGatewayStatus(String gatewayStatus) {
        this.gatewayStatus = gatewayStatus;
    }

    public List<String> getStatusList() {
        return statusList;
    }

    public void setStatusList(List<String> statusList) {
        this.statusList = statusList;
    }

    public String getProductIds() {
        return productIds;
    }

    public void setProductIds(String productIds) {
        this.productIds = productIds;
    }

    public List<Long> getProductIdList() {
        return productIdList;
    }

    public void setProductIdList(List<Long> productIdList) {
        this.productIdList = productIdList;
    }
}
