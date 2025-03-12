package com.ruoyi.config;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class TableManager {

    @Resource
    private JdbcTemplate jdbcTemplate;

    public void createDeviceDataTableIfNotExist(String deviceCode) {
        createTableIfNotExists("bs_device_data",deviceCode);
    }

    public void createTableIfNotExists(String tableName,String deviceCode) {
        String newTableName = tableName + "_" + deviceCode;
        if (!tableExists(newTableName)) {
            String sql = "CREATE TABLE " + newTableName + " LIKE bs_device_data";  // 复制原表结构
            jdbcTemplate.execute(sql);
        }
    }

    private boolean tableExists(String tableName) {
        return jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM information_schema.TABLES WHERE TABLE_NAME = ?",
                Integer.class, tableName
        ) > 0;
    }
}