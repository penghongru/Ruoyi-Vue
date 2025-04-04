package com.ruoyi.business.iot.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

/**
 * TDengine连接测试类
 * 仅在开发环境中启用（通过Profile控制）
 */
@Component
@Profile("dev")  // 仅在开发环境中启用
public class TDengineConnectionTest implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(TDengineConnectionTest.class);
    
    @Autowired(required = false)
    private TDengineJdbcUtil tdengineJdbcUtil;
    
    @Autowired(required = false)
    private DataSource tdengineDataSource;
    
    @Override
    public void run(String... args) throws Exception {
        testTDengineConnection();
    }
    
    /**
     * 测试TDengine连接和简单SQL执行
     */
    private void testTDengineConnection() {
        if (tdengineJdbcUtil == null) {
            log.warn("TDengineJdbcUtil未注入，跳过TDengine连接测试");
            return;
        }
        
        log.info("开始测试TDengine连接...");
        
        // 测试1：通过工具类执行SQL
        boolean result = tdengineJdbcUtil.executeDirectSql("SELECT SERVER_STATUS()");
        log.info("工具类测试结果: {}", result ? "成功" : "失败");
        
        // 测试2：尝试直接获取连接
        if (tdengineDataSource != null) {
            Connection conn = null;
            Statement stmt = null;
            try {
                conn = tdengineDataSource.getConnection();
                stmt = conn.createStatement();
                boolean queryResult = stmt.execute("SELECT SERVER_STATUS()");
                log.info("直接连接测试结果: {}", queryResult ? "成功" : "失败");
            } catch (Exception e) {
                log.error("直接连接测试失败: {}", e.getMessage(), e);
            } finally {
                try {
                    if (stmt != null) stmt.close();
                    if (conn != null) conn.close();
                } catch (Exception e) {
                    log.warn("关闭连接失败: {}", e.getMessage());
                }
            }
        } else {
            log.warn("TDengine数据源未注入，跳过直接连接测试");
        }
        
        log.info("TDengine连接测试完成");
    }
} 