package com.ruoyi.iot.service;

import java.util.Date;

/**
 * 数据清理服务接口
 * 负责清理业务数据源和采集数据源中的过期数据
 *
 * @author ruoyi
 */
public interface IDataCleanupService {
    
    /**
     * 清理指定日期之前的过期数据
     * 同时清理业务数据源和采集数据源
     *
     * @param date 截止日期，该日期之前的数据将被清理
     * @return 清理结果信息
     */
    String cleanExpireData(Date date);
    
    /**
     * 清理指定天数之前的过期数据
     *
     * @param dayOffset 天数偏移量，dayOffset天前的数据将被清理
     * @return 清理结果信息
     */
    String cleanExpireData(Integer dayOffset);
} 