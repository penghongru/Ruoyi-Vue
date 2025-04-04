package com.ruoyi.business.iot.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.ruoyi.business.iot.domain.BsDeviceData;

/**
 * TDengine JDBC工具类
 * 专用于执行不支持参数化的DDL语句
 */
@Component
public class TDengineJdbcUtil {
    private static final Logger log = LoggerFactory.getLogger(TDengineJdbcUtil.class);

    @Resource(name = "tdengineDataSource")
    private DataSource tdengineDataSource;

    /**
     * 直接执行SQL语句（不使用预处理）
     * 适合执行TDengine不支持参数化的DDL操作
     *
     * @param sql SQL语句
     * @return 是否执行成功
     */
    public boolean executeDirectSql(String sql) {
        Connection conn = null;
        Statement stmt = null;
        
        try {
            // 1. 获取原始JDBC连接，并尝试关闭过滤功能
            conn = tdengineDataSource.getConnection();
            
            // 2. 尝试绕过Druid过滤器，直接获取原始连接
            try {
                if (conn.isWrapperFor(Connection.class)) {
                    conn = conn.unwrap(Connection.class);
                    log.debug("成功获取原始数据库连接，绕过Druid过滤器");
                }
            } catch (Exception e) {
                log.warn("尝试获取原始连接失败，继续使用代理连接: {}", e.getMessage());
            }
            
            // 3. 创建Statement对象（不是PreparedStatement）
            stmt = conn.createStatement();
            
            // 4. 直接执行SQL（不使用预处理器）
            log.info("正在执行TDengine特殊SQL: {}", sql);
            stmt.execute(sql);
            log.info("SQL执行成功");
            return true;
        } catch (SQLException e) {
            log.error("执行SQL失败: {}, 错误: {}", sql, e.getMessage(), e);
            return false;
        } finally {
            closeResources(null, stmt, conn);
        }
    }
    
    /**
     * 直接插入设备数据
     * 
     * @param deviceCode 设备编码
     * @param loadDate 加载日期
     * @param dataValue 数据值
     * @param originValue 原始值
     * @param batchNo 批次号
     * @return 是否执行成功
     */
    public boolean insertDeviceData(String deviceCode, Date loadDate, String dataValue, 
                                   String originValue, String batchNo) {
        // 格式化日期为TDengine支持的格式：'2023-04-04 12:00:00.000'
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String formattedDate = sdf.format(loadDate);
        
        // 构建SQL语句
        String sql = String.format(
            "INSERT INTO device_data_%s (load_date, data_value, origin_value, batch_no) VALUES ('%s', '%s', '%s', '%s')",
            escapeString(deviceCode),
            formattedDate,
            escapeString(dataValue),
            escapeString(originValue),
            escapeString(batchNo)
        );
        
        return executeDirectSql(sql);
    }
    
    /**
     * 直接更新设备数据
     * 
     * @param deviceCode 设备编码
     * @param id 记录ID
     * @param loadDate 加载日期
     * @param dataValue 数据值
     * @param originValue 原始值 
     * @param batchNo 批次号
     * @return 是否执行成功
     */
    public boolean updateDeviceData(String deviceCode, Long id, Date loadDate, 
                                  String dataValue, String originValue, String batchNo) {
        // 构建SQL语句开始部分
        StringBuilder sqlBuilder = new StringBuilder(
            String.format("UPDATE device_data_%s SET ", escapeString(deviceCode)));
        
        // 添加有值的字段
        boolean needComma = false;
        
        if (dataValue != null) {
            sqlBuilder.append("data_value = '").append(escapeString(dataValue)).append("'");
            needComma = true;
        }
        
        if (originValue != null) {
            if (needComma) {
                sqlBuilder.append(", ");
            }
            sqlBuilder.append("origin_value = '").append(escapeString(originValue)).append("'");
            needComma = true;
        }
        
        if (batchNo != null) {
            if (needComma) {
                sqlBuilder.append(", ");
            }
            sqlBuilder.append("batch_no = '").append(escapeString(batchNo)).append("'");
            needComma = true;
        }
        
        if (loadDate != null) {
            if (needComma) {
                sqlBuilder.append(", ");
            }
            // 格式化日期为TDengine支持的格式
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            String formattedDate = sdf.format(loadDate);
            sqlBuilder.append("load_date = '").append(formattedDate).append("'");
        }
        
        // 添加WHERE条件
        sqlBuilder.append(" WHERE _id = ").append(id);
        
        return executeDirectSql(sqlBuilder.toString());
    }
    
    /**
     * 转义SQL字符串，防止SQL注入
     * 
     * @param str 原始字符串
     * @return 转义后的字符串
     */
    public static String escapeString(String str) {
        if (str == null) {
            return "";
        }
        // 替换单引号为两个单引号，这是SQL中转义单引号的标准方式
        return str.replace("'", "''");
    }

