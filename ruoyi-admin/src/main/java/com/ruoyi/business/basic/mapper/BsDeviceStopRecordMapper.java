package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsDeviceStopRecord;
import org.apache.ibatis.annotations.Param;

/**
 * 设备停机记录Mapper接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface BsDeviceStopRecordMapper {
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
     * 修改设备停机记录
     * 
     * @param bsDeviceStopRecord 设备停机记录
     * @return 结果
     */
    int updateBsDeviceStopRecord(BsDeviceStopRecord bsDeviceStopRecord);

    /**
     * 删除设备停机记录
     * 
     * @param id 设备停机记录主键
     * @return 结果
     */
    int deleteBsDeviceStopRecordById(Long id);

    /**
     * 批量删除设备停机记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsDeviceStopRecordByIds(Long[] ids);

    Long getDeviceStopTime(@Param("deviceIds") List<Long> deviceIds,@Param("timeStart") String timeStart,@Param("timeEnd") String timeEnd);

    List<BsDeviceStopRecord> selectBsDeviceStopRecordByTimeRange(@Param("agentId") Long agentId,@Param("customerId") Long customerId,@Param("timeStart") String timeStart,@Param("timeEnd") String timeEnd);
}
