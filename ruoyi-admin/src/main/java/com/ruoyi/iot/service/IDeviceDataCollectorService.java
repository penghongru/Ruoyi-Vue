package com.ruoyi.iot.service;

import com.ruoyi.business.iot.domain.BsDeviceData;

import java.util.List;

/**
 * 设备数据采集服务接口
 * 专用于数据采集组件，使用采集数据源
 *
 * @author ruoyi
 */
public interface IDeviceDataCollectorService {
    
    /**
     * 批量新增设备采集数据
     * 使用采集数据源进行存储
     *
     * @param bsDeviceDataList 设备数据集合
     * @return 成功插入的数量
     */
    int insertDeviceDataBatch(List<BsDeviceData> bsDeviceDataList);
    
    /**
     * 新增单条设备采集数据
     * 使用采集数据源进行存储
     *
     * @param bsDeviceData 设备数据
     * @return 是否成功
     */
    int insertDeviceData(BsDeviceData bsDeviceData);
} 