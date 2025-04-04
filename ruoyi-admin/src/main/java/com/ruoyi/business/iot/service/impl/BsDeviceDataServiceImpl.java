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
import com.ruoyi.business.iot.mapper.TDengineDeviceDataMapper;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.config.TableManager;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 设备上报数据Service业务层处理
 *
 * @author hongru
 * @date 2025-03-12
 */
@Service
@DataSource(DataSourceType.TDENGINE)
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
    @Resource(name = "tdengineDeviceDataService")
    private IBsDeviceDataService tdengineDeviceDataService;
    
    /**
     * 查询设备上报数据
     *
     * @param id 设备上报数据主键
     * @return 设备上报数据
     */
    @Override
    public BsDeviceData selectBsDeviceDataById(Long id) {
        return tdengineDeviceDataService.selectBsDeviceDataById(id);
    }

    /**
     * 查询设备上报数据列表
     *
     * @param bsDeviceData 设备上报数据
     * @return 设备上报数据
     */
    @Override
    public List<BsDeviceData> selectBsDeviceDataList(BsDeviceData bsDeviceData) {
        return tdengineDeviceDataService.selectBsDeviceDataList(bsDeviceData);
    }

    /**
     * 新增设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    @Override
    public int insertBsDeviceData(BsDeviceData bsDeviceData) {
        return tdengineDeviceDataService.insertBsDeviceData(bsDeviceData);
    }

    @Transactional
    @Override
    public int insertBsDeviceDataBatch(List<BsDeviceData> bsDeviceDataList) {
        return tdengineDeviceDataService.insertBsDeviceDataBatch(bsDeviceDataList);
    }

    /**
     * 修改设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    @Override
    public int updateBsDeviceData(BsDeviceData bsDeviceData) {
        return tdengineDeviceDataService.updateBsDeviceData(bsDeviceData);
    }

    @Transactional
    @Override
    public int updateBsDeviceDataBatch(List<BsDeviceData> bsDeviceDataList) {
        return tdengineDeviceDataService.updateBsDeviceDataBatch(bsDeviceDataList);
    }

    /**
     * 批量删除设备上报数据
     *
     * @param ids 需要删除的设备上报数据主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceDataByIds(Long[] ids) {
        return tdengineDeviceDataService.deleteBsDeviceDataByIds(ids);
    }

    /**
     * 删除设备上报数据信息
     *
     * @param id 设备上报数据主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceDataById(Long id) {
        return tdengineDeviceDataService.deleteBsDeviceDataById(id);
    }

    @Override
    public List<PropertyHistory> getRealTimeData(Long deviceId) {
        return tdengineDeviceDataService.getRealTimeData(deviceId);
    }

    @Override
    public List<BsDeviceData> getPropertyHistory(Long deviceId, Long propertyId) {
        return tdengineDeviceDataService.getPropertyHistory(deviceId, propertyId);
    }

    @Override
    public List<PropertyHistory> getTotalPropertyHistory(Long deviceId) {
        return tdengineDeviceDataService.getTotalPropertyHistory(deviceId);
    }

    @Override
    public int deleteDataBefore(Date date) {
        return tdengineDeviceDataService.deleteDataBefore(date);
    }
}
