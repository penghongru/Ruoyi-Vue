package com.ruoyi.iot.service.impl;

import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.util.TDengineCollectorJdbcUtil;
import com.ruoyi.iot.service.IDeviceDataCollectorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 设备数据采集服务实现类
 * 专用于数据采集组件，使用采集数据源
 *
 * @author ruoyi
 */
@Service
public class DeviceDataCollectorServiceImpl implements IDeviceDataCollectorService {
    private static final Logger log = LoggerFactory.getLogger(DeviceDataCollectorServiceImpl.class);

    @Resource
    private TDengineCollectorJdbcUtil tdengineCollectorJdbcUtil;

    /**
     * 批量新增设备采集数据
     * 使用采集数据源进行存储
     *
     * @param bsDeviceDataList 设备数据集合
     * @return 成功插入的数量
     */
    @Transactional
    @Override
    public int insertDeviceDataBatch(List<BsDeviceData> bsDeviceDataList) {
        if (bsDeviceDataList == null || bsDeviceDataList.isEmpty()) {
            return 0;
        }

        log.info("采集数据服务：开始批量插入设备数据，数量={}", bsDeviceDataList.size());

        // 按完整子表名分组 - 修正关键逻辑
        Map<String, List<BsDeviceData>> subTableGroupMap = bsDeviceDataList.stream()
                .filter(data -> data.getDeviceCode() != null && !data.getDeviceCode().isEmpty())
                .collect(Collectors.groupingBy(this::generateSubTableName));

        int totalInserted = 0;
        Set<String> createdTables = new HashSet<>(); // 缓存已创建的子表

        // 对每个子表的数据执行批量插入
        for (Map.Entry<String, List<BsDeviceData>> entry : subTableGroupMap.entrySet()) {
            String subTableName = entry.getKey();
            List<BsDeviceData> subTableDataList = entry.getValue();

            if (subTableDataList.isEmpty()) {
                continue;
            }

            log.info("采集数据服务：处理子表{}的数据，数量={}", subTableName, subTableDataList.size());

            // 确保子表存在（只创建一次）
            if (!createdTables.contains(subTableName)) {
                ensureSubTableExists(subTableDataList.get(0), subTableName);
                createdTables.add(subTableName);
            }

            // 使用TDengineCollectorJdbcUtil的高性能批量插入
            boolean result = tdengineCollectorJdbcUtil.batchInsertDeviceData(subTableName, subTableDataList);
            if (result) {
                totalInserted += subTableDataList.size();
                log.info("采集数据服务：子表{}批量插入成功，插入{}条数据", subTableName, subTableDataList.size());
            } else {
                log.error("采集数据服务：子表{}批量插入失败", subTableName);
            }
        }

        log.info("采集数据服务：批量插入完成，总计插入{}条数据，涉及{}个子表", totalInserted, subTableGroupMap.size());
        return totalInserted;
    }

    /**
     * 生成子表名
     * 修复：去除重复的deviceCode，添加表名组件清理
     *
     * @param data 设备数据
     * @return 子表名
     */
    private String generateSubTableName(BsDeviceData data) {
        // 使用TDengineCollectorJdbcUtil的清理方法确保表名符合规范
        String deviceCode = TDengineCollectorJdbcUtil.sanitizeTableNameComponent(data.getDeviceCode());
        String gatewayCode = TDengineCollectorJdbcUtil.sanitizeTableNameComponent(data.getGatewayCode());
        String hardwareCode = TDengineCollectorJdbcUtil.sanitizeTableNameComponent(data.getHardwareCode());
        String propertyCode = TDengineCollectorJdbcUtil.sanitizeTableNameComponent(data.getPropertyCode());

        return String.format("device_data_%s_%s_%s_%s",
                deviceCode,
                gatewayCode,
                hardwareCode,
                propertyCode);
    }

    /**
     * 确保子表存在（使用缓存优化）
     *
     * @param data 设备数据
     * @param subTableName 子表名
     */
    private void ensureSubTableExists(BsDeviceData data, String subTableName) {
        if (data == null) {
            return;
        }

        // 创建子表的SQL - 使用超级表device_data
        String createTableSql = String.format(
                "CREATE TABLE IF NOT EXISTS iot_data.%s USING iot_data.device_data TAGS (%d,'%s','%s',%d,'%s','%s',%d,'%s','%s',%d,'%s','%s','%s')",
                subTableName,
                data.getGatewayId() != null ? data.getGatewayId() : 0L,
                TDengineCollectorJdbcUtil.escapeString(data.getGatewayCode() != null ? data.getGatewayCode() : ""),
                TDengineCollectorJdbcUtil.escapeString(data.getGatewayName() != null ? data.getGatewayName() : ""),
                data.getDeviceId() != null ? data.getDeviceId() : 0L,
                TDengineCollectorJdbcUtil.escapeString(data.getDeviceCode() != null ? data.getDeviceCode() : ""),
                TDengineCollectorJdbcUtil.escapeString(data.getDeviceName() != null ? data.getDeviceName() : ""),
                data.getHardwareId() != null ? data.getHardwareId() : 0L,
                TDengineCollectorJdbcUtil.escapeString(data.getHardwareCode() != null ? data.getHardwareCode() : ""),
                TDengineCollectorJdbcUtil.escapeString(data.getHardwareName() != null ? data.getHardwareName() : ""),
                data.getPropertyId() != null ? data.getPropertyId() : 0L,
                TDengineCollectorJdbcUtil.escapeString(data.getPropertyCode() != null ? data.getPropertyCode() : ""),
                TDengineCollectorJdbcUtil.escapeString(data.getPropertyName() != null ? data.getPropertyName() : ""),
                TDengineCollectorJdbcUtil.escapeString(data.getPropertyUnit() != null ? data.getPropertyUnit() : "")
        );

        // 使用缓存优化的子表存在性检查
        tdengineCollectorJdbcUtil.ensureSubTableExists(subTableName, createTableSql);
    }

    /**
     * 新增单条设备采集数据
     * 使用采集数据源进行存储
     *
     * @param bsDeviceData 设备数据
     * @return 是否成功
     */
    @Override
    public int insertDeviceData(BsDeviceData bsDeviceData) {
        if (bsDeviceData == null || bsDeviceData.getDeviceCode() == null) {
            log.warn("采集数据服务：无效的设备数据");
            return 0;
        }

        log.info("采集数据服务：插入单条设备数据，设备编码={}", bsDeviceData.getDeviceCode());

        // 生成子表名并确保子表存在
        String subTableName = generateSubTableName(bsDeviceData);
        ensureSubTableExists(bsDeviceData, subTableName);

        // 使用TDengineCollectorJdbcUtil直接插入数据
        boolean result = tdengineCollectorJdbcUtil.insertDeviceData(
                bsDeviceData.getDeviceCode(),
                bsDeviceData.getValue(),
                bsDeviceData.getOriginValue(),
                bsDeviceData.getBatchNo()
        );

        return result ? 1 : 0;
    }
} 