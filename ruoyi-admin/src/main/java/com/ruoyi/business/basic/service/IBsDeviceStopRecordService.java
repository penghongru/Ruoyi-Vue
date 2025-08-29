package com.ruoyi.business.basic.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.business.basic.domain.BsDeviceStopRecord;

/**
 * 设备停机记录Service接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface IBsDeviceStopRecordService {
    /**
     * 查询设备停机记录
     * 
     * @param id 设备停机记录主键
     * @return 设备停机记录
     */
    BsDeviceStopRecord selectBsDeviceStopRecordById(Long id);

    /**
     * 查询设备停机记录列表
     * 
     * @param bsDeviceStopRecord 设备停机记录
     * @return 设备停机记录集合
     */
    List<BsDeviceStopRecord> selectBsDeviceStopRecordList(BsDeviceStopRecord bsDeviceStopRecord);

    /**
     * 新增设备停机记录
     *
     * @param bsDeviceStopRecord 设备停机记录
     * @return 结果
     */
    int insertBsDeviceStopRecord(BsDeviceStopRecord bsDeviceStopRecord);

    /**
     * 批量新增设备停机记录
     *
     * @param bsDeviceStopRecordList 设备停机记录集合
     * @return 结果
     */
    int insertBsDeviceStopRecordBatch(List<BsDeviceStopRecord> bsDeviceStopRecordList);

    /**
     * 修改设备停机记录
     * 
     * @param bsDeviceStopRecord 设备停机记录
     * @return 结果
     */
    int updateBsDeviceStopRecord(BsDeviceStopRecord bsDeviceStopRecord);

    /**
     * 批量修改设备停机记录
     * 
     * @param bsDeviceStopRecordList 设备停机记录集合
     * @return 结果
     */
    int updateBsDeviceStopRecordBatch(List<BsDeviceStopRecord> bsDeviceStopRecordList);

    /**
     * 批量删除设备停机记录
     * 
     * @param ids 需要删除的设备停机记录主键集合
     * @return 结果
     */
    int deleteBsDeviceStopRecordByIds(Long[] ids);

    /**
     * 删除设备停机记录信息
     * 
     * @param id 设备停机记录主键
     * @return 结果
     */
    int deleteBsDeviceStopRecordById(Long id);

    Long getDeviceStopTime(List<Long> deviceIds, String timeStart, String timeEnd);

    List<Map<String, String>> selectBsDeviceStopRecordByTimeRange(List<Long> deviceIds, String timeStart, String timeEnd);

    List<BsDeviceStopRecord> selectBsDeviceStopRecordByRange(List<Long> deviceIds, String start, String end);
}
