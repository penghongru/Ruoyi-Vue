package com.ruoyi.business.device.service.impl;

import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.mapper.BsHardwareMapper;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.iot.service.RealTimeDataCacheService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.iot.collector.DeviceDataCollector;
import com.ruoyi.iot.service.impl.DeviceDataCollectorServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * 硬件管理Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@DataSource(DataSourceType.MASTER)
@Service
public class BsHardwareServiceImpl implements IBsHardwareService {
    @Resource
    private BsHardwareMapper bsHardwareMapper;
    @Resource
    private DeviceDataCollector deviceDataCollector;
    @Resource
    private DeviceDataCollectorServiceImpl deviceDataCollectorService;
    @Resource
    private RealTimeDataCacheService realTimeDataCacheService;

    @Override
    public boolean checkCodeExist(String code) {
        return bsHardwareMapper.selectBsHardwareByCode(code) != null;
    }

    /**
     * 查询硬件管理
     *
     * @param id 硬件管理主键
     * @return 硬件管理
     */
    @Override
    public BsHardware selectBsHardwareById(Long id) {
        BsHardware hardware = bsHardwareMapper.selectBsHardwareById(id);
        Optional.ofNullable(hardware.getBsHardwarePropertyList()).orElse(new ArrayList<>()).sort(Comparator.comparing(BsHardwareProperty::getCode));
        return hardware;
    }

    /**
     * 查询硬件管理列表
     *
     * @param bsHardware 硬件管理
     * @return 硬件管理
     */
    @Override
    public List<BsHardware> selectBsHardwareList(BsHardware bsHardware) {
        return bsHardwareMapper.selectBsHardwareList(bsHardware);
    }

    /**
     * 新增硬件管理
     *
     * @param bsHardware 硬件管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsHardware(BsHardware bsHardware) {
        if (checkCodeExist(bsHardware.getCode())) {
            throw new ServiceException("硬件编码已存在");
        }
        int rows = bsHardwareMapper.insertBsHardware(bsHardware);
        insertBsHardwareProperty(bsHardware);

        // 新增成功后刷新硬件缓存
        if (rows > 0) {
            deviceDataCollector.refreshHardwareCache(bsHardware.getId());
            deviceDataCollectorService.clearCache();
            realTimeDataCacheService.evictHardware(bsHardware.getId());
        }

        return rows;
    }

    @Transactional
    @Override
    public int insertBsHardwareBatch(List<BsHardware> bsHardwareList) {
        return StreamUtil.of(bsHardwareList)
                .mapToInt(this::insertBsHardware)
                .sum();
    }

    /**
     * 修改硬件管理
     *
     * @param bsHardware 硬件管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsHardware(BsHardware bsHardware) {
        bsHardwareMapper.deleteBsHardwarePropertyByHardwareId(bsHardware.getId());
        insertBsHardwareProperty(bsHardware);
        int rows = bsHardwareMapper.updateBsHardware(bsHardware);

        // 修改成功后刷新硬件缓存
        if (rows > 0) {
            deviceDataCollector.refreshHardwareCache(bsHardware.getId());
            deviceDataCollectorService.clearCache();
            realTimeDataCacheService.evictHardware(bsHardware.getId());
        }

        return rows;
    }

    @Transactional
    @Override
    public int updateBsHardwareBatch(List<BsHardware> bsHardwareList) {
        return StreamUtil.of(bsHardwareList)
                .mapToInt(this::updateBsHardware)
                .sum();
    }

    /**
     * 批量删除硬件管理
     *
     * @param ids 需要删除的硬件管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsHardwareByIds(Long[] ids) {
        bsHardwareMapper.deleteBsHardwarePropertyByHardwareIds(ids);
        int rows = bsHardwareMapper.deleteBsHardwareByIds(ids);

        // 删除成功后刷新硬件缓存
        if (rows > 0) {
            deviceDataCollectorService.clearCache();
            for (Long id : ids) {
                deviceDataCollector.refreshHardwareCache(id);
                realTimeDataCacheService.evictHardware(id);
            }
        }

        return rows;
    }

    /**
     * 删除硬件管理信息
     *
     * @param id 硬件管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsHardwareById(Long id) {
        bsHardwareMapper.deleteBsHardwarePropertyByHardwareId(id);
        int rows = bsHardwareMapper.deleteBsHardwareById(id);

        // 删除成功后刷新硬件缓存
        if (rows > 0) {
            deviceDataCollector.refreshHardwareCache(id);
            deviceDataCollectorService.clearCache();
            realTimeDataCacheService.evictHardware(id);
        }

        return rows;
    }

    @Override
    public BsHardwareProperty selectPropertyById(Long propertyId) {
        return bsHardwareMapper.selectPropertyById(propertyId);
    }

    /**
     * 根据设备ID和产品属性ID查询硬件属性
     *
     * @param deviceId 设备ID
     * @param productPropertyId 产品属性ID
     * @return 硬件属性
     */
    @Override
    public BsHardwareProperty selectPropertyByDeviceIdAndProductPropertyId(Long deviceId, Long productPropertyId) {
        return bsHardwareMapper.selectPropertyByDeviceIdAndProductPropertyId(deviceId, productPropertyId);
    }

    /**
     * 新增硬件属性信息
     *
     * @param bsHardware 硬件管理对象
     */
    public void insertBsHardwareProperty(BsHardware bsHardware) {
        List<BsHardwareProperty> bsHardwarePropertyList = bsHardware.getBsHardwarePropertyList();
        Long id = bsHardware.getId();
        if (StringUtils.isNotNull(bsHardwarePropertyList)) {
            List<BsHardwareProperty> list = new ArrayList<BsHardwareProperty>();
            for (BsHardwareProperty bsHardwareProperty : bsHardwarePropertyList) {
                bsHardwareProperty.setHardwareId(id);
                bsHardwareProperty.setCreateBy(bsHardware.getCreateBy());
                bsHardwareProperty.setCreateTime(bsHardware.getCreateTime());
                bsHardwareProperty.setUpdateBy(bsHardware.getUpdateBy());
                bsHardwareProperty.setUpdateTime(bsHardware.getUpdateTime());
                list.add(bsHardwareProperty);
            }
            if (!list.isEmpty()) {
                bsHardwareMapper.batchBsHardwareProperty(list);
            }
        }
    }
}
