package com.ruoyi.business.iot.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

/**
 * TDengine原始JDBC工具类
 * 使用连接池获取连接，专用于执行TDengine不支持参数化的DDL语句和特殊语法
 * 相比直接使用DriverManager，使用连接池可以提高连接复用效率
 */
@Component
public class TDengineRawJdbcUtil {
    private static final Logger log = LoggerFactory.getLogger(TDengineRawJdbcUtil.class);

    @Resource(name = "tdengineBusinessDataSource")
    private DataSource tdengineDataSource;

    /**
     * 使用连接池执行SQL语句，专用于处理TDengine特有语法
     *
     * @param sql TDengine特有语法的SQL语句
     * @return 是否执行成功
     */
    public boolean executeSpecialSql(String sql) {
        Connection conn = null;
        Statement stmt = null;
        Connection originConn = null;
        
        try {
            // 使用连接池获取连接
            log.info("使用连接池获取TDengine连接: {}", tdengineDataSource);
            conn = tdengineDataSource.getConnection();
            
            // 尝试绕过Druid过滤器，直接获取原始连接来处理TDengine特有语法
            try {
                if (conn.isWrapperFor(Connection.class)) {
                    originConn = conn.unwrap(Connection.class);
                    log.debug("成功获取原始数据库连接，绕过Druid过滤器");
                    stmt = originConn.createStatement();
                } else {
                    // 创建Statement对象
                    stmt = conn.createStatement();
                }
            } catch (Exception e) {
                log.debug("无法绕过Druid过滤器，使用普通连接: {}", e.getMessage());
                stmt = conn.createStatement();
            }
            
            // 直接执行SQL
            log.info("执行TDengine特殊SQL: {}", sql);
            stmt.execute(sql);
            log.info("SQL执行成功");
            return true;
        } catch (SQLException e) {
            log.error("执行SQL失败: {}, 错误: {}", sql, e.getMessage(), e);
            return false;
        } finally {
            // 关闭资源（连接会自动返回到连接池）
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    log.warn("关闭Statement失败", e);
                }
            }
            
            if (originConn != null) {
                try {
                    originConn.close();
                } catch (SQLException e) {
                    log.warn("关闭原始Connection失败", e);
                }
            }
            
            if (conn != null) {
                try {
                    conn.close(); // 这里实际上是归还连接到连接池
                } catch (SQLException e) {
                    log.warn("归还Connection到连接池失败", e);
                }
            }
        }
    }
    
    /**
     * 创建子表专用方法，特别处理TDengine的USING TAGS语法
     *
     * @param tableName 子表名
     * @param superTableName 超级表名
     * @param tags 标签值的参数列表，格式为key1,value1,key2,value2...
     * @return 是否创建成功
     */
    public boolean createSubTable(String tableName, String superTableName, Object... tags) {
        if (tags == null || tags.length == 0) {
            log.error("创建子表时标签参数不能为空");
            return false;
        }
        
        // 构建标签部分
        StringBuilder tagsBuilder = new StringBuilder();
        for (int i = 0; i < tags.length; i++) {
            if (i > 0) {
                tagsBuilder.append(", ");
            }
            
            Object tag = tags[i];
            if (tag instanceof String) {
                // 字符串类型需要加引号并转义
                tagsBuilder.append("'").append(escapeString((String) tag)).append("'");
            } else {
                // 数字类型直接添加
                tagsBuilder.append(tag);
            }
        }
        
        // 构建完整的创建表SQL
        String sql = String.format(
            "CREATE TABLE IF NOT EXISTS %s USING %s TAGS (%s)",
            tableName,
            superTableName,
            tagsBuilder.toString()
        );
        
        return executeSpecialSql(sql);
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
} 