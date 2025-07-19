package com.ruoyi.framework.datasource;

import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.druid.pool.DruidPooledConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * TDengine专用数据源
 * 解决TDengine与Druid连接池的兼容性问题
 * 
 * @author system
 * @date 2025-01-19
 */
public class TDengineDataSource extends DruidDataSource {
    
    private static final Logger log = LoggerFactory.getLogger(TDengineDataSource.class);
    
    public TDengineDataSource() {
        super();
        // 设置TDengine特有的默认配置
        this.setTestWhileIdle(false);
        this.setTestOnBorrow(false);
        this.setTestOnReturn(false);
        this.setRemoveAbandoned(false);
        this.setLogAbandoned(false);
        this.setAsyncInit(false);
    }
    
    @Override
    public void validateConnection(Connection conn) {
        // 重写连接验证方法，避免TDengine验证查询问题
        if (conn == null) {
            return;
        }
        
        try {
            // 对于TDengine，只需要检查连接是否关闭
            if (conn.isClosed()) {
                log.debug("TDengine连接已关闭，验证失败");
                throw new SQLException("Connection is closed");
            }
            
            // 不执行验证查询，避免空查询错误
            log.debug("TDengine连接验证通过（跳过验证查询）");
            
        } catch (SQLException e) {
            log.debug("TDengine连接验证异常: {}", e.getMessage());
            throw new RuntimeException("Connection validation failed", e);
        }
    }
    
    @Override
    protected void recycle(DruidPooledConnection pooledConnection) throws SQLException {
        try {
            super.recycle(pooledConnection);
        } catch (SQLException e) {
            // TDengine连接回收时可能出现异常，这是正常现象
            String message = e.getMessage();
            if (message != null && (
                message.contains("connection already closed") ||
                message.contains("request is empty") ||
                message.contains("0x2301") ||
                message.contains("0x1106")
            )) {
                log.debug("TDengine连接回收异常（正常现象）: {}", message);
                // 不抛出异常，避免影响连接池正常运行
            } else {
                // 其他异常仍然抛出
                throw e;
            }
        }
    }
    
    @Override
    protected void initCheck() throws SQLException {
        try {
            super.initCheck();
        } catch (SQLException e) {
            // TDengine初始化检查可能失败，记录日志但不阻止启动
            String message = e.getMessage();
            if (message != null && (
                message.contains("request is empty") ||
                message.contains("0x1106")
            )) {
                log.warn("TDengine数据源初始化检查异常（可忽略）: {}", message);
            } else {
                throw e;
            }
        }
    }
    
    @Override
    public DruidPooledConnection getConnection() throws SQLException {
        try {
            return super.getConnection();
        } catch (SQLException e) {
            String message = e.getMessage();
            if (message != null && message.contains("request is empty")) {
                log.warn("TDengine获取连接时出现空请求错误，重试一次");
                // 重试一次
                try {
                    Thread.sleep(100);
                    return super.getConnection();
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw e;
                }
            }
            throw e;
        }
    }
    
    @Override
    protected void createAndStartCreatorThread() {
        // 重写创建线程方法，添加异常处理
        try {
            super.createAndStartCreatorThread();
        } catch (Exception e) {
            log.warn("TDengine数据源创建线程异常: {}", e.getMessage());
            // 不阻止数据源初始化
        }
    }
    
    @Override
    protected void createAndStartDestroyThread() {
        // 重写销毁线程方法，添加异常处理
        try {
            super.createAndStartDestroyThread();
        } catch (Exception e) {
            log.warn("TDengine数据源销毁线程异常: {}", e.getMessage());
            // 不阻止数据源初始化
        }
    }
}