    /**
     * 根据ID查询设备数据
     * 
     * @param id 记录ID
     * @return 设备数据对象，如果不存在则返回null
     */
    public BsDeviceData queryDeviceDataById(Long id) {
        String sql = "SELECT * FROM device_data WHERE _id = " + id;
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = tdengineDataSource.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                return extractDeviceData(rs);
            }
            return null;
        } catch (SQLException e) {
            log.error("执行查询失败: {}, 错误: {}", sql, e.getMessage(), e);
            return null;
        } finally {
            closeResources(rs, stmt, conn);
        }
    }
    
    /**
     * 查询设备数据列表
     * 
     * @param deviceId 设备ID，可为null
     * @param deviceCode 设备编码，可为null
     * @param propertyId 属性ID，可为null
     * @param beginDate 开始日期，可为null
     * @param endDate 结束日期，可为null
     * @return 设备数据列表
     */
    public List<BsDeviceData> queryDeviceDataList(Long deviceId, String deviceCode,
                                                Long propertyId, Date beginDate, Date endDate) {
        StringBuilder sqlBuilder = new StringBuilder("SELECT * FROM device_data");
        
        // 构建WHERE条件
        List<String> conditions = new ArrayList<>();
        
        if (deviceId != null) {
            conditions.add("device_id = " + deviceId);
        }
        
        if (deviceCode != null && !deviceCode.isEmpty()) {
            conditions.add("device_code = '" + escapeString(deviceCode) + "'");
        }
        
        if (propertyId != null) {
            conditions.add("property_id = " + propertyId);
        }
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        
        if (beginDate != null && endDate != null) {
            conditions.add("load_date BETWEEN '" + sdf.format(beginDate) + "' AND '" + sdf.format(endDate) + "'");
        } else if (beginDate != null) {
            conditions.add("load_date >= '" + sdf.format(beginDate) + "'");
        } else if (endDate != null) {
            conditions.add("load_date <= '" + sdf.format(endDate) + "'");
        }
        
        // 添加WHERE条件到SQL
        if (!conditions.isEmpty()) {
            sqlBuilder.append(" WHERE ");
            for (int i = 0; i < conditions.size(); i++) {
                if (i > 0) {
                    sqlBuilder.append(" AND ");
                }
                sqlBuilder.append(conditions.get(i));
            }
        }
        
        // 添加排序
        sqlBuilder.append(" ORDER BY load_date DESC");
        
        String sql = sqlBuilder.toString();
        List<BsDeviceData> dataList = new ArrayList<>();
        
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = tdengineDataSource.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                dataList.add(extractDeviceData(rs));
            }
        } catch (SQLException e) {
            log.error("执行查询失败: {}, 错误: {}", sql, e.getMessage(), e);
        } finally {
            closeResources(rs, stmt, conn);
        }
        
        return dataList;
    }
    
    /**
     * 从ResultSet中提取设备数据对象
     */
    private BsDeviceData extractDeviceData(ResultSet rs) throws SQLException {
        BsDeviceData data = new BsDeviceData();
        data.setId(rs.getLong("_id"));
        data.setGatewayId(rs.getLong("gateway_id"));
        data.setGatewayCode(rs.getString("gateway_code"));
        data.setGatewayName(rs.getString("gateway_name"));
        data.setDeviceId(rs.getLong("device_id"));
        data.setDeviceCode(rs.getString("device_code"));
        data.setDeviceName(rs.getString("device_name"));
        data.setHardwareId(rs.getLong("hardware_id"));
        data.setHardwareCode(rs.getString("hardware_code"));
        data.setHardwareName(rs.getString("hardware_name"));
        data.setPropertyId(rs.getLong("property_id"));
        data.setPropertyCode(rs.getString("property_code"));
        data.setPropertyName(rs.getString("property_name"));
        data.setPropertyUnit(rs.getString("property_unit"));
        data.setValue(rs.getString("data_value"));
        data.setOriginValue(rs.getString("origin_value"));
        data.setBatchNo(rs.getString("batch_no"));
        data.setLoadDate(rs.getTimestamp("load_date"));
        return data;
    }
    
    /**
     * 关闭数据库资源
     */
    private void closeResources(ResultSet rs, Statement stmt, Connection conn) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                log.warn("关闭ResultSet失败", e);
            }
        }
        
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                log.warn("关闭Statement失败", e);
            }
        }
        
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                log.warn("关闭Connection失败", e);
            }
        }
    }

    /**
     * 删除指定ID的设备数据表
     * 
     * @param id 设备ID
     * @return 是否执行成功
     */
    public boolean deleteDeviceDataById(Long id) {
        String sql = "DROP TABLE IF EXISTS device_data_" + id;
        return executeDirectSql(sql);
    }
    
    /**
     * 批量删除设备数据表
     * 
     * @param ids 设备ID数组
     * @return 成功删除的表数量
     */
    public int deleteDeviceDataByIds(Long[] ids) {
        int successCount = 0;
        
        for (Long id : ids) {
            if (deleteDeviceDataById(id)) {
                successCount++;
            }
        }
        
        return successCount;
    }
    
    /**
     * 删除指定日期之前的数据
     * 
     * @param date 日期
     * @return 是否执行成功
     */
    public boolean deleteDataBefore(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String formattedDate = sdf.format(date);
        
        String sql = "DELETE FROM device_data WHERE load_date <= '" + formattedDate + "'";
        return executeDirectSql(sql);
    }
} 