package com.ruoyi.business.iot.service.impl;

import com.google.common.collect.ImmutableList;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.mapper.TDengineDeviceDataMapper;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.business.iot.util.TDengineJdbcUtil;
import com.ruoyi.business.iot.util.TDengineRawJdbcUtil;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 设备上报数据服务实现类 - TDengine版本
 *
 * @author ruoyi
 */
@Service("tdengineDeviceDataService")
@DataSource(DataSourceType.TDENGINE)
public class TDengineDeviceDataServiceImpl implements IBsDeviceDataService {
    private static final Logger log = LoggerFactory.getLogger(TDengineDeviceDataServiceImpl.class);

    @Resource
    private TDengineDeviceDataMapper tdengineDeviceDataMapper;

    @Resource
    private TDengineJdbcUtil tdengineJdbcUtil;

    @Resource
    private TDengineRawJdbcUtil tdengineRawJdbcUtil;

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
                DateUtils.getNowDate(),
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
        return StreamUtil.of(bsDeviceDataList)
                .mapToInt(this::insertBsDeviceData)
                .sum();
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
        return StreamUtil.of(bsDeviceDataList)
                .mapToInt(this::updateBsDeviceData)
                .sum();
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
     * 获取设备属性历史数据
     *
     * @param deviceId   设备ID
     * @param propertyId 属性ID
     * @return 设备属性历史数据
     */
    @Override
    public List<BsDeviceData> getPropertyHistory(Long deviceId, Long propertyId) {
        return tdengineDeviceDataMapper.getPropertyHistory(deviceId, propertyId);
    }

    /**
     * 获取设备所有属性的历史数据
     *
     * @param deviceId 设备ID
     * @return 设备所有属性的历史数据
     */
    @Override
    public List<PropertyHistory> getTotalPropertyHistory(Long deviceId) {
        BsDeviceData queryParams = new BsDeviceData();
        queryParams.setDeviceId(deviceId);
        List<BsDeviceData> dataList = selectBsDeviceDataList(queryParams);

        // 按属性ID分组，为每个属性创建PropertyHistory对象
        return dataList.stream()
                .collect(Collectors.groupingBy(BsDeviceData::getPropertyId))
                .entrySet()
                .stream()
                .map(entry -> {
                    Long propertyId = entry.getKey();
                    List<BsDeviceData> propertyData = entry.getValue();

                    if (propertyData.isEmpty()) {
                        return null;
                    }

                    // 使用第一条数据创建一个虚拟的硬件属性对象
                    BsDeviceData firstData = propertyData.get(0);
                    BsHardwareProperty hardwareProperty = new BsHardwareProperty();
                    hardwareProperty.setId(firstData.getPropertyId());
                    hardwareProperty.setName(firstData.getPropertyName());
                    hardwareProperty.setUnit(firstData.getPropertyUnit());

                    PropertyHistory history = new PropertyHistory(hardwareProperty);
                    history.setHistory(propertyData);
                    return history;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public List<PropertyHistory> getRealTimeData(Long deviceId) {
        BsDeviceData queryParams = new BsDeviceData();
        queryParams.setDeviceId(deviceId);
        List<BsDeviceData> dataList = selectBsDeviceDataList(queryParams);

        // 按属性ID分组，获取每个属性的最新数据
        return dataList.stream()
                .collect(Collectors.groupingBy(BsDeviceData::getPropertyId))
                .values()
                .stream()
                .map(bsDeviceData -> {
                    BsDeviceData latestData = bsDeviceData.stream().min((d1, d2) -> d2.getLoadDate().compareTo(d1.getLoadDate()))
                            .orElse(null);

                    if (latestData == null) {
                        return null;
                    }

                    // 创建硬件属性对象
                    BsHardwareProperty hardwareProperty = new BsHardwareProperty();
                    hardwareProperty.setId(latestData.getPropertyId());
                    hardwareProperty.setName(latestData.getPropertyName());
                    hardwareProperty.setUnit(latestData.getPropertyUnit());

                    PropertyHistory history = new PropertyHistory(hardwareProperty);
                    // 添加最新数据到历史记录列表中
                    history.setHistory(ImmutableList.of(latestData));
                    return history;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    /**
     * 确保子表存在
     *
     * @param bsDeviceData 设备上报数据
     */
    private void ensureSubTableExists(BsDeviceData bsDeviceData) {
        // 获取表名和超级表名
        String tableName = "device_data_" + bsDeviceData.getDeviceCode();
        String superTableName = "device_data";
        
        log.info("正在创建TDengine子表: {}", tableName);
        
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
        
        log.info("创建TDengine子表成功: {}", tableName);
    }

    /**
     * 转义SQL字符串，防止SQL注入 - 已移至TDengineJdbcUtil
     */
    @Deprecated
    private String escapeString(String str) {
        return TDengineJdbcUtil.escapeString(str);
    }
} 