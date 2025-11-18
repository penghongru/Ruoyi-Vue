package com.ruoyi.business.android.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * GetDevice接口响应
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
@ApiModel("GetDevice接口响应")
public class GetDeviceResponse
{
    /** 设备类型配置列表 */
    @ApiModelProperty(value = "设备类型配置列表(硬件配置)")
    private List<DeviceType> deviceTypes;

    /** 设备列表 */
    @ApiModelProperty(value = "设备列表")
    private List<DeviceItem> devices;

    public List<DeviceType> getDeviceTypes()
    {
        return deviceTypes;
    }

    public void setDeviceTypes(List<DeviceType> deviceTypes)
    {
        this.deviceTypes = deviceTypes;
    }

    public List<DeviceItem> getDevices()
    {
        return devices;
    }

    public void setDevices(List<DeviceItem> devices)
    {
        this.devices = devices;
    }

    /**
     * 设备类型配置(对应bs_hardware表)
     */
    @ApiModel("设备类型配置")
    public static class DeviceType
    {
        /** ID */
        @ApiModelProperty(value = "ID", required = true)
        private Long id;

        /** 产品ID */
        @ApiModelProperty(value = "产品ID", required = true)
        private Long productId;

        /** 产品名称 */
        @ApiModelProperty(value = "产品名称")
        private String productName;

        /** 设备类型编号 */
        @ApiModelProperty(value = "设备类型编号", required = true)
        private String deviceTypeNo;

        /** 设备类型名称 */
        @ApiModelProperty(value = "设备类型名称")
        private String deviceTypeName;

        /** 设备读取指令(十六进制) */
        @ApiModelProperty(value = "设备读取指令(十六进制)", required = true)
        private String deviceTypeHexRead;

        /** Modbus指令 */
        @ApiModelProperty(value = "Modbus指令")
        private String deviceTypeHexModbus;

        /** 字段配置列表 */
        @ApiModelProperty(value = "字段配置列表", required = true)
        private List<DeviceTypeField> detail_Fields;

        public Long getId()
        {
            return id;
        }

        public void setId(Long id)
        {
            this.id = id;
        }

        public Long getProductId()
        {
            return productId;
        }

        public void setProductId(Long productId)
        {
            this.productId = productId;
        }

        public String getProductName()
        {
            return productName;
        }

        public void setProductName(String productName)
        {
            this.productName = productName;
        }

        public String getDeviceTypeNo()
        {
            return deviceTypeNo;
        }

        public void setDeviceTypeNo(String deviceTypeNo)
        {
            this.deviceTypeNo = deviceTypeNo;
        }

        public String getDeviceTypeName()
        {
            return deviceTypeName;
        }

        public void setDeviceTypeName(String deviceTypeName)
        {
            this.deviceTypeName = deviceTypeName;
        }

        public String getDeviceTypeHexRead()
        {
            return deviceTypeHexRead;
        }

        public void setDeviceTypeHexRead(String deviceTypeHexRead)
        {
            this.deviceTypeHexRead = deviceTypeHexRead;
        }

        public String getDeviceTypeHexModbus()
        {
            return deviceTypeHexModbus;
        }

        public void setDeviceTypeHexModbus(String deviceTypeHexModbus)
        {
            this.deviceTypeHexModbus = deviceTypeHexModbus;
        }

        public List<DeviceTypeField> getDetail_Fields()
        {
            return detail_Fields;
        }

        public void setDetail_Fields(List<DeviceTypeField> detail_Fields)
        {
            this.detail_Fields = detail_Fields;
        }

        /**
         * 设置字段配置列表(别名方法，兼容驼峰命名)
         */
        public void setDetailFields(List<DeviceTypeField> detailFields)
        {
            this.detail_Fields = detailFields;
        }
    }

    /**
     * 设备项(对应bs_device表)
     */
    @ApiModel("设备项")
    public static class DeviceItem
    {
        /** 设备ID */
        @ApiModelProperty(value = "设备ID", required = true)
        private String deviceId;

        /** 设备编号 */
        @ApiModelProperty(value = "设备编号", required = true)
        private String deviceNo;

        /** 设备名称 */
        @ApiModelProperty(value = "设备名称", required = true)
        private String deviceName;

        /** 网关子编号 */
        @ApiModelProperty(value = "网关子编号", required = true)
        private String deviceGatwayNoSub;

        /** 485设备编号 */
        @ApiModelProperty(value = "485设备编号", required = true)
        private String deviceNo485;

        /** 设备类型编号 */
        @ApiModelProperty(value = "设备类型编号", required = true)
        private String deviceTypeNo;

        /** 设备类型名称 */
        @ApiModelProperty(value = "设备类型名称")
        private String deviceTypeName;

        public String getDeviceId()
        {
            return deviceId;
        }

        public void setDeviceId(String deviceId)
        {
            this.deviceId = deviceId;
        }

        public String getDeviceNo()
        {
            return deviceNo;
        }

        public void setDeviceNo(String deviceNo)
        {
            this.deviceNo = deviceNo;
        }

        public String getDeviceName()
        {
            return deviceName;
        }

        public void setDeviceName(String deviceName)
        {
            this.deviceName = deviceName;
        }

        public String getDeviceGatwayNoSub()
        {
            return deviceGatwayNoSub;
        }

        public void setDeviceGatwayNoSub(String deviceGatwayNoSub)
        {
            this.deviceGatwayNoSub = deviceGatwayNoSub;
        }

        public String getDeviceNo485()
        {
            return deviceNo485;
        }

        public void setDeviceNo485(String deviceNo485)
        {
            this.deviceNo485 = deviceNo485;
        }

        public String getDeviceTypeNo()
        {
            return deviceTypeNo;
        }

        public void setDeviceTypeNo(String deviceTypeNo)
        {
            this.deviceTypeNo = deviceTypeNo;
        }

        public String getDeviceTypeName()
        {
            return deviceTypeName;
        }

        public void setDeviceTypeName(String deviceTypeName)
        {
            this.deviceTypeName = deviceTypeName;
        }
    }
}

