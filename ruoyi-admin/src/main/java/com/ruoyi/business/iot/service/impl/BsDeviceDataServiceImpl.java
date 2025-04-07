package com.ruoyi.business.iot.service.impl;

import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.mapper.BsDeviceDataMapper;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.config.TableManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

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
        return tdengineDeviceDataService.getPropertyHistoryWithTimeRange(deviceId, propertyId, startTime, endTime, interval);
    }
}
