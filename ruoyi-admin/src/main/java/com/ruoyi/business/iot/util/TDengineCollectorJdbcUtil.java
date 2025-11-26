package com.ruoyi.business.iot.util;

import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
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
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.ruoyi.iot.cache.SubTableCacheManager;

/**
 * TDengine采集数据源JDBC工具类
 * 专用于数据采集组件，使用采集数据源
 */
@Component
public class TDengineCollectorJdbcUtil {
    private static final Logger log = LoggerFactory.getLogger("iot-collector");

    /**
     * UTC时区的日期格式化器
     * 重要：TDengine REST API (TAOS-RS) 将时间字符串解释为UTC时间，
     * 因此必须使用UTC时区格式化时间，否则会出现时区偏移问题。
     * 与 ResponseParser 中的格式化器保持一致。
     */
    private static final DateTimeFormatter UTC_DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS").withZone(ZoneOffset.UTC);

    @Resource(name = "tdengineCollectorDataSource")
    private DataSource tdengineDataSource;

    @Resource
    private SubTableCacheManager subTableCacheManager;

    // 统计信息
    private static volatile long totalSqlExecutions = 0;

    /**
     * 直接执行SQL语句（不使用预处理）
     * 适合执行TDengine不支持参数化的DDL操作
     *
     * @param sql SQL语句
     * @return 是否执行成功
     */
    public boolean executeDirectSql(String sql) {
        return executeDirectSql(sql, false);
    }

    /**
     * 直接执行SQL语句（不使用预处理）
     *
     * @param sql SQL语句
     * @param isSubTableCreation 是否为子表创建操作
     * @return 是否执行成功
     */
    /**
     * 最大重试次数
     */
    private static final int MAX_RETRY_COUNT = 2;

    public boolean executeDirectSql(String sql, boolean isSubTableCreation) {
        return executeDirectSqlWithRetry(sql, isSubTableCreation, 0);
    }

    /**
     * 带重试机制的SQL执行
     */
    private boolean executeDirectSqlWithRetry(String sql, boolean isSubTableCreation, int retryCount) {
        Connection conn = null;
        Statement stmt = null;
        Connection originConn = null;

        try {
            totalSqlExecutions++;

            // 1. 获取原始JDBC连接
            log.debug("使用采集数据源连接TDengine");
            conn = tdengineDataSource.getConnection();

            // 2. 检查连接有效性
            if (conn == null || conn.isClosed()) {
                log.warn("获取到的连接已关闭，尝试重新获取");
                if (retryCount < MAX_RETRY_COUNT) {
                    return executeDirectSqlWithRetry(sql, isSubTableCreation, retryCount + 1);
                }
                log.error("多次重试后仍无法获取有效连接");
                return false;
            }

            // 3. 尝试绕过Druid过滤器，直接获取原始连接
            try {
                if (conn.isWrapperFor(Connection.class)) {
                    originConn = conn.unwrap(Connection.class);
                    log.debug("成功获取原始数据库连接，绕过Druid过滤器");
                    stmt = originConn.createStatement();
                } else {
                    stmt = conn.createStatement();
                }
            } catch (Exception e) {
                // 检查是否是连接已关闭的错误
                String errorMsg = e.getMessage();
                if (errorMsg != null && errorMsg.contains("connection already closed")) {
                    log.warn("连接已关闭，尝试重新获取连接 (重试次数: {})", retryCount + 1);
                    closeQuietly(conn, originConn, null);
                    if (retryCount < MAX_RETRY_COUNT) {
                        return executeDirectSqlWithRetry(sql, isSubTableCreation, retryCount + 1);
                    }
                }
                log.error("创建Statement失败", e);
                closeQuietly(conn, originConn, null);
                return false;
            }

            // 4. 检查stmt是否创建成功
            if (stmt == null) {
                log.error("Statement创建失败，stmt为null");
                return false;
            }

            // 5. 直接执行SQL
            if (isSubTableCreation) {
                log.debug("正在执行TDengine子表创建SQL: {}", sql);
            } else {
                log.debug("正在执行TDengine采集SQL: {}", sql);
            }

            stmt.execute(sql);

            if (isSubTableCreation) {
                log.debug("子表创建SQL执行成功");
            } else {
                log.debug("采集SQL执行成功");
            }

            return true;
        } catch (SQLException e) {
            // 检查是否是连接已关闭的错误，如果是则重试
            String errorMsg = e.getMessage();
            if (errorMsg != null && errorMsg.contains("connection already closed") && retryCount < MAX_RETRY_COUNT) {
                log.warn("执行SQL时连接已关闭，尝试重新执行 (重试次数: {})", retryCount + 1);
                closeQuietly(conn, originConn, stmt);
                return executeDirectSqlWithRetry(sql, isSubTableCreation, retryCount + 1);
            }
            log.error("执行采集SQL失败: {}, 错误: {}", sql, e.getMessage());
            return false;
        } finally {
            closeQuietly(conn, originConn, stmt);
        }
    }

