package com.ruoyi.business.iot.service.impl;

import com.google.common.collect.ImmutableList;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.mapper.TDengineDeviceDataMapper;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StreamUtil;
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

    @Resource
    private TDengineDeviceDataMapper tdengineDeviceDataMapper;

    /**
     * 查询设备上报数据
     *
     * @param id 设备上报数据主键
     * @return 设备上报数据
     */
    @Override
    public BsDeviceData selectBsDeviceDataById(Long id) {
        return tdengineDeviceDataMapper.selectBsDeviceDataById(id);
    }

    /**
     * 查询设备上报数据列表
     *
     * @param bsDeviceData 设备上报数据
     * @return 设备上报数据
     */
    @Override
    public List<BsDeviceData> selectBsDeviceDataList(BsDeviceData bsDeviceData) {
        return tdengineDeviceDataMapper.selectBsDeviceDataList(bsDeviceData);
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
        return tdengineDeviceDataMapper.insertBsDeviceData(bsDeviceData);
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
        return tdengineDeviceDataMapper.updateBsDeviceData(bsDeviceData);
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
        return tdengineDeviceDataMapper.deleteBsDeviceDataByIds(ids);
    }

    /**
     * 删除设备上报数据信息
     *
     * @param id 设备上报数据主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceDataById(Long id) {
        return tdengineDeviceDataMapper.deleteBsDeviceDataById(id);
    }
    
    /**
     * 删除指定日期之前的数据
     *
     * @param date 日期
     * @return 结果
     */
    @Override
    public int deleteDataBefore(Date date) {
        return tdengineDeviceDataMapper.deleteDataBefore(date);
    }

    /**
     * 获取设备属性历史数据
     * 
     * @param deviceId 设备ID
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
        tdengineDeviceDataMapper.createSubTable(
                bsDeviceData.getDeviceId(), bsDeviceData.getDeviceCode(), 
                bsDeviceData.getDeviceName(), bsDeviceData.getGatewayId(), 
                bsDeviceData.getGatewayCode(), bsDeviceData.getGatewayName(), 
                bsDeviceData.getHardwareId(), bsDeviceData.getHardwareCode(), 
                bsDeviceData.getHardwareName(), bsDeviceData.getPropertyId(), 
                bsDeviceData.getPropertyCode(), bsDeviceData.getPropertyName(), 
                bsDeviceData.getPropertyUnit(), bsDeviceData.getBatchNo());
    }
} 