package com.ruoyi.business.iot.service.impl;

import com.google.common.collect.ImmutableList;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.*;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.domain.PropertyHistoryResponse;
import com.ruoyi.business.iot.mapper.TDengineDeviceDataMapper;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.business.iot.util.TDengineBizJdbcUtil;
import com.ruoyi.business.iot.util.TDengineRawJdbcUtil;
import com.ruoyi.iot.cache.SubTableCacheManager;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StreamUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 设备上报数据服务实现类 - TDengine版本
 *
 * @author ruoyi
 */
@Service("tdengineDeviceDataService")
@DataSource(DataSourceType.TDENGINE)
public class TDEngineDeviceDataServiceImpl implements IBsDeviceDataService {
    private static final Logger log = LoggerFactory.getLogger(TDEngineDeviceDataServiceImpl.class);

    @Resource
    private TDengineDeviceDataMapper tdengineDeviceDataMapper;

    @Resource
    private com.ruoyi.business.iot.util.TDengineBizJdbcUtil tdengineJdbcUtil;

    @Resource
    private TDengineRawJdbcUtil tdengineRawJdbcUtil;

    @Resource
    private SubTableCacheManager subTableCacheManager;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource
    private IBsProductService productService;
    @Resource
    private IBsDeviceService deviceService;
    @Resource
    private IBsProductPropertyService productPropertyService;
    @Resource
    private IBsGatewayService gatewayService;

    /**
     * 查询设备上报数据
     *
     * @param id 设备上报数据主键
     * @return 设备上报数据
     */
    @Override
    public BsDeviceData selectBsDeviceDataById(Long id) {
        return tdengineJdbcUtil.queryDeviceDataById(id);
    }

    /**
     * 查询设备上报数据列表
     *
     * @param bsDeviceData 设备上报数据
     * @return 设备上报数据
     */
    @Override
    public List<BsDeviceData> selectBsDeviceDataList(BsDeviceData bsDeviceData) {
        Date beginDate = null;
        Date endDate = null;

        // 从参数中获取日期范围
        if (bsDeviceData.getParams() != null) {
            Object beginObj = bsDeviceData.getParams().get("beginLoadDate");
            Object endObj = bsDeviceData.getParams().get("endLoadDate");

            if (beginObj instanceof Date) {
                beginDate = (Date) beginObj;
            }

            if (endObj instanceof Date) {
                endDate = (Date) endObj;
            }
        }

        return tdengineJdbcUtil.queryDeviceDataList(
                bsDeviceData.getDeviceId(),
                bsDeviceData.getDeviceCode(),
                bsDeviceData.getPropertyId(),
                beginDate,
                endDate
        );
    }

    /**
     * 新增设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    @Override
    public int insertBsDeviceData(BsDeviceData bsDeviceData) {
        // 确保子表存在
        ensureSubTableExists(bsDeviceData);

        // 使用TDengineJdbcUtil直接插入数据
        boolean result = tdengineJdbcUtil.insertDeviceData(
                bsDeviceData.getDeviceCode(),
                bsDeviceData.getValue(),
                bsDeviceData.getOriginValue(),
                bsDeviceData.getBatchNo()
        );

        return result ? 1 : 0;
    }

    /**
     * 批量新增设备上报数据
     *
     * @param bsDeviceDataList 设备上报数据集合
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsDeviceDataBatch(List<BsDeviceData> bsDeviceDataList) {
        if (bsDeviceDataList == null || bsDeviceDataList.isEmpty()) {
            return 0;
        }

        // 按设备编码分组
        Map<String, List<BsDeviceData>> deviceGroupMap = bsDeviceDataList.stream()
                .collect(Collectors.groupingBy(BsDeviceData::getDeviceCode));

        int totalInserted = 0;

        // 对每一组设备数据执行批量插入
        for (Map.Entry<String, List<BsDeviceData>> entry : deviceGroupMap.entrySet()) {
            String deviceCode = entry.getKey();
            List<BsDeviceData> deviceDataList = entry.getValue();

            if (deviceCode == null || deviceCode.isEmpty() || deviceDataList.isEmpty()) {
                continue;
            }
            // 确保子表存在（使用第一条数据来确认）
            ensureSubTableExists(deviceDataList.get(0));
            log.info("开始批量插入设备数据：设备编码={}", deviceCode);
            for (BsDeviceData data : deviceDataList) {
                if (data.getDeviceCode() == null) {
                    log.warn("跳过无效设备数据：设备编码为空");
                    continue;
                }
                // 确保子表存在
                ensureSubTableExists(data);
                // 构建批量插入SQL，使用清理后的表名组件
                StringBuilder sqlBuilder = new StringBuilder();
                // TDEngine支持多条INSERT语句批量执行
                String cleanDeviceCode = TDengineBizJdbcUtil.sanitizeTableNameComponent(deviceCode);
                String cleanGatewayCode = TDengineBizJdbcUtil.sanitizeTableNameComponent(data.getGatewayCode());
                String cleanHardwareCode = TDengineBizJdbcUtil.sanitizeTableNameComponent(data.getHardwareCode());
                String cleanPropertyCode = TDengineBizJdbcUtil.sanitizeTableNameComponent(data.getPropertyCode());

                sqlBuilder.append(String.format("INSERT INTO iot_data.device_data_%s_%s_%s_%s " +
                                "(load_date, data_value, origin_value, batch_no) " +
                                "VALUES " +
                                "('%s',%s,'%s','%s')",
                        cleanDeviceCode,
                        cleanGatewayCode,
                        cleanHardwareCode,
                        cleanPropertyCode,
                        data.getFormattedDate(),
                        TDengineBizJdbcUtil.escapeString(data.getValue() != null ? data.getValue() : ""),
                        TDengineBizJdbcUtil.escapeString(data.getOriginValue() != null ? data.getOriginValue() : ""),
                        TDengineBizJdbcUtil.escapeString(data.getBatchNo() != null ? data.getBatchNo() : "")));
                sqlBuilder.append(";");
                // 执行批量插入
                String sql = sqlBuilder.toString();
                if (!sql.isEmpty()) {
                    log.info("批量插入设备数据SQL：{}", sql);
                    boolean result = tdengineJdbcUtil.executeDirectSql(sql);
                    if (result) {
                        totalInserted += deviceDataList.size();
                    }
                    gatewayService.refreshGatewayStatus(data.getGatewayCode());
                }
            }
        }
        return totalInserted;
    }

    /**
     * 修改设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    @Override
    public int updateBsDeviceData(BsDeviceData bsDeviceData) {
        // 使用TDengineJdbcUtil直接更新数据
        boolean result = tdengineJdbcUtil.updateDeviceData(
                bsDeviceData.getDeviceCode(),
                bsDeviceData.getId(),
                bsDeviceData.getLoadDate(),
                bsDeviceData.getValue(),
                bsDeviceData.getOriginValue(),
                bsDeviceData.getBatchNo()
        );

        return result ? 1 : 0;
    }

    /**
     * 批量修改设备上报数据
     *
     * @param bsDeviceDataList 设备上报数据集合
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsDeviceDataBatch(List<BsDeviceData> bsDeviceDataList) {
        if (bsDeviceDataList == null || bsDeviceDataList.isEmpty()) {
            return 0;
        }

        // 按设备编码分组
        Map<String, List<BsDeviceData>> deviceGroupMap = bsDeviceDataList.stream()
                .collect(Collectors.groupingBy(BsDeviceData::getDeviceCode));

        int totalUpdated = 0;

        // 对每一组设备数据执行批量更新
        for (Map.Entry<String, List<BsDeviceData>> entry : deviceGroupMap.entrySet()) {
            String deviceCode = entry.getKey();
            List<BsDeviceData> deviceDataList = entry.getValue();

            if (deviceCode == null || deviceCode.isEmpty() || deviceDataList.isEmpty()) {
                continue;
            }

            // 构建批量更新SQL
            StringBuilder sqlBuilder = new StringBuilder();

            // TDEngine支持使用多个UPDATE语句进行批量操作
            for (BsDeviceData data : deviceDataList) {
                if (data.getId() == null || data.getDeviceCode() == null) {
                    log.warn("跳过无效设备数据：ID或设备编码为空");
                    continue;
                }

                sqlBuilder.append(String.format("UPDATE device_data_%s SET ",
                        TDengineBizJdbcUtil.escapeString(deviceCode)));

                // 构建SET子句
                List<String> setClauses = new ArrayList<>();

                if (data.getValue() != null) {
                    setClauses.add(String.format("data_value = '%s'",
                            TDengineBizJdbcUtil.escapeString(data.getValue())));
                }

                if (data.getOriginValue() != null) {
                    setClauses.add(String.format("origin_value = '%s'",
                            TDengineBizJdbcUtil.escapeString(data.getOriginValue())));
                }

                if (data.getBatchNo() != null) {
                    setClauses.add(String.format("batch_no = '%s'",
                            TDengineBizJdbcUtil.escapeString(data.getBatchNo())));
                }

                if (data.getLoadDate() != null) {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                    String formattedDate = sdf.format(data.getLoadDate());
                    setClauses.add(String.format("load_date = '%s'", formattedDate));
                }

                // 如果没有需要更新的字段，则跳过
                if (setClauses.isEmpty()) {
                    continue;
                }

                // 拼接SET子句
                sqlBuilder.append(String.join(", ", setClauses));

                // 添加WHERE条件
                sqlBuilder.append(" WHERE _id = ").append(data.getId()).append(";");
            }

            // 执行批量更新
            String sql = sqlBuilder.toString();
            if (!sql.isEmpty()) {
                boolean result = tdengineJdbcUtil.executeDirectSql(sql);
                if (result) {
                    totalUpdated += deviceDataList.size();
                }
            }
        }

        return totalUpdated;
    }

    /**
     * 批量删除设备上报数据
     *
     * @param ids 需要删除的设备上报数据主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceDataByIds(Long[] ids) {
        return tdengineJdbcUtil.deleteDeviceDataByIds(ids);
    }

    /**
     * 删除设备上报数据信息
     *
     * @param id 设备上报数据主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceDataById(Long id) {
        return tdengineJdbcUtil.deleteDeviceDataById(id) ? 1 : 0;
    }

    /**
     * 删除指定日期之前的数据
     *
     * @param date 日期
     * @return 结果
     */
    @Override
    public int deleteDataBefore(Date date) {
        return tdengineJdbcUtil.deleteDataBefore(date) ? 1 : 0;
    }

