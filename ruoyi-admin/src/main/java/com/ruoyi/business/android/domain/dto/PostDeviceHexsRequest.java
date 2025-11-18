package com.ruoyi.business.android.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * PostDeviceHexs请求参数
 *
 * @author ruoyi
 * @date 2025-01-07
 */
@ApiModel("PostDeviceHexs请求参数")
public class PostDeviceHexsRequest
{
    /** 设备编号 */
    @ApiModelProperty(value = "设备编号", required = true, example = "D001")
    @JsonProperty("DeviceNo")  // ✅ 明确指定JSON字段名为大写开头
    private String DeviceNo;

    /** 设备自定义编号 */
    @ApiModelProperty(value = "设备自定义编号", required = true, example = "CustomD001")
    @JsonProperty("DeviceNoCustom")  // ✅ 明确指定JSON字段名为大写开头
    private String DeviceNoCustom;

    /** 设备发送的十六进制数据(逗号分隔) */
    @ApiModelProperty(value = "设备发送的十六进制数据", required = true, example = "01,03,00,00,00,02")
    @JsonProperty("DeviceHex")  // ✅ 明确指定JSON字段名为大写开头
    private String DeviceHex;

    /** 设备接收的十六进制数据(逗号分隔) */
    @ApiModelProperty(value = "设备接收的十六进制数据", required = true, example = "01,03,04,00,64,00,C8")
    @JsonProperty("DeviceHexRx")  // ✅ 明确指定JSON字段名为大写开头
    private String DeviceHexRx;

    public String getDeviceNo()
    {
        return DeviceNo;
    }

    public void setDeviceNo(String deviceNo)
    {
        DeviceNo = deviceNo;
    }

    public String getDeviceNoCustom()
    {
        return DeviceNoCustom;
    }

    public void setDeviceNoCustom(String deviceNoCustom)
    {
        DeviceNoCustom = deviceNoCustom;
    }

    public String getDeviceHex()
    {
        return DeviceHex;
    }

    public void setDeviceHex(String deviceHex)
    {
        DeviceHex = deviceHex;
    }

    public String getDeviceHexRx()
    {
        return DeviceHexRx;
    }

    public void setDeviceHexRx(String deviceHexRx)
    {
        DeviceHexRx = deviceHexRx;
    }

    @Override
    public String toString()
    {
        return "PostDeviceHexsRequest{" +
                "DeviceNo='" + DeviceNo + '\'' +
                ", DeviceNoCustom='" + DeviceNoCustom + '\'' +
                ", DeviceHex='" + DeviceHex + '\'' +
                ", DeviceHexRx='" + DeviceHexRx + '\'' +
                '}';
    }
}

