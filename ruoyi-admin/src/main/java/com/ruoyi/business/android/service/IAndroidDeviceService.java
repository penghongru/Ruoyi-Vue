package com.ruoyi.business.android.service;

import com.ruoyi.business.android.domain.dto.*;

import java.util.List;

/**
 * Android设备Service接口
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
public interface IAndroidDeviceService
{
    /**
     * 设备签到
     * 
     * @param request 签到请求
     * @return 签到响应
     */
    AndroidResponse<DeviceSignResponse> deviceSign(DeviceSignRequest request);

    /**
     * 设备心跳
     * 
     * @param request 心跳请求
     * @return 心跳响应
     */
    AndroidResponse<DeviceSignResponse> deviceHeartBeat(DeviceSignRequest request);

    /**
     * 批量上传定位数据
     * 
     * @param locations 定位数据列表
     * @return 响应结果
     */
    AndroidResponse<Void> devicePostLocationJson(List<DeviceLocation> locations);

    /**
     * 上传错误日志
     * 
     * @param imei 设备IMEI
     * @param logContent 日志内容
     * @return 响应结果
     */
    AndroidResponse<Void> devicePostErr(String imei, String logContent);

    /**
     * 上传信息日志
     * 
     * @param imei 设备IMEI
     * @param logContent 日志内容
     * @return 响应结果
     */
    AndroidResponse<Void> devicePostInfo(String imei, String logContent);

    /**
     * 获取设备信息
     * 
     * @param deviceNo 设备编号(BT+IMEI)
     * @return 设备信息响应
     */
    AndroidResponse<GetDeviceResponse> getDevice(String deviceNo);

    /**
     * 上传设备数据
     *
     * @param deviceNo 设备编号(BT+IMEI)
     * @param hexDataList 十六进制数据列表
     * @return 响应结果
     */
    AndroidResponse<Void> postDeviceHexs(String deviceNo, List<PostDeviceHexsRequest> hexDataList);

    /**
     * 设备注册
     *
     * @param request 注册请求
     * @return 注册响应
     */
    AndroidResponse<DeviceRegResponse> deviceReg(DeviceRegRequest request);
}