    /**
     * 查询设备最后一个批次的数据并转换为PropertyHistory格式
     *
     * @param deviceId 设备ID
     * @return PropertyHistory格式的数据列表
     */
    public List<PropertyHistory> getLastBatchDataAsPropertyHistory(Long deviceId) {
        if (deviceId == null) {
            log.warn("设备ID为空，无法查询最后批次数据");
            return Collections.emptyList();
        }

        try {
            // 1. 获取设备信息
            BsDevice device = deviceService.selectBsDeviceById(deviceId);
            if (device == null) {
                log.warn("设备{}不存在", deviceId);
                return Collections.emptyList();
            }

            // 2. 获取硬件信息
            BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
            if (hardware == null) {
                log.warn("设备{}关联的硬件不存在", deviceId);
                return Collections.emptyList();
            }

            // 3. 获取硬件属性列表
            List<BsHardwareProperty> propertyList = hardware.getBsHardwarePropertyList();
            if (propertyList == null || propertyList.isEmpty()) {
                log.warn("硬件{}没有配置属性", hardware.getId());
                return Collections.emptyList();
            }

            // 4. 查询最后批次的原始数据
            List<BsDeviceData> lastBatchData = tdengineJdbcUtil.queryLastBatchDataByDeviceId(deviceId);

            if (lastBatchData.isEmpty()) {
                log.warn("设备{}没有找到最后批次数据", deviceId);
                // 返回空数据的属性结构
                return propertyList.stream()
                        .map(hardwareProperty -> {
                            PropertyHistory propertyHistory = new PropertyHistory(hardwareProperty);
                            propertyHistory.setLoadDate(new Date());
                            propertyHistory.setHistory(Collections.emptyList());
                            return propertyHistory;
                        })
                        .collect(Collectors.toList());
            }

            // 5. 将数据按属性ID分组
            Map<Long, BsDeviceData> dataMap = lastBatchData.stream()
                    .collect(Collectors.toMap(
                            BsDeviceData::getPropertyId,
                            data -> data,
                            (existing, replacement) -> replacement // 如果有重复，使用最新的
                    ));

            // 6. 获取产品属性配置
            List<String> propertyCodes = propertyList.stream()
                    .map(BsHardwareProperty::getCode)
                    .collect(Collectors.toList());

            Map<String, BsProductProperty> productConfigMap = new HashMap<>();
            try {
                for (String code : propertyCodes) {
                    BsProductProperty config = productPropertyService.selectBsProductPropertyByCode(hardware.getProductId(), code);
                    if (config != null) {
                        productConfigMap.put(code, config);
                    }
                }
            } catch (Exception e) {
                log.warn("获取产品属性配置失败: {}", e.getMessage());
            }

            // 7. 转换为PropertyHistory格式
            List<PropertyHistory> propertyHistoryList = propertyList.stream()
                    .map(hardwareProperty -> {
                        PropertyHistory propertyHistory = new PropertyHistory(hardwareProperty);

                        // 设置产品属性配置
                        BsProductProperty config = productConfigMap.get(hardwareProperty.getCode());
                        propertyHistory.setConfig(config);

                        // 设置采集到的数据
                        BsDeviceData deviceData = dataMap.get(hardwareProperty.getId());
                        if (deviceData != null) {
                            propertyHistory.setLoadDate(deviceData.getLoadDate());
                            propertyHistory.setHistory(ImmutableList.of(deviceData));
                        } else {
                            // 没有该属性的数据
                            propertyHistory.setLoadDate(new Date());
                            propertyHistory.setHistory(Collections.emptyList());
                        }

                        return propertyHistory;
                    })
                    .collect(Collectors.toList());

            log.info("设备{}最后批次数据转换完成，共{}条PropertyHistory记录", deviceId, propertyHistoryList.size());
            return propertyHistoryList;

        } catch (Exception e) {
            log.error("查询设备{}最后批次数据失败", deviceId, e);
            return Collections.emptyList();
        }
    }

    /**
     * 获取设备所有属性的历史数据
     *
     * @param deviceId 设备ID
     * @return 设备所有属性的历史数据
     */
    @Override
    public List<PropertyHistory> getTotalPropertyHistory(Long deviceId) {
        return Optional.ofNullable(deviceId)
                .map(deviceService::selectBsDeviceById)
                .map(device -> {
                    BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
                    if (hardware == null || hardware.getBsHardwarePropertyList() == null) {
                        return Collections.<PropertyHistory>emptyList();
                    }

                    List<BsHardwareProperty> propertyList = hardware.getBsHardwarePropertyList();

                    // 优化1: 批量查询产品属性配置（一次查询）
                    List<String> propertyCodes = propertyList.stream()
                        .map(BsHardwareProperty::getCode)
                        .collect(Collectors.toList());
                    Map<String, BsProductProperty> configMap =
                        productPropertyService.batchSelectByProductIdAndCodes(hardware.getProductId(), propertyCodes);

                    // 优化2: 过滤出 isChart='1' 的属性（只查询需要图表展示的属性）
                    List<BsHardwareProperty> chartProperties = propertyList.stream()
                        .filter(property -> {
                            BsProductProperty config = configMap.get(property.getCode());
                            return config != null && "1".equals(config.getIsChart());
                        })
                        .collect(Collectors.toList());

                    log.info("设备{}共有{}个属性，其中{}个需要查询历史数据（isChart='1'）",
                        deviceId, propertyList.size(), chartProperties.size());

                    // 如果没有需要图表展示的属性，直接返回空列表
                    if (chartProperties.isEmpty()) {
                        log.warn("设备{}没有配置需要图表展示的属性", deviceId);
                        return Collections.<PropertyHistory>emptyList();
                    }

                    // 优化3: 批量查询TDengine历史数据（一次查询，只查询isChart='1'的属性）
                    Date endTime = new Date();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(endTime);
                    calendar.add(Calendar.DAY_OF_MONTH, -30);
                    Date startTime = calendar.getTime();

                    List<Long> chartPropertyIds = chartProperties.stream()
                        .map(BsHardwareProperty::getId)
                        .collect(Collectors.toList());

                    Map<Long, List<BsDeviceData>> historyMap =
                        tdengineJdbcUtil.batchGetPropertyHistoryWithTimeRange(
                            deviceId, chartPropertyIds, startTime, endTime, "1d");

                    // 组装结果（只返回isChart='1'的属性）
                    return chartProperties.stream()
                        .map(hardwareProperty -> {
                            PropertyHistory propertyHistory = new PropertyHistory(hardwareProperty);

                            // 从Map中获取配置（无需再次查询）
                            propertyHistory.setConfig(configMap.get(hardwareProperty.getCode()));

                            // 从Map中获取历史数据（无需再次查询）
                            List<BsDeviceData> history = historyMap.getOrDefault(
                                hardwareProperty.getId(),
                                Collections.emptyList()
                            );
                            propertyHistory.setHistory(history);

                            return propertyHistory;
                        })
                        .collect(Collectors.toList());
                })
                .orElse(Collections.emptyList());
    }