    /**
     * 静默关闭资源
     */
    private void closeQuietly(Connection conn, Connection originConn, Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                log.debug("关闭Statement失败", e);
            }
        }

        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                log.debug("关闭Connection失败", e);
            }
        }

        if (originConn != null) {
            try {
                originConn.close();
            } catch (SQLException e) {
                log.debug("关闭Connection失败", e);
            }
        }
    }

    /**
     * 确保子表存在（带缓存优化）
     *
     * @param subTableName 子表名
     * @param createTableSql 创建子表的SQL
     * @return 是否成功
     */
    public boolean ensureSubTableExists(String subTableName, String createTableSql) {
        // 先检查缓存
        if (subTableCacheManager.isSubTableExists(subTableName)) {
            return true;
        }

        // 执行创建子表SQL（CREATE TABLE IF NOT EXISTS）
        boolean success = executeDirectSql(createTableSql, true);

        if (success) {
            // 添加到缓存
            subTableCacheManager.addSubTableToCache(subTableName);
        } else {
            log.error("子表 {} 创建失败", subTableName);
        }

        return success;
    }

    /**
     * 获取缓存统计信息
     *
     * @return 统计信息字符串
     */
    public String getCacheStatistics() {
        return String.format("总SQL执行次数: %d, %s",
                           totalSqlExecutions, subTableCacheManager.getStatistics());
    }

    /**
     * 高性能批量插入设备数据
     * 专为高并发场景优化，支持超大批量数据插入
     *
     * @param tableName 表名
     * @param dataList 数据列表
     * @return 是否执行成功
     */
    public boolean batchInsertDeviceData(String tableName, List<BsDeviceData> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return true;
        }

        // 分批处理，每批最多1000条记录，避免SQL过长
        int batchSize = 1000;
        int totalBatches = (dataList.size() + batchSize - 1) / batchSize;

        // 只有大批量数据才记录INFO日志
        if (dataList.size() > 100) {
            log.info("高性能批量插入：表={}, 总数据量={}, 分{}批处理", tableName, dataList.size(), totalBatches);
        } else {
            log.debug("高性能批量插入：表={}, 总数据量={}, 分{}批处理", tableName, dataList.size(), totalBatches);
        }

        for (int i = 0; i < totalBatches; i++) {
            int startIndex = i * batchSize;
            int endIndex = Math.min(startIndex + batchSize, dataList.size());
            List<BsDeviceData> batch = dataList.subList(startIndex, endIndex);

            if (!executeBatchInsert(tableName, batch)) {
                log.error("高性能批量插入失败：表={}, 批次={}/{}", tableName, i + 1, totalBatches);
                return false;
            }

            log.debug("高性能批量插入：表={}, 批次={}/{}, 数量={}", tableName, i + 1, totalBatches, batch.size());
        }

        // 只有大批量数据才记录INFO日志
        if (dataList.size() > 100) {
            log.info("高性能批量插入完成：表={}, 总插入数量={}", tableName, dataList.size());
        } else {
            log.debug("高性能批量插入完成：表={}, 总插入数量={}", tableName, dataList.size());
        }
        return true;
    }

    /**
     * 执行单批次插入
     */
    private boolean executeBatchInsert(String tableName, List<BsDeviceData> batch) {
        if (batch.isEmpty()) {
            return true;
        }

        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("INSERT INTO iot_data.").append(tableName)
                  .append(" (load_date, data_value, origin_value, batch_no) VALUES ");

        List<String> valuesList = new ArrayList<>(batch.size());
        for (BsDeviceData data : batch) {
            // 防御性编程：如果formattedDate为null，使用当前时间（UTC时区）
            String formattedDate = data.getFormattedDate();
            if (formattedDate == null) {
                // 重要：使用UTC时区格式化，因为TDengine REST API将时间字符串解释为UTC时间
                formattedDate = UTC_DATE_FORMATTER.format(Instant.now());
                log.warn("设备数据的formattedDate为null，使用当前时间(UTC): deviceCode={}, propertyCode={}",
                    data.getDeviceCode(), data.getPropertyCode());
            }

            String values = String.format("('%s','%s','%s','%s')",
                    formattedDate,
                    escapeString(data.getValue() != null ? data.getValue() : ""),
                    escapeString(data.getOriginValue() != null ? data.getOriginValue() : ""),
                    escapeString(data.getBatchNo() != null ? data.getBatchNo() : ""));
            valuesList.add(values);
        }

        sqlBuilder.append(String.join(",", valuesList));
        return executeDirectSql(sqlBuilder.toString());
    }

    /**
     * 直接插入设备数据(带完整TAGS)
     *
     * @param gatewayId 网关ID
     * @param gatewayCode 网关编码
     * @param gatewayName 网关名称
     * @param deviceId 设备ID
     * @param deviceCode 设备编码
     * @param deviceName 设备名称
     * @param hardwareId 硬件ID
     * @param hardwareCode 硬件编码
     * @param hardwareName 硬件名称
     * @param propertyId 属性ID
     * @param propertyCode 属性编码
     * @param propertyName 属性名称
     * @param propertyUnit 属性单位
     * @param dataValue 数据值
     * @param originValue 原始值
     * @param batchNo 批次号
     * @return 是否执行成功
     */
    public boolean insertDeviceData(
            Long gatewayId, String gatewayCode, String gatewayName,
            Long deviceId, String deviceCode, String deviceName,
            Long hardwareId, String hardwareCode, String hardwareName,
            Long propertyId, String propertyCode, String propertyName, String propertyUnit,
            String dataValue, String originValue, String batchNo) {

        // 子表名: device_data_t_{设备编码}_{属性编码}
        String subTableKey = deviceCode + "_" + propertyCode;
        String cleanSubTableKey = sanitizeTableNameComponent(subTableKey);
        String subTableName = "device_data_t_" + cleanSubTableKey;

        // ✅ 确保子表存在(带缓存优化)
        // TAGS顺序: gateway_id, gateway_code, gateway_name, device_id, device_code, device_name,
        //          hardware_id, hardware_code, hardware_name, property_id, property_code, property_name, property_unit
        String createTableSql = String.format(
            "CREATE TABLE IF NOT EXISTS iot_data.%s USING iot_data.device_data TAGS (%d,'%s','%s',%d,'%s','%s',%d,'%s','%s',%d,'%s','%s','%s')",
            subTableName,
            gatewayId != null ? gatewayId : 0,
            escapeString(gatewayCode != null ? gatewayCode : ""),
            escapeString(gatewayName != null ? gatewayName : ""),
            deviceId != null ? deviceId : 0,
            escapeString(deviceCode != null ? deviceCode : ""),
            escapeString(deviceName != null ? deviceName : ""),
            hardwareId != null ? hardwareId : 0,
            escapeString(hardwareCode != null ? hardwareCode : ""),
            escapeString(hardwareName != null ? hardwareName : ""),
            propertyId != null ? propertyId : 0,
            escapeString(propertyCode != null ? propertyCode : ""),
            escapeString(propertyName != null ? propertyName : ""),
            escapeString(propertyUnit != null ? propertyUnit : "")
        );

        if (!ensureSubTableExists(subTableName, createTableSql)) {
            log.error("子表创建失败,无法插入数据: subTableName={}, deviceCode={}, propertyCode={}",
                subTableName, deviceCode, propertyCode);
            return false;
        }

        // 格式化日期为TDengine支持的格式：'2023-04-04 12:00:00.000'
        // 重要：使用UTC时区格式化，因为TDengine REST API将时间字符串解释为UTC时间
        String formattedDate = UTC_DATE_FORMATTER.format(Instant.now());

        // 构建INSERT SQL语句
        String sql = String.format(
                "INSERT INTO iot_data.%s (load_date, data_value, origin_value, batch_no) VALUES ('%s', '%s', '%s', '%s')",
                subTableName,
                formattedDate,
                escapeString(dataValue),
                escapeString(originValue),
                escapeString(batchNo)
        );

        return executeDirectSql(sql);
    }

    /**
     * 转义SQL字符串，防止SQL注入
     *
     * @param str 需要转义的字符串
     * @return 转义后的字符串
     */
    public static String escapeString(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("'", "''");
    }

    /**
     * 清理表名组件，确保符合TDengine表名规范
     * TDengine表名只能包含字母、数字、下划线，不能包含空格和其他特殊字符
     *
     * @param component 表名组件
     * @return 清理后的表名组件
     */
    public static String sanitizeTableNameComponent(String component) {
        if (component == null || component.isEmpty()) {
            return "unknown";
        }

        // 去除首尾空格，然后替换所有非字母数字下划线的字符为下划线
        String sanitized = component.trim()
                .replaceAll("[^a-zA-Z0-9_]", "_")
                .replaceAll("_{2,}", "_"); // 将连续的下划线替换为单个下划线

        // 确保不以数字开头（TDengine表名规范）
        if (sanitized.matches("^\\d.*")) {
            sanitized = "t_" + sanitized;
        }

        // 确保不为空
        if (sanitized.isEmpty()) {
            sanitized = "unknown";
        }

        // 限制长度（TDengine表名组件建议不超过64字符）
        if (sanitized.length() > 64) {
            sanitized = sanitized.substring(0, 64);
        }

        return sanitized;
    }

    /**
     * 清理指定日期之前的数据
     *
     * @param date 截止日期
     * @return 是否执行成功
     */
    public boolean deleteDataBefore(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String formattedDate = sdf.format(date);
        String sql = "DELETE FROM device_data WHERE load_date <= '" + formattedDate + "'";
        return executeDirectSql(sql);
    }

    /**
     * 执行查询SQL
     *
     * @param sql SQL语句
     * @return ResultSet结果集
     */
    public ResultSet executeQuerySql(String sql) {
        return executeQuerySqlWithRetry(sql, 0);
    }

    /**
     * 带重试机制的查询SQL执行
     */
    private ResultSet executeQuerySqlWithRetry(String sql, int retryCount) {
        Connection conn = null;
        Statement stmt = null;
        Connection originConn = null;
        ResultSet result = null;

        try {
            log.debug("使用采集数据源连接TDengine");
            conn = tdengineDataSource.getConnection();

            // 检查连接有效性
            if (conn == null || conn.isClosed()) {
                log.warn("获取到的连接已关闭，尝试重新获取");
                if (retryCount < MAX_RETRY_COUNT) {
                    return executeQuerySqlWithRetry(sql, retryCount + 1);
                }
                log.error("多次重试后仍无法获取有效连接");
                return null;
            }

            try {
                if (conn.isWrapperFor(Connection.class)) {
                    originConn = conn.unwrap(Connection.class);
                    log.debug("成功获取原始数据库连接，绕过Druid过滤器");
                    stmt = originConn.createStatement();
                } else {
                    stmt = conn.createStatement();
                }
            } catch (Exception e) {
                // 检查是否是连接已关闭的错误
                String errorMsg = e.getMessage();
                if (errorMsg != null && errorMsg.contains("connection already closed")) {
                    log.warn("连接已关闭，尝试重新获取连接 (重试次数: {})", retryCount + 1);
                    closeQuietly(conn, originConn, null);
                    if (retryCount < MAX_RETRY_COUNT) {
                        return executeQuerySqlWithRetry(sql, retryCount + 1);
                    }
                }
                log.error("创建Statement失败", e);
                closeQuietly(conn, originConn, null);
                return null;
            }

            log.debug("正在执行TDengine采集查询SQL: {}", sql);
            if (stmt == null) {
                log.error("Statement创建失败，stmt为null");
                return null;
            }
            result = stmt.executeQuery(sql);
            return result;
        } catch (SQLException e) {
            // 检查是否是连接已关闭的错误，如果是则重试
            String errorMsg = e.getMessage();
            if (errorMsg != null && errorMsg.contains("connection already closed") && retryCount < MAX_RETRY_COUNT) {
                log.warn("执行查询SQL时连接已关闭，尝试重新执行 (重试次数: {})", retryCount + 1);
                closeQuietly(conn, originConn, stmt);
                return executeQuerySqlWithRetry(sql, retryCount + 1);
            }
            log.error("执行采集查询SQL失败: {}, 错误: {}", sql, e.getMessage());
            return null;
        } finally {
            // 注意：这里不能关闭连接，因为ResultSet还要使用
            if (result == null) {
                closeQuietly(conn, originConn, stmt);
            }
        }
    }
}