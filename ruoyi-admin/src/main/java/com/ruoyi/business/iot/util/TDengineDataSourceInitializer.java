package com.ruoyi.business.iot.util;

import com.alibaba.druid.pool.DruidDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * TDengine数据源初始化器
 * 确保TDengine连接池正确配置和初始化
 */
@Component
public class TDengineDataSourceInitializer implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(TDengineDataSourceInitializer.class);

    @Resource(name = "tdengineDataSource")
    private DataSource tdengineDataSource;

    @Resource(name = "tdengineCollectorDataSource")
    private DataSource tdengineCollectorDataSource;

    @Resource(name = "tdengineBusinessDataSource")
    private DataSource tdengineBusinessDataSource;

    @Autowired
    private TDengineConnectionPoolMonitor connectionPoolMonitor;

    @Override
    public void run(String... args) throws Exception {
        log.info("开始初始化TDengine数据源连接池...");
        
        // 初始化主数据源
        initializeDataSource("主数据源", tdengineDataSource);
        
        // 初始化采集数据源
        initializeDataSource("采集数据源", tdengineCollectorDataSource);
        
        // 初始化业务数据源
        initializeDataSource("业务数据源", tdengineBusinessDataSource);
        
        // 输出连接池状态
        connectionPoolMonitor.logAllConnectionPoolStatus();
        
        log.info("TDengine数据源连接池初始化完成！");
    }

    /**
     * 初始化单个数据源
     */
    private void initializeDataSource(String name, DataSource dataSource) {
        log.info("正在初始化{}...", name);
        
        try {
            // 确保是DruidDataSource
            if (dataSource instanceof DruidDataSource) {
                DruidDataSource druidDataSource = (DruidDataSource) dataSource;
                
                // 确保验证查询正确设置
                String validationQuery = druidDataSource.getValidationQuery();
                if (validationQuery == null || validationQuery.contains("DUAL")) {
                    log.warn("{}的验证查询不正确，正在修正...", name);
                    druidDataSource.setValidationQuery("SELECT 1");
                }
                
                // 确保testOnBorrow为true（避免使用已关闭的连接）
                if (!druidDataSource.isTestOnBorrow()) {
                    log.warn("{}的testOnBorrow为false，正在修正...", name);
                    druidDataSource.setTestOnBorrow(true);
                }

                // 确保testOnReturn为false（归还时不需要验证）
                if (druidDataSource.isTestOnReturn()) {
                    log.warn("{}的testOnReturn为true，正在修正...", name);
                    druidDataSource.setTestOnReturn(false);
                }

                // 确保testWhileIdle为true
                if (!druidDataSource.isTestWhileIdle()) {
                    log.warn("{}的testWhileIdle为false，正在修正...", name);
                    druidDataSource.setTestWhileIdle(true);
                }
                
                log.info("{}配置检查完成", name);
            }
            
            // 测试连接
            testConnection(name, dataSource);
            
        } catch (Exception e) {
            log.error("初始化{}失败: {}", name, e.getMessage(), e);
        }
    }

    /**
     * 测试数据源连接
     */
    private void testConnection(String name, DataSource dataSource) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            log.info("正在测试{}的连接...", name);
            conn = dataSource.getConnection();
            stmt = conn.createStatement();
            
            // 使用TDengine兼容的查询
            rs = stmt.executeQuery("SELECT 1");
            
            if (rs.next()) {
                log.info("{}连接测试成功！", name);
            } else {
                log.warn("{}连接测试返回空结果", name);
            }
            
        } catch (Exception e) {
            log.error("{}连接测试失败: {}", name, e.getMessage());
            // 不抛出异常，继续其他数据源的初始化
        } finally {
            // 关闭资源
            if (rs != null) {
                try {
                    rs.close();
                } catch (Exception e) {
                    log.warn("关闭ResultSet失败", e);
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (Exception e) {
                    log.warn("关闭Statement失败", e);
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {
                    log.warn("关闭Connection失败", e);
                }
            }
        }
    }
} 