    @Override
    public List<PropertyHistory> getRealTimeData(Long deviceId) {
        return Optional.ofNullable(deviceId)
                .map(deviceService::selectBsDeviceById)
                .map(BsDevice::getHardwareId)
                .map(hardwareService::selectBsHardwareById)
                .map(hardware -> {
                    List<BsHardwareProperty> propertyList = hardware.getBsHardwarePropertyList();
                    if (propertyList == null || propertyList.isEmpty()) {
                        return Collections.<PropertyHistory>emptyList();
                    }
                    
                    // 批量查询所有属性的最新数据，避免N+1问题
                    Map<Long, BsDeviceData> latestDataMap = batchSelectLastPropertyData(deviceId, propertyList);
                    
                    // 批量查询产品属性配置，避免N+1问题
                    Map<String, BsProductProperty> productConfigMap = batchSelectProductPropertyConfig(hardware.getProductId(), propertyList);
                    
                    return StreamUtil.of(propertyList)
                            .map(hardwareProperty -> {
                                PropertyHistory propertyHistory = new PropertyHistory(hardwareProperty);
                                
                                // 从批量查询结果中获取配置
                                BsProductProperty config = productConfigMap.get(hardwareProperty.getCode());
                                propertyHistory.setConfig(config);
                                
                                // 从批量查询结果中获取最新数据
                                BsDeviceData deviceData = latestDataMap.get(hardwareProperty.getId());
                                if (deviceData != null) {
                                    propertyHistory.setLoadDate(deviceData.getLoadDate());
                                    propertyHistory.setHistory(ImmutableList.of(deviceData));
                                }
                                
                                return propertyHistory;
                            }).collect(Collectors.toList());
                })
                .orElse(Collections.emptyList());
    }

    /**
     * 批量查询设备所有属性的最新数据
     * 
     * @param deviceId 设备ID
     * @param propertyList 属性列表
     * @return 属性ID -> 最新数据的映射
     */
    private Map<Long, BsDeviceData> batchSelectLastPropertyData(Long deviceId, List<BsHardwareProperty> propertyList) {
        if (propertyList == null || propertyList.isEmpty()) {
            return Collections.emptyMap();
        }
        
        List<Long> propertyIds = propertyList.stream()
                .map(BsHardwareProperty::getId)
                .collect(Collectors.toList());
        
        // 使用TDengine的窗口函数优化查询，一次性获取所有属性的最新数据
        String sql = String.format(
            "SELECT " +
            "  property_id, " +
            "  LAST_ROW(gateway_id) AS gateway_id, " +
            "  LAST_ROW(gateway_code) AS gateway_code, " +
            "  LAST_ROW(gateway_name) AS gateway_name, " +
            "  LAST_ROW(device_id) AS device_id, " +
            "  LAST_ROW(device_code) AS device_code, " +
            "  LAST_ROW(device_name) AS device_name, " +
            "  LAST_ROW(hardware_id) AS hardware_id, " +
            "  LAST_ROW(hardware_code) AS hardware_code, " +
            "  LAST_ROW(hardware_name) AS hardware_name, " +
            "  LAST_ROW(property_code) AS property_code, " +
            "  LAST_ROW(property_name) AS property_name, " +
            "  LAST_ROW(property_unit) AS property_unit, " +
            "  LAST_ROW(data_value) AS data_value, " +
            "  LAST_ROW(origin_value) AS origin_value, " +
            "  LAST_ROW(batch_no) AS batch_no, " +
            "  LAST_ROW(load_date) AS load_date " +
            "FROM iot_data.device_data " +
            "WHERE device_id = %d AND property_id IN (%s) " +
            "GROUP BY property_id", 
            deviceId, 
            propertyIds.stream().map(String::valueOf).collect(Collectors.joining(","))
        );
        
        log.debug("批量查询设备{}的实时数据，属性数量: {}", deviceId, propertyIds.size());
        
        return tdengineJdbcUtil.executeQuery(sql, rs -> {
            Map<Long, BsDeviceData> resultMap = new HashMap<>();
            while (rs.next()) {
                BsDeviceData data = new BsDeviceData();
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
                
                resultMap.put(data.getPropertyId(), data);
            }
            return resultMap;
        });
    }
    
    /**
     * 批量查询产品属性配置
     * 
     * @param productId 产品ID
     * @param propertyList 属性列表
     * @return 属性代码 -> 配置对象的映射
     */
    private Map<String, BsProductProperty> batchSelectProductPropertyConfig(Long productId, List<BsHardwareProperty> propertyList) {
        if (propertyList == null || propertyList.isEmpty()) {
            return Collections.emptyMap();
        }
        
        List<String> propertyCodes = propertyList.stream()
                .map(BsHardwareProperty::getCode)
                .collect(Collectors.toList());
        
        // 批量查询产品属性配置
        return productPropertyService.batchSelectByProductIdAndCodes(productId, propertyCodes);
    }

    /**
     * 获取指定时间范围内的设备属性历史数据，根据时间范围自动聚合
     *
     * @param deviceId   设备ID
     * @param propertyId 属性ID
     * @param startTime  开始时间
     * @param endTime    结束时间
     * @param interval   聚合时间间隔，例如"1h"（小时）, "1d"（天）, "1n"（月）
     * @return 聚合后的设备属性历史数据
     */
    @Override
    public List<BsDeviceData> getPropertyHistoryWithTimeRange(Long deviceId, Long propertyId, Date startTime, Date endTime, String interval) {
        // 默认结束时间为当前时间
        if (endTime == null) {
            endTime = new Date();
        }

        // 默认开始时间为结束时间前30天
        if (startTime == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(endTime);
            calendar.add(Calendar.DAY_OF_MONTH, -30);
            startTime = calendar.getTime();
        }

        // 确保开始时间在结束时间之前
        if (startTime.after(endTime)) {
            Date temp = startTime;
            startTime = endTime;
            endTime = temp;
        }

        // 如果未指定聚合间隔，根据时间范围自动确定
        if (interval == null || interval.trim().isEmpty()) {
            // 计算时间范围天数
            long diffInMillies = endTime.getTime() - startTime.getTime();
            long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

            // 根据时间范围选择聚合粒度
            if (diffInDays <= 7) {
                // 一周内，按小时聚合
                interval = "1h";
            } else if (diffInDays <= 90) {
                // 三个月内，按天聚合
                interval = "1d";
            } else {
                // 超过三个月，按月聚合
                interval = "1n";
            }
        }
        log.info("查询设备{}属性{}的历史数据，时间范围：{} 至 {}，聚合粒度：{}", deviceId, propertyId, startTime, endTime, interval);
        return tdengineJdbcUtil.getPropertyHistoryWithTimeRange(deviceId, propertyId, startTime, endTime, interval);
    }

    /**
     * 确保子表存在（使用缓存优化）
     * 修复：去除重复的deviceCode，添加表名组件清理
     *
     * @param bsDeviceData 设备上报数据
     */
    private void ensureSubTableExists(BsDeviceData bsDeviceData) {
        // 获取表名和超级表名，使用清理后的组件确保表名符合TDengine规范
        String deviceCode = TDengineBizJdbcUtil.sanitizeTableNameComponent(bsDeviceData.getDeviceCode());
        String gatewayCode = TDengineBizJdbcUtil.sanitizeTableNameComponent(bsDeviceData.getGatewayCode());
        String hardwareCode = TDengineBizJdbcUtil.sanitizeTableNameComponent(bsDeviceData.getHardwareCode());
        String propertyCode = TDengineBizJdbcUtil.sanitizeTableNameComponent(bsDeviceData.getPropertyCode());

        String tableName = String.format("device_data_%s_%s_%s_%s", deviceCode, gatewayCode, hardwareCode, propertyCode);

        // 先检查缓存
        if (subTableCacheManager.isSubTableExists(tableName)) {
            return;
        }

        String superTableName = "device_data";

        log.debug("正在创建TDengine子表: {}", tableName);

        // 使用原始JDBC工具执行特殊语法SQL
        boolean result = tdengineRawJdbcUtil.createSubTable(
                tableName,
                superTableName,
                // 添加所有标签值
                bsDeviceData.getGatewayId(),
                bsDeviceData.getGatewayCode(),
                bsDeviceData.getGatewayName(),
                bsDeviceData.getDeviceId(),
                bsDeviceData.getDeviceCode(),
                bsDeviceData.getDeviceName(),
                bsDeviceData.getHardwareId(),
                bsDeviceData.getHardwareCode(),
                bsDeviceData.getHardwareName(),
                bsDeviceData.getPropertyId(),
                bsDeviceData.getPropertyCode(),
                bsDeviceData.getPropertyName(),
                bsDeviceData.getPropertyUnit()
        );

        if (!result) {
            log.error("创建TDengine子表失败: {}", tableName);
            throw new RuntimeException("创建TDengine子表失败");
        }

        // 添加到缓存
        subTableCacheManager.addSubTableToCache(tableName);
        log.debug("创建TDengine子表成功: {}", tableName);
    }

