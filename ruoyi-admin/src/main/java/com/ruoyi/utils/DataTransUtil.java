package com.ruoyi.utils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.google.common.collect.ImmutableMap;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataTransUtil {

    public static void main(String[] args) throws Exception {
        // 创建原数据库连接
        Connection oldConnection = getOldConnection();
        Statement oldConnectionStatement = oldConnection.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
        oldConnectionStatement.setFetchSize(5000);

        // 读取原数据库数据
        Map<String, List<Map<String, Object>>> oldData = readOldData(oldConnectionStatement);
        System.out.println(JSON.toJSONString(oldData, JSONWriter.Feature.PrettyFormat));
        // 创建新数据库连接
        Connection newConnection = getNewConnection();
        Statement newConnectionStatement = newConnection.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
        newConnectionStatement.setFetchSize(5000);
    }

    private static Map<String, List<Map<String, Object>>> readOldData(Statement oldConnectionStatement) throws Exception {
        Map<String, List<Map<String, Object>>> result = new HashMap<>();
        result.put("product", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_product")));
        result.put("productField", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_product_field")));
        result.put("productModel", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_product_model")));
        result.put("productPart", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_product_part")));
        result.put("productWarn", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_product_warn")));
        result.put("hardware", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_devicetype")));
        result.put("hardwareField", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_devicetype_field")));
        result.put("gateway", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_device_gatway")));
        result.put("device", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_device")));
        result.put("deviceCheck", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_iot_device_check")));
        result.put("company", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_company")));
        result.put("member", resultSetToList(oldConnectionStatement.executeQuery("select * from subei_member")));
        return result;
    }

    public static List<Map<String, Object>> resultSetToList(ResultSet rs) throws SQLException {
        List<Map<String, Object>> resultList = new ArrayList<>();
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();
        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            for (int i = 1; i <= columnCount; i++) {
                // 获取列名和值
                String columnName = metaData.getColumnName(i);
                Object value = rs.getObject(i);
                row.put(columnName, value);
            }
            resultList.add(row);
        }
        return resultList;
    }



    public static Connection getOldConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://124.71.213.7:3306/iot_biteman?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8",
                "root",
                "Biteman2022!@#"
        );
    }

    public static Connection getNewConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://124.71.213.7:3306/beta_saas_test?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8",
                "root",
                "Biteman2022!@#"
        );
    }


}
