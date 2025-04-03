package com.ruoyi.business.iot.service.impl;

import com.google.common.collect.ImmutableList;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.mapper.BsDeviceDataMapper;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.config.TableManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 设备上报数据Service业务层处理
 *
 * @author hongru
 * @date 2025-03-12
 */
@Service
public class BsDeviceDataServiceImpl implements IBsDeviceDataService {
    @Resource
    private BsDeviceDataMapper bsDeviceDataMapper;
    @Resource
    private TableManager tableManager;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource
    private IBsDeviceService deviceService;
    @Resource
    private IBsProductPropertyService productPropertyService;

    /**
     * 查询设备上报数据
     *
     * @param id 设备上报数据主键
     * @return 设备上报数据
     */
    @Override
    public BsDeviceData selectBsDeviceDataById(Long id) {
        return bsDeviceDataMapper.selectBsDeviceDataById(id);
    }

    /**
     * 查询设备上报数据列表
     *
     * @param bsDeviceData 设备上报数据
     * @return 设备上报数据
     */
    @Override
    public List<BsDeviceData> selectBsDeviceDataList(BsDeviceData bsDeviceData) {
        return bsDeviceDataMapper.selectBsDeviceDataList(bsDeviceData);
    }

    /**
     * 新增设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    @Override
    public int insertBsDeviceData(BsDeviceData bsDeviceData) {
//        tableManager.createDeviceDataTableIfNotExist(bsDeviceData.getDeviceCode());
        return bsDeviceDataMapper.insertBsDeviceData(bsDeviceData);
    }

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
        return bsDeviceDataMapper.updateBsDeviceData(bsDeviceData);
    }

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
        return bsDeviceDataMapper.deleteBsDeviceDataByIds(ids);
    }

    /**
     * 删除设备上报数据信息
     *
     * @param id 设备上报数据主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceDataById(Long id) {
        return bsDeviceDataMapper.deleteBsDeviceDataById(id);
    }

    @Override
    public List<PropertyHistory> getRealTimeData(Long deviceId) {
        Map<String, BsDeviceData> dataMap = Optional.ofNullable(deviceId)
                .map(bsDeviceDataMapper::getLastBatchNo)
                .map(batchNo -> {
                    BsDeviceData query = new BsDeviceData();
                    query.setBatchNo(batchNo);
                    return query;
                })
                .map(bsDeviceDataMapper::selectBsDeviceDataList)
                .orElse(Collections.emptyList())
                .stream().collect(Collectors.toMap(BsDeviceData::getPropertyCode, v -> v));
        return Optional.ofNullable(deviceId)
                .map(deviceService::selectBsDeviceById)
                .map(BsDevice::getHardwareId)
                .map(hardwareService::selectBsHardwareById)
                .map(BsHardware::getBsHardwarePropertyList)
                .orElse(Collections.emptyList())
                .stream()
                .map(PropertyHistory::new)
                .peek(property -> {
                    property.setConfig(productPropertyService.selectBsProductPropertyByCode(property.getCode()));
                    property.setHistory(ImmutableList.of(dataMap.get(property.getCode())));
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<BsDeviceData> getPropertyHistory(Long deviceId, Long propertyId) {
        return bsDeviceDataMapper.getPropertyHistory(deviceId, propertyId);
    }

    @Override
    public List<PropertyHistory> getTotalPropertyHistory(Long deviceId) {
        return Optional.of(deviceId)
                .map(deviceService::selectBsDeviceById)
                .map(BsDevice::getHardwareId)
                .map(hardwareService::selectBsHardwareById)
                .map(BsHardware::getBsHardwarePropertyList)
                .orElse(Collections.emptyList())
                .stream()
                .map(PropertyHistory::new)
                .peek(property -> property.setHistory(getPropertyHistory(deviceId, property.getId())))
                .collect(Collectors.toList());
    }
}
