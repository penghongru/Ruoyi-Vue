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
    public boolean executeDirectSql(String sql, boolean isSubTableCreation) {
        Connection conn = null;
        Statement stmt = null;
        Connection originConn = null;

        try {
            totalSqlExecutions++;

            // 1. 获取原始JDBC连接，并尝试关闭过滤功能
            log.debug("使用采集数据源连接TDengine");
            conn = tdengineDataSource.getConnection();

            // 2. 尝试绕过Druid过滤器，直接获取原始连接
            try {
                if (conn.isWrapperFor(Connection.class)) {
                    originConn = conn.unwrap(Connection.class);
                    log.debug("成功获取原始数据库连接，绕过Druid过滤器");
                    stmt = originConn.createStatement();
                } else {
                    // 3. 创建Statement对象（不是PreparedStatement）
                    stmt = conn.createStatement();
                }
            } catch (Exception e) {
                closeConnectionSafely(conn);
                closeConnectionSafely(originConn);
            }

            // 4. 直接执行SQL（不使用预处理器）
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
            log.error("执行采集SQL失败: {}, 错误: {}", sql, e.getMessage(), e);
            return false;
        } finally {
            // 安全关闭资源，避免TDengine连接池回收错误
            closeStatementSafely(stmt);
            closeConnectionSafely(conn);
            closeConnectionSafely(originConn);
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
     * 高性能批量插入设备数据（优化版本）
     * 专为高并发场景优化，支持超大批量数据插入，增加重试机制和性能监控
     *
     * @param tableName 表名
     * @param dataList 数据列表
     * @return 是否执行成功
     */
    public boolean batchInsertDeviceData(String tableName, List<BsDeviceData> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return true;
        }

        long startTime = System.currentTimeMillis();

        // 动态调整批次大小，根据数据量优化性能
        int batchSize = calculateOptimalBatchSize(dataList.size());
        int totalBatches = (dataList.size() + batchSize - 1) / batchSize;

        // 只有大批量数据才记录INFO日志
        if (dataList.size() > 100) {
            log.info("高性能批量插入：表={}, 总数据量={}, 分{}批处理, 批次大小={}",
                    tableName, dataList.size(), totalBatches, batchSize);
        } else {
            log.debug("高性能批量插入：表={}, 总数据量={}, 分{}批处理, 批次大小={}",
                     tableName, dataList.size(), totalBatches, batchSize);
        }

        int successfulBatches = 0;
        for (int i = 0; i < totalBatches; i++) {
            int startIndex = i * batchSize;
            int endIndex = Math.min(startIndex + batchSize, dataList.size());
            List<BsDeviceData> batch = dataList.subList(startIndex, endIndex);

            // 增加重试机制
            boolean success = executeBatchInsertWithRetry(tableName, batch, 3);
            if (success) {
                successfulBatches++;
                log.debug("高性能批量插入：表={}, 批次={}/{}, 数量={}", tableName, i + 1, totalBatches, batch.size());
            } else {
                log.error("高性能批量插入失败：表={}, 批次={}/{}, 数量={}", tableName, i + 1, totalBatches, batch.size());
                // 继续处理其他批次，不立即返回失败
            }
        }

        long duration = System.currentTimeMillis() - startTime;
        boolean allSuccess = successfulBatches == totalBatches;

        // 记录性能指标
        if (dataList.size() > 100 || duration > 5000 || !allSuccess) {
            log.info("高性能批量插入完成：表={}, 总数据量={}, 成功批次={}/{}, 耗时={}ms, 平均速率={:.1f}条/秒",
                    tableName, dataList.size(), successfulBatches, totalBatches, duration,
                    duration > 0 ? (dataList.size() * 1000.0 / duration) : 0);
        } else {
            log.debug("高性能批量插入完成：表={}, 总数据量={}, 耗时={}ms", tableName, dataList.size(), duration);
        }

        return allSuccess;
    }

    /**
     * 计算最优批次大小
     */
    private int calculateOptimalBatchSize(int totalSize) {
        if (totalSize <= 100) {
            return totalSize; // 小批量直接处理
        } else if (totalSize <= 1000) {
            return 500; // 中等批量
        } else if (totalSize <= 5000) {
            return 1000; // 大批量
        } else {
            return 1500; // 超大批量，增加批次大小以提高效率
        }
    }

    /**
     * 带重试机制的批量插入
     */
    private boolean executeBatchInsertWithRetry(String tableName, List<BsDeviceData> batch, int maxRetries) {
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                if (executeBatchInsert(tableName, batch)) {
                    return true;
                }
            } catch (Exception e) {
                log.warn("批量插入第{}次尝试失败：表={}, 批次大小={}, 错误={}",
                        attempt, tableName, batch.size(), e.getMessage());

                if (attempt < maxRetries) {
                    // 重试前短暂等待
                    try {
                        Thread.sleep(100 * attempt); // 递增等待时间
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }

        log.error("批量插入最终失败：表={}, 批次大小={}, 已重试{}次", tableName, batch.size(), maxRetries);
        return false;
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
            String values = String.format("('%s','%s','%s','%s')",
                    data.getFormattedDate(),
                    escapeString(data.getValue() != null ? data.getValue() : ""),
                    escapeString(data.getOriginValue() != null ? data.getOriginValue() : ""),
                    escapeString(data.getBatchNo() != null ? data.getBatchNo() : ""));
            valuesList.add(values);
        }

        sqlBuilder.append(String.join(",", valuesList));
        return executeDirectSql(sqlBuilder.toString());
    }

    /**
     * 直接插入设备数据
     *
     * @param deviceCode  设备编码
     * @param dataValue   数据值
     * @param originValue 原始值
     * @param batchNo     批次号
     * @return 是否执行成功
     */
    public boolean insertDeviceData(String deviceCode, String dataValue,
                                    String originValue, String batchNo) {
        // 格式化日期为TDengine支持的格式：'2023-04-04 12:00:00.000'
        String formattedDate = DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss.SSS",DateUtils.getNowDate());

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
        Connection conn = null;
        Statement stmt = null;
        Connection originConn = null;
        ResultSet result = null;

        try {
            log.debug("使用采集数据源连接TDengine");
            conn = tdengineDataSource.getConnection();

            try {
                if (conn.isWrapperFor(Connection.class)) {
                    originConn = conn.unwrap(Connection.class);
                    log.debug("成功获取原始数据库连接，绕过Druid过滤器");
                    stmt = originConn.createStatement();
                } else {
                    stmt = conn.createStatement();
                }
            } catch (Exception e) {
                closeConnectionSafely(conn);
                closeConnectionSafely(originConn);
            }

            log.debug("正在执行TDengine采集查询SQL: {}", sql);
            if (stmt == null) {
                return null;
            }
            result = stmt.executeQuery(sql);
            return result;
        } catch (SQLException e) {
            log.error("执行采集查询SQL失败: {}, 错误: {}", sql, e.getMessage(), e);
            return null;
        } finally {
            // 注意：这里不能关闭连接，因为ResultSet还要使用
            if (result == null) {
                closeStatementSafely(stmt);
                closeConnectionSafely(conn);
                closeConnectionSafely(originConn);
            }
        }
    }

    /**
     * 安全关闭Statement
     */
    private void closeStatementSafely(Statement statement) {
        if (statement != null) {
            try {
                if (!statement.isClosed()) {
                    statement.close();
                }
            } catch (Exception e) {
                // TDengine Statement关闭时可能抛出异常，这是正常现象
                log.debug("关闭Statement时出现异常（TDengine正常现象）: {}", e.getMessage());
            }
        }
    }

    /**
     * 安全关闭Connection
     */
    private void closeConnectionSafely(Connection connection) {
        if (connection != null) {
            try {
                // 检查连接是否已关闭，避免重复关闭
                if (!connection.isClosed()) {
                    // 对于TDengine连接，先尝试清除警告，如果失败就直接关闭
                    try {
                        connection.clearWarnings();
                    } catch (Exception e) {
                        log.debug("清除连接警告失败（TDengine正常现象）: {}", e.getMessage());
                    }
                    connection.close();
                }
            } catch (Exception e) {
                // TDengine连接关闭时可能抛出异常，这是正常现象，记录debug级别日志
                log.debug("关闭Connection时出现异常（TDengine连接池正常现象）: {}", e.getMessage());
            }
        }
    }
}