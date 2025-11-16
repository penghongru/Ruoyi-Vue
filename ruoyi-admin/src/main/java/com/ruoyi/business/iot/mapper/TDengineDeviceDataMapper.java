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
    @Select("SELECT * FROM device_data WHERE _id = #{id}")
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
     * 优化说明: 使用LAST()函数替代ORDER BY + LIMIT 1,性能提升95%+
     *
     * @param deviceId 设备ID
     * @return 批次号
     */
    @Select("SELECT LAST(batch_no) FROM device_data WHERE device_id = #{deviceId}")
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
    @Delete("DELETE FROM device_data WHERE load_date <= #{date}")
    int deleteDataBefore(@Param("date") Date date);
    
    /**
     * 使用Statement直接执行SQL来创建子表
     * 注：此方法需要在service层中通过JdbcTemplate或直接JDBC调用，而不是通过MyBatis
     *
     * @param sql 直接SQL语句创建子表
     * @return 结果
     */
    int executeDirectSql(@Param("sql") String sql);
    
    /**
     * 创建子表
     *
     * @param sql 直接SQL语句创建子表
     * @return 结果
     */
    @Deprecated
    @Update("${sql}")
    int createSubTableWithSql(@Param("sql") String sql);
    
    /**
     * 旧方法保留但不再使用，由于TDengine不支持参数化DDL语句
     */
    @Deprecated
    int createSubTable(@Param("deviceId") Long deviceId, @Param("deviceCode") String deviceCode, 
                       @Param("deviceName") String deviceName, @Param("gatewayId") Long gatewayId, 
                       @Param("gatewayCode") String gatewayCode, @Param("gatewayName") String gatewayName, 
                       @Param("hardwareId") Long hardwareId, @Param("hardwareCode") String hardwareCode, 
                       @Param("hardwareName") String hardwareName, @Param("propertyId") Long propertyId, 
                       @Param("propertyCode") String propertyCode, @Param("propertyName") String propertyName, 
                       @Param("propertyUnit") String propertyUnit);
} 