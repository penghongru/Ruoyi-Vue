package com.ruoyi.business.iot.mapper;

import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.Date;
import java.util.List;

/**
 * TDengine设备上报数据Mapper接口
 *
 * @author ruoyi
 */
@DataSource(DataSourceType.TDENGINE)
public interface TDengineDeviceDataMapper {
    
    /**
     * 查询设备上报数据
     *
     * @param id 设备上报数据主键
     * @return 设备上报数据
     */
    @Select("SELECT * FROM device_data_stable WHERE _id = #{id}")
    BsDeviceData selectBsDeviceDataById(Long id);
    
    /**
     * 查询设备上报数据列表
     *
     * @param bsDeviceData 设备上报数据
     * @return 设备上报数据集合
     */
    List<BsDeviceData> selectBsDeviceDataList(BsDeviceData bsDeviceData);
    
    /**
     * 新增设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    int insertBsDeviceData(BsDeviceData bsDeviceData);
    
    /**
     * 修改设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    int updateBsDeviceData(BsDeviceData bsDeviceData);
    
    /**
     * 删除设备上报数据
     *
     * @param id 设备上报数据主键
     * @return 结果
     */
    @Delete("DROP TABLE IF EXISTS device_data_#{id}")
    int deleteBsDeviceDataById(Long id);
    
    /**
     * 批量删除设备上报数据
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsDeviceDataByIds(Long[] ids);
    
    /**
     * 获取设备最后一次上报的批次号
     *
     * @param deviceId 设备ID
     * @return 批次号
     */
    @Select("SELECT batch_no FROM device_data_stable WHERE device_id = #{deviceId} ORDER BY load_date DESC LIMIT 1")
    String getLastBatchNo(@Param("deviceId") Long deviceId);
    
    /**
     * 获取设备属性历史数据
     *
     * @param deviceId 设备ID
     * @param propertyId 属性ID
     * @return 设备属性历史数据
     */
    List<BsDeviceData> getPropertyHistory(@Param("deviceId") Long deviceId, @Param("propertyId") Long propertyId);
    
    /**
     * 删除指定日期之前的数据
     *
     * @param date 日期
     * @return 结果
     */
    @Delete("DELETE FROM device_data_stable WHERE load_date <= #{date}")
    int deleteDataBefore(@Param("date") Date date);
    
    /**
     * 创建子表
     *
     * @param deviceId 设备ID
     * @param deviceCode 设备编码
     * @param deviceName 设备名称
     * @param gatewayId 网关ID
     * @param gatewayCode 网关编码
     * @param gatewayName 网关名称
     * @param hardwareId 硬件ID
     * @param hardwareCode 硬件编码
     * @param hardwareName 硬件名称
     * @param propertyId 属性ID
     * @param propertyCode 属性编码
     * @param propertyName 属性名称
     * @param propertyUnit 属性单位
     * @param batchNo 批次号
     * @return 结果
     */
    @Update("CREATE TABLE IF NOT EXISTS device_data_#{deviceCode} USING device_data_stable TAGS (#{gatewayId}, #{gatewayCode}, #{gatewayName}, #{deviceId}, #{deviceCode}, #{deviceName}, #{hardwareId}, #{hardwareCode}, #{hardwareName}, #{propertyId}, #{propertyCode}, #{propertyName}, #{propertyUnit}, #{batchNo})")
    int createSubTable(@Param("deviceId") Long deviceId, @Param("deviceCode") String deviceCode, 
                       @Param("deviceName") String deviceName, @Param("gatewayId") Long gatewayId, 
                       @Param("gatewayCode") String gatewayCode, @Param("gatewayName") String gatewayName, 
                       @Param("hardwareId") Long hardwareId, @Param("hardwareCode") String hardwareCode, 
                       @Param("hardwareName") String hardwareName, @Param("propertyId") Long propertyId, 
                       @Param("propertyCode") String propertyCode, @Param("propertyName") String propertyName, 
                       @Param("propertyUnit") String propertyUnit, @Param("batchNo") String batchNo);
} 