    public Double getPropertyDiff(String propertyName, List<Long> deviceIds, String timeStart, String timeEnd) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return 0.0;
        }

        // 先查询原始数据，然后在应用层过滤异常值
        String querySql =
                "SELECT \n" +
                "  device_id,\n" +
                "  load_date,\n" +
                "  CAST(data_value AS DOUBLE) AS data_value\n" +
                "FROM device_data\n" +
                "WHERE \n" +
                "  device_id IN (%s)\n" +
                "  AND data_value < 10000000\n" +
                "  AND data_value > 0\n" +
                "  AND property_name = '%s'\n" +
                "  AND load_date BETWEEN '%s' AND '%s'\n" +
                "ORDER BY device_id, load_date";

        String sql = String.format(querySql,
                deviceIds.stream().map(String::valueOf).collect(Collectors.joining(",")),
                propertyName,
                timeStart,
                timeEnd);

        log.debug("执行getPropertyDiff查询（应用层过滤异常数据）: {}", sql);

        // 查询数据并在应用层过滤
        return tdengineJdbcUtil.executeQuery(sql, rs -> {
            try {
                // 按设备分组存储数据
                Map<Long, List<DataPoint>> deviceDataMap = new LinkedHashMap<>();

                while (rs.next()) {
                    Long deviceId = rs.getLong("device_id");
                    String loadDate = rs.getString("load_date");
                    Double value = rs.getDouble("data_value");

                    deviceDataMap.computeIfAbsent(deviceId, k -> new ArrayList<>())
                            .add(new DataPoint(loadDate, value));
                }

                // 对每个设备的数据进行异常值过滤，然后计算差值
                double totalDiff = 0.0;
                for (Map.Entry<Long, List<DataPoint>> entry : deviceDataMap.entrySet()) {
                    List<DataPoint> dataPoints = entry.getValue();

                    // 过滤异常值
                    List<DataPoint> filteredData = filterAnomalies(dataPoints);

                    // 计算差值
                    if (!filteredData.isEmpty()) {
                        double max = filteredData.stream().mapToDouble(dp -> dp.value).max().orElse(0.0);
                        double min = filteredData.stream().mapToDouble(dp -> dp.value).min().orElse(0.0);
                        totalDiff += (max - min);
                    }
                }

                return totalDiff;
            } catch (SQLException e) {
                log.error("处理查询结果失败", e);
                return 0.0;
            }
        });
    }

    /**
     * 过滤异常数据点
     * 核心逻辑：使用多轮过滤策略,逐步识别并移除异常点
     *
     * 过滤策略:
     * 1. 第一轮: 识别明显的数量级异常点(与大部分数据相差2个数量级以上)
     * 2. 第二轮: 识别凹陷和凸起异常点
     * 3. 第三轮: 识别大幅偏离异常点
     *
     * @param dataPoints 原始数据点列表（已按时间排序）
     * @return 过滤后的数据点列表
     */
    private List<DataPoint> filterAnomalies(List<DataPoint> dataPoints) {
        if (dataPoints == null || dataPoints.size() <= 2) {
            // 数据点太少，无法判断异常，直接返回
            return dataPoints;
        }

        // 第一轮: 过滤数量级异常点
        List<DataPoint> round1 = filterMagnitudeAnomalies(dataPoints);

        // 第二轮: 过滤凹陷和凸起异常点
        List<DataPoint> round2 = filterConcaveConvexAnomalies(round1);

        // 第三轮: 过滤大幅偏离异常点
        List<DataPoint> round3 = filterDeviationAnomalies(round2);

        return round3;
    }

    /**
     * 第一轮过滤: 识别数量级异常点和离群点
     *
     * 策略: 使用四分位数(IQR)方法识别离群点
     * 1. 计算Q1(25%分位数)和Q3(75%分位数)
     * 2. 计算IQR = Q3 - Q1
     * 3. 过滤掉 < Q1 - 3*IQR 或 > Q3 + 3*IQR 的点
     * 4. 同时过滤数量级差异超过2的点
     *
     * @param dataPoints 原始数据点列表
     * @return 过滤后的数据点列表
     */
    private List<DataPoint> filterMagnitudeAnomalies(List<DataPoint> dataPoints) {
        if (dataPoints.size() <= 3) {
            return dataPoints;
        }

        // 计算排序后的数值列表
        List<Double> values = dataPoints.stream()
            .map(dp -> dp.value)
            .sorted()
            .collect(java.util.stream.Collectors.toList());

        int size = values.size();

        // 计算Q1(25%分位数)
        int q1Index = size / 4;
        double q1 = values.get(q1Index);

        // 计算Q3(75%分位数)
        int q3Index = size * 3 / 4;
        double q3 = values.get(q3Index);

        // 计算IQR(四分位距)
        double iqr = q3 - q1;

        // 计算中位数
        double median;
        if (size % 2 == 0) {
            median = (values.get(size / 2 - 1) + values.get(size / 2)) / 2.0;
        } else {
            median = values.get(size / 2);
        }

        // 计算离群点阈值(使用3倍IQR,更严格)
        double lowerBound = q1 - 3 * iqr;
        double upperBound = q3 + 3 * iqr;

        log.debug("异常点检测参数: Q1={}, Q3={}, IQR={}, median={}, lowerBound={}, upperBound={}",
            q1, q3, iqr, median, lowerBound, upperBound);

        // 过滤异常点
        List<DataPoint> filtered = new ArrayList<>();
        for (DataPoint dp : dataPoints) {
            boolean isOutlier = false;
            String reason = "";

            // 检查1: IQR离群点检测
            if (dp.value < lowerBound || dp.value > upperBound) {
                isOutlier = true;
                reason = "IQR离群";
            }

            // 检查2: 数量级差异检测
            if (!isOutlier) {
                double magnitudeDiff = Math.abs(
                    Math.log10(Math.max(Math.abs(dp.value), 1.0)) -
                    Math.log10(Math.max(Math.abs(median), 1.0))
                );

                if (magnitudeDiff > 2.0) {
                    isOutlier = true;
                    reason = "数量级差异";
                }
            }

            if (!isOutlier) {
                // 不是异常点,保留
                filtered.add(dp);
            } else {
                // 是异常点,过滤
                log.debug("过滤{}异常点: time={}, value={}, Q1={}, Q3={}, median={}",
                    reason, dp.time, dp.value, q1, q3, median);
            }
        }

        return filtered;
    }

    /**
     * 第二轮过滤: 识别凹陷和凸起异常点
     *
     * @param dataPoints 第一轮过滤后的数据点列表
     * @return 过滤后的数据点列表
     */
    private List<DataPoint> filterConcaveConvexAnomalies(List<DataPoint> dataPoints) {
        if (dataPoints.size() <= 2) {
            return dataPoints;
        }

        List<DataPoint> filtered = new ArrayList<>();

        for (int i = 0; i < dataPoints.size(); i++) {
            DataPoint current = dataPoints.get(i);

            // 边界点直接保留
            if (i == 0 || i == dataPoints.size() - 1) {
                filtered.add(current);
                continue;
            }

            DataPoint prev = dataPoints.get(i - 1);
            DataPoint next = dataPoints.get(i + 1);

            // 检查是否是异常点
            boolean isConcave = current.value < prev.value && current.value < next.value;  // 凹陷
            boolean isConvex = current.value > prev.value && current.value > next.value;   // 凸起

            if (!isConcave && !isConvex) {
                // 不是异常点，保留
                filtered.add(current);
            } else {
                // 是异常点，过滤掉
                String type = isConcave ? "凹陷" : "凸起";
                log.debug("过滤{}异常点: time={}, value={}, prev={}, next={}",
                    type, current.time, current.value, prev.value, next.value);
            }
        }

        return filtered;
    }

    /**
     * 第三轮过滤: 识别大幅偏离异常点
     *
     * @param dataPoints 第二轮过滤后的数据点列表
     * @return 过滤后的数据点列表
     */
    private List<DataPoint> filterDeviationAnomalies(List<DataPoint> dataPoints) {
        if (dataPoints.size() <= 2) {
            return dataPoints;
        }

        List<DataPoint> filtered = new ArrayList<>();

        for (int i = 0; i < dataPoints.size(); i++) {
            DataPoint current = dataPoints.get(i);

            // 边界点直接保留
            if (i == 0 || i == dataPoints.size() - 1) {
                filtered.add(current);
                continue;
            }

            DataPoint prev = dataPoints.get(i - 1);
            DataPoint next = dataPoints.get(i + 1);

            // 检查是否是大幅偏离的异常点
            boolean isLargeDeviation = isLargeDeviation(prev, current, next);

            if (!isLargeDeviation) {
                // 不是异常点，保留
                filtered.add(current);
            } else {
                // 是异常点，过滤掉
                log.debug("过滤大幅偏离异常点: time={}, value={}, prev={}, next={}",
                    current.time, current.value, prev.value, next.value);
            }
        }

        return filtered;
    }

    /**
     * 检查当前数据点是否大幅偏离正常趋势
     *
     * 判断逻辑:
     * 1. 计算前后值的平均值作为期望值
     * 2. 计算当前值与期望值的偏离比例
     * 3. 如果偏离比例超过阈值,且数值量级差异大,则认为是异常
     *
     * 特殊处理:
     * - 对于单调递增序列,如果当前值远小于前后值,认为是异常
     * - 对于单调递减序列,如果当前值远大于前后值,认为是异常
     *
     * @param prev 前一个数据点
     * @param current 当前数据点
     * @param next 后一个数据点
     * @return true-是大幅偏离的异常点, false-正常点
     */
    private boolean isLargeDeviation(DataPoint prev, DataPoint current, DataPoint next) {
        // 计算前后值的平均值作为期望值
        double expectedValue = (prev.value + next.value) / 2.0;

        // 计算前后值的差值,判断趋势
        double prevNextDiff = Math.abs(next.value - prev.value);

        // 如果前后值差异很小(接近稳定),使用绝对差值判断
        if (prevNextDiff < 10) {
            // 稳定序列,允许小幅波动
            double deviation = Math.abs(current.value - expectedValue);
            return deviation > 100; // 绝对偏离超过100认为异常
        }

        // 计算当前值与期望值的偏离比例
        double deviationRatio = Math.abs(current.value - expectedValue) / Math.max(Math.abs(expectedValue), 1.0);

        // 偏离比例阈值: 50%
        double DEVIATION_THRESHOLD = 0.5;

        if (deviationRatio > DEVIATION_THRESHOLD) {
            // 进一步检查: 数值量级是否差异巨大
            // 如果当前值的数量级与期望值相差超过2个数量级,认为是异常
            double magnitudeDiff = Math.abs(Math.log10(Math.max(Math.abs(current.value), 1.0)) -
                                           Math.log10(Math.max(Math.abs(expectedValue), 1.0)));

            if (magnitudeDiff > 2.0) {
                // 数量级差异超过2个(例如: 100000 vs 100)
                return true;
            }

            // 检查是否打破单调性趋势
            // 如果前后值都很大(>10000),当前值却很小(<1000),认为是异常
            if (prev.value > 10000 && next.value > 10000 && current.value < 1000) {
                return true;
            }

            // 如果前后值都很小(<1000),当前值却很大(>10000),认为是异常
            if (prev.value < 1000 && next.value < 1000 && current.value > 10000) {
                return true;
            }

            // 检查单调递增序列中的异常下降
            // 如果前后值都在递增,当前值却大幅下降
            if (next.value >= prev.value) {
                // 单调递增或稳定序列
                if (current.value < prev.value * 0.5) {
                    // 当前值小于前值的50%,认为是异常下降
                    return true;
                }
            }

            // 检查单调递减序列中的异常上升
            // 如果前后值都在递减,当前值却大幅上升
            if (next.value <= prev.value) {
                // 单调递减或稳定序列
                if (current.value > prev.value * 1.5) {
                    // 当前值大于前值的150%,认为是异常上升
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * 数据点内部类
     */
    private static class DataPoint {
        String time;
        Double value;

        DataPoint(String time, Double value) {
            this.time = time;
            this.value = value;
        }
    }

    /**
     * 设备数据点集合类
     */
    private class DeviceDataPoints {
        Long deviceId;
        String deviceName;
        List<DataPoint> dataPoints = new ArrayList<>();
        List<DataPoint> filteredDataPoints = new ArrayList<>();

        DeviceDataPoints(Long deviceId, String deviceName) {
            this.deviceId = deviceId;
            this.deviceName = deviceName;
        }

        void addDataPoint(String time, Double value) {
            dataPoints.add(new DataPoint(time, value));
        }

        void filterAnomalies() {
            filteredDataPoints = TDEngineDeviceDataServiceImpl.this.filterAnomalies(dataPoints);
        }

        List<DataPoint> getFilteredDataPoints() {
            return filteredDataPoints;
        }
    }

    /**
     * 按时间窗口分组数据点
     *
     * @param dataPoints 数据点列表
     * @param groupOption 分组选项（minute15/hour/day/month）
     * @return 按时间窗口分组的数据点
     */
    private Map<String, List<DataPoint>> groupByTimeWindow(List<DataPoint> dataPoints, String groupOption) {
        Map<String, List<DataPoint>> groups = new LinkedHashMap<>();
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

        for (DataPoint dp : dataPoints) {
            try {
                Date date = inputFormat.parse(dp.time);
                String timeWindow = formatTimeWindow(date, groupOption);
                groups.computeIfAbsent(timeWindow, k -> new ArrayList<>()).add(dp);
            } catch (Exception e) {
                log.warn("解析时间失败: {}", dp.time, e);
            }
        }

        return groups;
    }

    /**
     * 根据分组选项格式化时间窗口
     * 对于15分钟分组，将分钟对齐到0、15、30、45
     *
     * @param date 日期
     * @param groupOption 分组选项
     * @return 格式化后的时间窗口字符串
     */
    private String formatTimeWindow(Date date, String groupOption) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);

        switch (groupOption.toLowerCase()) {
            case "minute15":
                // 将分钟对齐到15分钟边界（0、15、30、45）
                int minute = cal.get(Calendar.MINUTE);
                int alignedMinute = (minute / 15) * 15;
                cal.set(Calendar.MINUTE, alignedMinute);
                cal.set(Calendar.SECOND, 0);
                cal.set(Calendar.MILLISECOND, 0);
                return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(cal.getTime());
            case "hour":
                return new SimpleDateFormat("yyyy-MM-dd HH:00").format(date);
            case "day":
                return new SimpleDateFormat("yyyy-MM-dd").format(date);
            case "month":
                return new SimpleDateFormat("yyyy-MM-dd").format(date);
            default:
                return new SimpleDateFormat("yyyy-MM-dd").format(date);
        }
    }

    /**
     * 根据分组选项获取TDEngine的INTERVAL参数
     *
     * @param groupOption 分组选项（minute15/hour/day/month）
     * @return TDEngine INTERVAL参数字符串
     */
    private String getIntervalByGroupOption(String groupOption) {
        switch (groupOption.toLowerCase()) {
            case "minute15":
                return "15m";
            case "hour":
                return "1h";
            case "day":
                return "1d";
            case "month":
                return "1n";
            default:
                return "1d";
        }
    }

    public Double getPropertyAvg(String propertyName, List<Long> deviceIds, String timeStart, String timeEnd, double top, double bottom) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return 0.0;
        }
        String waterUseSql =
                "  SELECT \n" +
                        "    AVG(CAST(data_value AS DOUBLE)) AS property_avg\n" +
                        "  FROM device_data\n" +
                        "  WHERE \n" +
                        "    device_id IN (%s)  \n" +
                        "    and data_value <= " + top + "\n" +
                        "    and data_value >= " + bottom + "\n" +
                        "    AND property_name = '%s'" +
                        "    AND load_date BETWEEN '%s' AND '%s'  \n";
        String sql = String.format(waterUseSql, deviceIds.stream().map(String::valueOf).collect(Collectors.joining(",")), propertyName, timeStart, timeEnd);

        // 使用新的查询方法，确保资源正确关闭
        return tdengineJdbcUtil.queryForDouble(sql, "property_avg");
    }


    public Double getPropertyAvg(String propertyName, List<Long> deviceIds, String timeStart, String timeEnd) {
        return getPropertyAvg(propertyName, deviceIds, timeStart, timeEnd, 10000000, -10000000);
    }

    public Map<String, Map<String, Double>> getEnergyCostTrend(List<Long> deviceIds) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return new HashMap<>();
        }
        String waterUseSql = "SELECT \n" +
                "    _wstart AS day_time,\n" +
                "    AVG(CASE WHEN property_name = '压力露点' THEN CAST(data_value AS DOUBLE) END) AS pressure_dew_point_avg,\n" +
                "    MAX(CASE WHEN property_name = '总用水量' THEN CAST(data_value AS DOUBLE) END) - \n" +
                "    MIN(CASE WHEN property_name = '总用水量' THEN CAST(data_value AS DOUBLE) END) AS water_usage_diff,\n" +
                "    MAX(CASE WHEN property_name = '当前总有功电能' THEN CAST(data_value AS DOUBLE) END) - \n" +
                "    MIN(CASE WHEN property_name = '当前总有功电能' THEN CAST(data_value AS DOUBLE) END) AS power_energy_diff,\n" +
                "    MAX(CASE WHEN property_name = '累积流量' THEN CAST(data_value AS DOUBLE) END) - \n" +
                "    MIN(CASE WHEN property_name = '累积流量' THEN CAST(data_value AS DOUBLE) END) AS gas_energy_diff\n" +
                "FROM device_data\n" +
                "WHERE \n" +
                "    load_date BETWEEN NOW - 7d AND NOW\n" +
                "    AND device_id in (%s)\n" +
                "    AND property_name IN ('压力露点', '总用水量', '当前总有功电能','累积流量')\n" +
                "INTERVAL(1d) ";
        String sql = String.format(waterUseSql, deviceIds.stream().map(String::valueOf).collect(Collectors.joining(",")));
        
        // 使用新的查询方法，确保资源正确关闭
        return tdengineJdbcUtil.executeQuery(sql, rs -> {
            Map<String, Map<String, Double>> result = new HashMap<>();
            while (rs.next()) {
                Map<String, Double> data = new HashMap<>();
                data.put("dewPoint", Optional.ofNullable(rs.getString("pressure_dew_point_avg")).map(Double::parseDouble).orElse(0.0));
                data.put("waterUse", Optional.ofNullable(rs.getString("water_usage_diff")).map(Double::parseDouble).orElse(0.0));
                data.put("electricityUse", Optional.ofNullable(rs.getString("power_energy_diff")).map(Double::parseDouble).orElse(0.0));
                data.put("gasUse", Optional.ofNullable(rs.getString("gas_energy_diff")).map(Double::parseDouble).orElse(0.0));
                String dayTime = rs.getString("day_time");
                result.put(dayTime.split(" ")[0], data);
            }
            return result;
        });
    }

    public Map<String, Double> getAirCompressPointData(List<Long> deviceIds) {
        String querySql = "SELECT \n" +
                "  device_id,\n" +
                "  AVG(CAST(data_value AS DOUBLE)) AS avg_value\n" +
                "FROM device_data\n" +
                "WHERE \n" +
                "  property_name = '压力露点'\n" +
                "  device_id in " + deviceIds.stream().map(String::valueOf).collect(Collectors.joining(",", "(", ")")) + "\n" +
                "  AND load_date >= NOW() - 1d \n" +
                "  AND load_date < NOW() + 1d\n" +
                "GROUP BY device_id";
        
        // 使用新的查询方法，确保资源正确关闭
        return tdengineJdbcUtil.queryForDoubleMap(querySql, "device_id", "avg_value");
    }

    /**
     * 获取按设备分组的属性差值数据（根据时间分组）
     *
     * @param propertyName 属性名称
     * @param deviceIds    设备ID列表
     * @param startDate    开始时间
     * @param endDate      结束时间
     * @param groupOption  时间分组选项：hour、day、month
     * @return 按时间和设备分组的数据列表
     */
    public List<Map<String, Object>> getPropertyDiffByDevice(String propertyName, List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return Collections.emptyList();
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String startTimeStr = sdf.format(startDate);
        String endTimeStr = sdf.format(endDate);

        // 先查询原始数据，然后在应用层过滤异常值后再进行时间窗口聚合
        String querySql = String.format(
                "SELECT \n" +
                        "  device_id,\n" +
                        "  device_name,\n" +
                        "  load_date,\n" +
                        "  CAST(data_value AS DOUBLE) AS data_value\n" +
                        "FROM device_data\n" +
                        "WHERE \n" +
                        "  device_id IN (%s)\n" +
                        "  AND property_name = '%s'\n" +
                        "  AND load_date >= '%s' AND load_date <= '%s'\n" +
                        "ORDER BY device_id, load_date",
                deviceIds.stream().map(String::valueOf).collect(Collectors.joining(",")),
                propertyName,
                startTimeStr,
                endTimeStr
        );

        log.debug("执行getPropertyDiffByDevice查询（应用层过滤异常数据）: {}", querySql);

        // 查询原始数据并在应用层处理
        return tdengineJdbcUtil.executeQuery(querySql, rs -> {
            try {
                // 按设备分组存储数据点
                Map<Long, DeviceDataPoints> deviceDataMap = new LinkedHashMap<>();

                while (rs.next()) {
                    Long deviceId = rs.getLong("device_id");
                    String deviceName = rs.getString("device_name");
                    String loadDate = rs.getString("load_date");
                    Double value = rs.getDouble("data_value");

                    DeviceDataPoints deviceData = deviceDataMap.computeIfAbsent(deviceId,
                            k -> new DeviceDataPoints(deviceId, deviceName));
                    deviceData.addDataPoint(loadDate, value);
                }

                // 对每个设备的数据进行异常值过滤
                for (DeviceDataPoints deviceData : deviceDataMap.values()) {
                    deviceData.filterAnomalies();
                }

                // 按时间窗口分组并计算差值
                Map<String, List<Map<String, Object>>> timeGroupMap = new LinkedHashMap<>();

                for (DeviceDataPoints deviceData : deviceDataMap.values()) {
                    // 按时间窗口分组数据点
                    Map<String, List<DataPoint>> timeWindowGroups = groupByTimeWindow(
                            deviceData.getFilteredDataPoints(), groupOption);

                    // 计算每个时间窗口的差值
                    for (Map.Entry<String, List<DataPoint>> entry : timeWindowGroups.entrySet()) {
                        String timeWindow = entry.getKey();
                        List<DataPoint> points = entry.getValue();

                        if (!points.isEmpty()) {
                            double max = points.stream().mapToDouble(dp -> dp.value).max().orElse(0.0);
                            double min = points.stream().mapToDouble(dp -> dp.value).min().orElse(0.0);
                            double diffValue = max - min;

                            // 构建设备数据
                            Map<String, Object> deviceDataMap2 = new HashMap<>();
                            deviceDataMap2.put("deviceId", String.valueOf(deviceData.deviceId));
                            deviceDataMap2.put("deviceName", deviceData.deviceName);
                            deviceDataMap2.put("value", diffValue);

                            // 按时间分组
                            timeGroupMap.computeIfAbsent(timeWindow, k -> new ArrayList<>()).add(deviceDataMap2);
                        }
                    }
                }

                // 转换为最终格式
                List<Map<String, Object>> result = new ArrayList<>();
                for (Map.Entry<String, List<Map<String, Object>>> entry : timeGroupMap.entrySet()) {
                    Map<String, Object> timeData = new HashMap<>();
                    timeData.put("time", entry.getKey());
                    timeData.put("data", entry.getValue());
                    result.add(timeData);
                }

                return result;
            } catch (SQLException e) {
                log.error("处理查询结果失败", e);
                return new ArrayList<>();
            }
        });
    }

    /**
     * 根据groupOption格式化时间
     *
     * @param timeWindow  时间窗口字符串
     * @param groupOption 分组选项（minute15/hour/day/month）
     * @return 格式化后的时间字符串
     */
    private String formatTimeByOption(String timeWindow, String groupOption) {
        try {
            // TDEngine的_wstart格式通常是 "2024-01-01 00:00:00.000"
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            Date date = inputFormat.parse(timeWindow);

            SimpleDateFormat outputFormat;
            switch (groupOption.toLowerCase()) {
                case "minute15":
                    outputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    break;
                case "hour":
                    outputFormat = new SimpleDateFormat("MM-dd-HH");
                    break;
                case "day":
                    outputFormat = new SimpleDateFormat("yyyy-MM-dd");
                    break;
                case "month":
                    outputFormat = new SimpleDateFormat("yyyy-MM");
                    break;
                default:
                    outputFormat = new SimpleDateFormat("yyyy-MM-dd");
                    break;
            }
            return outputFormat.format(date);
        } catch (Exception e) {
            log.error("时间格式化失败: {}", timeWindow, e);
            return timeWindow.split(" ")[0]; // fallback to date part
        }
    }

    /**
     * 获取按设备分组的属性平均值数据（根据时间分组）
     *
     * @param propertyName 属性名称
     * @param deviceIds    设备ID列表
     * @param startDate    开始时间
     * @param endDate      结束时间
     * @param groupOption  时间分组选项：minute15、hour、day、month
     * @return 按时间和设备分组的数据列表
     */
    public List<Map<String, Object>> getPropertyAvgByDevice(String propertyName, List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return Collections.emptyList();
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String startTimeStr = sdf.format(startDate);
        String endTimeStr = sdf.format(endDate);

        // 根据groupOption确定TDEngine的INTERVAL参数
        String intervalStr = getIntervalByGroupOption(groupOption);

        // 构建SQL查询，使用TDengine 3.0语法
        String sql = String.format(
                "SELECT \n" +
                        "  _wstart AS time_window,\n" +
                        "  device_id,\n" +
                        "  FIRST(device_name) AS device_name,\n" +
                        "  AVG(CAST(data_value AS DOUBLE)) AS avg_value\n" +
                        "FROM device_data\n" +
                        "WHERE \n" +
                        "  device_id IN (%s)\n" +
                        "  AND property_name = '%s'\n" +
                        "  AND load_date >= '%s' AND load_date <= '%s'\n" +
                        "PARTITION BY device_id\n" +
                        "INTERVAL(%s)\n" +
                        "ORDER BY _wstart ASC",
                deviceIds.stream().map(String::valueOf).collect(Collectors.joining(",")),
                propertyName,
                startTimeStr,
                endTimeStr,
                intervalStr
        );

        List<Map<String, Object>> result = new ArrayList<>();
        Map<String, List<Map<String, Object>>> timeGroupMap = new LinkedHashMap<>();

        // 使用新的executeQuery方法，确保资源正确关闭
        Map<String, List<Map<String, Object>>> queryResult = tdengineJdbcUtil.executeQuery(sql, rs -> {
            Map<String, List<Map<String, Object>>> tempTimeGroupMap = new LinkedHashMap<>();
            try {
                while (rs.next()) {
                    String timeWindow = rs.getString("time_window");
                    String deviceId = rs.getString("device_id");
                    String deviceName = rs.getString("device_name");
                    Double avgValue = rs.getDouble("avg_value");

                    // 格式化时间
                    String formattedTime = formatTimeByOption(timeWindow, groupOption);

                    // 构建设备数据
                    Map<String, Object> deviceData = new HashMap<>();
                    deviceData.put("deviceId", deviceId);
                    deviceData.put("deviceName", deviceName);
                    deviceData.put("value", avgValue);

                    // 按时间分组
                    tempTimeGroupMap.computeIfAbsent(formattedTime, k -> new ArrayList<>()).add(deviceData);
                }
            } catch (SQLException e) {
                log.error("处理查询结果失败", e);
            }
            return tempTimeGroupMap;
        });

        if (queryResult != null) {
            timeGroupMap = queryResult;
        }

        // 转换为最终格式
        for (Map.Entry<String, List<Map<String, Object>>> entry : timeGroupMap.entrySet()) {
            Map<String, Object> timeData = new HashMap<>();
            timeData.put("time", entry.getKey());
            timeData.put("data", entry.getValue());
            result.add(timeData);
        }

        return result;
    }

    /**
     * 获取属性平均值数据（重载方法：支持Date类型参数和groupOption）
     *
     * @param propertyName 属性名称
     * @param deviceIds    设备ID列表
     * @param startDate    开始时间
     * @param endDate      结束时间
     * @param groupOption  时间分组选项：minute15、hour、day、month
     * @return 按时间分组的属性平均值数据列表
     */
    public List<Map<String, Object>> getPropertyAvg(String propertyName, List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return Collections.emptyList();
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String startTimeStr = sdf.format(startDate);
        String endTimeStr = sdf.format(endDate);

        // 根据groupOption确定TDEngine的INTERVAL参数
        String intervalStr = getIntervalByGroupOption(groupOption);

        // 构建SQL查询，使用TDengine 3.0语法
        String sql = String.format(
                "SELECT \n" +
                        "  _wstart AS time_window,\n" +
                        "  AVG(CAST(data_value AS DOUBLE)) AS avg_value\n" +
                        "FROM device_data\n" +
                        "WHERE \n" +
                        "  device_id IN (%s)\n" +
                        "  AND property_name = '%s'\n" +
                        "  AND load_date >= '%s' AND load_date <= '%s'\n" +
                        "INTERVAL(%s)\n" +
                        "ORDER BY _wstart ASC",
                deviceIds.stream().map(String::valueOf).collect(Collectors.joining(",")),
                propertyName,
                startTimeStr,
                endTimeStr,
                intervalStr
        );

        List<Map<String, Object>> result = new ArrayList<>();

        try {
            ResultSet resultSet = tdengineJdbcUtil.executeQuerySql(sql);
            while (resultSet.next()) {
                String timeWindow = resultSet.getString("time_window");
                Double avgValue = resultSet.getDouble("avg_value");

                // 格式化时间
                String formattedTime = formatTimeByOption(timeWindow, groupOption);

                // 构建数据项
                Map<String, Object> timeData = new HashMap<>();
                timeData.put("time", formattedTime);
                timeData.put("value", avgValue);

                result.add(timeData);
            }
        } catch (SQLException e) {
            log.error("查询属性平均值数据失败", e);
            return Collections.emptyList();
        }

        return result;
    }

    /**
     * 获取属性差值数据（重载方法：支持Date类型参数和groupOption）
     *
     * @param propertyName 属性名称
     * @param deviceIds    设备ID列表
     * @param startDate    开始时间
     * @param endDate      结束时间
     * @param groupOption  时间分组选项：hour、day、month
     * @return 按时间分组的属性差值数据列表
     */
    public List<Map<String, Object>> getPropertyDiff(String propertyName, List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return Collections.emptyList();
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String startTimeStr = sdf.format(startDate);
        String endTimeStr = sdf.format(endDate);

        // 先查询原始数据，然后在应用层过滤异常值后再进行时间窗口聚合
        String querySql = String.format(
                "SELECT \n" +
                        "  device_id,\n" +
                        "  load_date,\n" +
                        "  CAST(data_value AS DOUBLE) AS data_value\n" +
                        "FROM device_data\n" +
                        "WHERE \n" +
                        "  device_id IN (%s)\n" +
                        "  AND property_name = '%s'\n" +
                        "  AND load_date >= '%s' AND load_date <= '%s'\n" +
                        "ORDER BY device_id, load_date",
                deviceIds.stream().map(String::valueOf).collect(Collectors.joining(",")),
                propertyName,
                startTimeStr,
                endTimeStr
        );

        log.debug("执行getPropertyDiff查询（应用层过滤异常数据）: {}", querySql);

        // 查询原始数据并在应用层处理
        return tdengineJdbcUtil.executeQuery(querySql, rs -> {
            try {
                // 收集所有数据点
                List<DataPoint> allDataPoints = new ArrayList<>();

                while (rs.next()) {
                    String loadDate = rs.getString("load_date");
                    Double value = rs.getDouble("data_value");
                    allDataPoints.add(new DataPoint(loadDate, value));
                }

                // 过滤异常值
                List<DataPoint> filteredData = filterAnomalies(allDataPoints);

                // 按时间窗口分组并计算差值
                Map<String, List<DataPoint>> timeWindowGroups = groupByTimeWindow(filteredData, groupOption);

                // 计算每个时间窗口的差值
                List<Map<String, Object>> result = new ArrayList<>();
                for (Map.Entry<String, List<DataPoint>> entry : timeWindowGroups.entrySet()) {
                    String timeWindow = entry.getKey();
                    List<DataPoint> points = entry.getValue();

                    if (!points.isEmpty()) {
                        double max = points.stream().mapToDouble(dp -> dp.value).max().orElse(0.0);
                        double min = points.stream().mapToDouble(dp -> dp.value).min().orElse(0.0);
                        double diffValue = max - min;

                        // 构建数据项
                        Map<String, Object> timeData = new HashMap<>();
                        timeData.put("time", timeWindow);
                        timeData.put("value", diffValue);

                        result.add(timeData);
                    }
                }

                return result;
            } catch (SQLException e) {
                log.error("处理查询结果失败", e);
                return Collections.emptyList();
            }
        });
    }

    /**
     * 获取指定日期的设备属性历史数据（按20分钟间隔采样）
     *
     * @param deviceId 设备ID
     * @param propertyId 属性ID
     * @param date 查询日期
     * @return 包含数据和统计信息的响应
     */
    @Override
    public PropertyHistoryResponse getPropertyHistoryByDate(Long deviceId, Long propertyId, Date date) {
        try {
            // 1. 构建当天的时间范围
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
            Date startTime = calendar.getTime();

            calendar.add(Calendar.DAY_OF_MONTH, 1);
            calendar.add(Calendar.MILLISECOND, -1);
            Date endTime = calendar.getTime();

            log.info("查询设备{}属性{}的历史数据，日期：{}，时间范围：{} 至 {}",
                     deviceId, propertyId, date, startTime, endTime);

            // 2. 查询当天的所有原始数据
            List<BsDeviceData> rawData = tdengineJdbcUtil.getPropertyHistoryWithTimeRange(
                    deviceId, propertyId, startTime, endTime, "1m"); // 按分钟聚合获取更精确的数据

            if (rawData == null || rawData.isEmpty()) {
                log.warn("设备{}属性{}在{}没有历史数据", deviceId, propertyId, date);
                return new PropertyHistoryResponse(Collections.emptyList(),
                        new PropertyHistoryResponse.Statistics(null, null, null, 0));
            }

            // 3. 按20分钟间隔采样数据
            List<PropertyHistoryResponse.PropertyHistoryData> sampledData = sampleDataBy20Minutes(rawData, date);

            // 4. 计算统计信息
            PropertyHistoryResponse.Statistics statistics = calculateStatistics(rawData);

            return new PropertyHistoryResponse(sampledData, statistics);

        } catch (Exception e) {
            log.error("获取设备{}属性{}在{}的历史数据失败", deviceId, propertyId, date, e);
            return new PropertyHistoryResponse(Collections.emptyList(),
                    new PropertyHistoryResponse.Statistics(null, null, null, 0));
        }
    }

    /**
     * 获取指定日期前7天的设备属性历史数据（按天采样）
     *
     * @param deviceId 设备ID
     * @param propertyId 属性ID
     * @param endDate 结束日期（包含该日期）
     * @return 包含数据和统计信息的响应
     */
    @Override
    public PropertyHistoryResponse getPropertyHistoryByWeek(Long deviceId, Long propertyId, Date endDate) {
        try {
            // 1. 构建7天的时间范围（包含结束日期）
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(endDate);
            calendar.set(Calendar.HOUR_OF_DAY, 23);
            calendar.set(Calendar.MINUTE, 59);
            calendar.set(Calendar.SECOND, 59);
            calendar.set(Calendar.MILLISECOND, 999);
            Date actualEndTime = calendar.getTime();

            // 开始时间为7天前的00:00:00
            calendar.add(Calendar.DAY_OF_MONTH, -6); // 包含结束日期，所以是-6天
            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
            Date startTime = calendar.getTime();

            log.info("查询设备{}属性{}的周历史数据，时间范围：{} 至 {}",
                     deviceId, propertyId, startTime, actualEndTime);

            // 2. 查询7天的所有原始数据，按天聚合
            List<BsDeviceData> rawData = tdengineJdbcUtil.getPropertyHistoryWithTimeRange(
                    deviceId, propertyId, startTime, actualEndTime, "1d"); // 按天聚合

            if (rawData == null || rawData.isEmpty()) {
                log.warn("设备{}属性{}在{}前7天没有历史数据", deviceId, propertyId, endDate);
                return new PropertyHistoryResponse(Collections.emptyList(),
                        new PropertyHistoryResponse.Statistics(null, null, null, 0));
            }

            // 3. 按天采样数据
            List<PropertyHistoryResponse.PropertyHistoryData> sampledData = sampleDataByDay(rawData, startTime, endDate);

            // 4. 计算统计信息
            PropertyHistoryResponse.Statistics statistics = calculateStatistics(rawData);

            return new PropertyHistoryResponse(sampledData, statistics);

        } catch (Exception e) {
            log.error("获取设备{}属性{}周历史数据失败", deviceId, propertyId, e);
            return new PropertyHistoryResponse(Collections.emptyList(),
                    new PropertyHistoryResponse.Statistics(null, null, null, 0));
        }
    }

    /**
     * 按20分钟间隔采样数据
     *
     * @param rawData 原始数据
     * @param date 查询日期
     * @return 采样后的数据
     */
    private List<PropertyHistoryResponse.PropertyHistoryData> sampleDataBy20Minutes(List<BsDeviceData> rawData, Date date) {
        List<PropertyHistoryResponse.PropertyHistoryData> sampledData = new ArrayList<>();

        // 创建20分钟间隔的时间点：00:00, 00:20, 00:40, 01:00, 01:20, 01:40, ...
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        // 将原始数据按时间排序
        rawData.sort(Comparator.comparing(BsDeviceData::getLoadDate));
        Date now = new Date();

        // 生成72个时间点（24小时 × 3个点/小时）
        for (int i = 0; i < 72; i++) {
            Date targetTime = calendar.getTime();
            if (targetTime.after(now)) { // 如果已经超过当前时间，则停止生成时间点
                break;
            }
            // 查找最接近目标时间的数据点
            BsDeviceData closestData = findClosestData(rawData, targetTime);

            if (closestData != null) {
                // 格式化时间为HH:mm
                String timeStr = String.format("%02d:%02d",
                        calendar.get(Calendar.HOUR_OF_DAY),
                        calendar.get(Calendar.MINUTE));

                // 格式化完整时间戳
                LocalDateTime localDateTime = targetTime.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
                String timestamp = localDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

                // 转换数值为BigDecimal
                BigDecimal value = null;
                if (closestData.getValue() != null) {
                    try {
                        value = new BigDecimal(closestData.getValue()).setScale(2, RoundingMode.HALF_UP);
                    } catch (NumberFormatException e) {
                        log.warn("数据值格式错误: {}", closestData.getValue());
                    }
                }

                sampledData.add(new PropertyHistoryResponse.PropertyHistoryData(timeStr, value, timestamp));
            }

            // 移动到下一个20分钟间隔
            calendar.add(Calendar.MINUTE, 20);
        }

        return sampledData;
    }

    /**
     * 查找最接近目标时间的数据点
     *
     * @param rawData 原始数据
     * @param targetTime 目标时间
     * @return 最接近的数据点
     */
    private BsDeviceData findClosestData(List<BsDeviceData> rawData, Date targetTime) {
        if (rawData.isEmpty()) {
            return null;
        }

        BsDeviceData closest = null;
        long minDiff = Long.MAX_VALUE;

        for (BsDeviceData data : rawData) {
            if (data.getLoadDate() != null) {
                long diff = Math.abs(data.getLoadDate().getTime() - targetTime.getTime());
                if (diff < minDiff) {
                    minDiff = diff;
                    closest = data;
                }
            }
        }

        return closest;
    }

    /**
     * 计算统计信息
     *
     * @param rawData 原始数据
     * @return 统计信息
     */
    private PropertyHistoryResponse.Statistics calculateStatistics(List<BsDeviceData> rawData) {
        if (rawData == null || rawData.isEmpty()) {
            return new PropertyHistoryResponse.Statistics(null, null, null, 0);
        }

        List<BigDecimal> values = new ArrayList<>();
        for (BsDeviceData data : rawData) {
            if (data.getValue() != null) {
                try {
                    BigDecimal value = new BigDecimal(data.getValue());
                    values.add(value);
                } catch (NumberFormatException e) {
                    log.warn("跳过无效数据值: {}", data.getValue());
                }
            }
        }

        if (values.isEmpty()) {
            return new PropertyHistoryResponse.Statistics(null, null, null, 0);
        }

        // 计算最大值、最小值
        BigDecimal max = values.stream().max(BigDecimal::compareTo).orElse(null);
        BigDecimal min = values.stream().min(BigDecimal::compareTo).orElse(null);

        // 计算平均值
        BigDecimal sum = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal average = sum.divide(new BigDecimal(values.size()), 2, RoundingMode.HALF_UP);

        return new PropertyHistoryResponse.Statistics(max, min, average, values.size());
    }

    /**
     * 按天采样数据
     *
     * @param rawData 原始数据（已按天聚合）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 采样后的数据
     */
    private List<PropertyHistoryResponse.PropertyHistoryData> sampleDataByDay(List<BsDeviceData> rawData, Date startDate, Date endDate) {
        List<PropertyHistoryResponse.PropertyHistoryData> sampledData = new ArrayList<>();

        // 创建7天的日期点
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startDate);

        // 将原始数据按日期分组
        Map<String, BsDeviceData> dataMap = new HashMap<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        for (BsDeviceData data : rawData) {
            if (data.getLoadDate() != null) {
                String dateKey = dateFormat.format(data.getLoadDate());
                dataMap.put(dateKey, data);
            }
        }

        // 生成7天的数据点
        for (int i = 0; i < 7; i++) {
            Date currentDate = calendar.getTime();
            String dateKey = dateFormat.format(currentDate);

            BsDeviceData data = dataMap.get(dateKey);

            if (data != null && data.getValue() != null) {
                try {
                    BigDecimal value = new BigDecimal(data.getValue());

                    // 格式化时间为 MM-dd 格式
                    SimpleDateFormat timeFormat = new SimpleDateFormat("MM-dd");
                    String timeStr = timeFormat.format(currentDate);

                    // 完整时间戳
                    SimpleDateFormat timestampFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    String timestamp = timestampFormat.format(currentDate);

                    sampledData.add(new PropertyHistoryResponse.PropertyHistoryData(timeStr, value, timestamp));
                } catch (NumberFormatException e) {
                    log.warn("跳过无效数据值: {}", data.getValue());
                    // 添加空数据点
                    SimpleDateFormat timeFormat = new SimpleDateFormat("MM-dd");
                    String timeStr = timeFormat.format(currentDate);
                    SimpleDateFormat timestampFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    String timestamp = timestampFormat.format(currentDate);
                    sampledData.add(new PropertyHistoryResponse.PropertyHistoryData(timeStr, null, timestamp));
                }
            } else {
                // 没有数据的日期，添加空数据点
                SimpleDateFormat timeFormat = new SimpleDateFormat("MM-dd");
                String timeStr = timeFormat.format(currentDate);
                SimpleDateFormat timestampFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String timestamp = timestampFormat.format(currentDate);
                sampledData.add(new PropertyHistoryResponse.PropertyHistoryData(timeStr, BigDecimal.ZERO, timestamp));
            }

            // 移动到下一天
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        return sampledData;
    }
}