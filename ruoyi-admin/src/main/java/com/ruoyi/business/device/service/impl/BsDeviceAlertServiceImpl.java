package com.ruoyi.business.device.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.device.mapper.BsDeviceAlertMapper;
import com.ruoyi.business.device.domain.BsDeviceAlert;
import com.ruoyi.business.device.service.IBsDeviceAlertService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 设备报警记录Service业务层处理
 *
 * @author hongru
 * @date 2025-04-11
 */
@Service
public class BsDeviceAlertServiceImpl implements IBsDeviceAlertService {
    @Resource
    private BsDeviceAlertMapper bsDeviceAlertMapper;
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询设备报警记录
     *
     * @param id 设备报警记录主键
     * @return 设备报警记录
     */
    @Override
    public BsDeviceAlert selectBsDeviceAlertById(Long id) {
        return bsDeviceAlertMapper.selectBsDeviceAlertById(id);
    }

    /**
     * 查询设备报警记录列表
     *
     * @param bsDeviceAlert 设备报警记录
     * @return 设备报警记录
     */
    @Override
    public List<BsDeviceAlert> selectBsDeviceAlertList(BsDeviceAlert bsDeviceAlert) {
        return bsDeviceAlertMapper.selectBsDeviceAlertList(bsDeviceAlert);
    }

    /**
     * 查询设备报警记录列表（带设备权限筛选）
     *
     * @param bsDeviceAlert 设备报警记录
     * @param deviceIds 用户有权限访问的设备ID列表，null表示管理员权限
     * @return 设备报警记录
     */
    @Override
    public List<BsDeviceAlert> selectBsDeviceAlertList(BsDeviceAlert bsDeviceAlert, List<Long> deviceIds) {
        return bsDeviceAlertMapper.selectBsDeviceAlertListWithDeviceFilter(bsDeviceAlert, deviceIds);
    }

    /**
     * 新增设备报警记录
     *
     * @param bsDeviceAlert 设备报警记录
     * @return 结果
     */
    @Override
    public int insertBsDeviceAlert(BsDeviceAlert bsDeviceAlert) {
        return bsDeviceAlertMapper.insertBsDeviceAlert(bsDeviceAlert);
    }

    @Transactional
    @Override
    public int insertBsDeviceAlertBatch(List<BsDeviceAlert> bsDeviceAlertList) {
        return StreamUtil.of(bsDeviceAlertList)
                .mapToInt(this::insertBsDeviceAlert)
                .sum();
    }

    /**
     * 修改设备报警记录
     *
     * @param bsDeviceAlert 设备报警记录
     * @return 结果
     */
    @Override
    public int updateBsDeviceAlert(BsDeviceAlert bsDeviceAlert) {
        return bsDeviceAlertMapper.updateBsDeviceAlert(bsDeviceAlert);
    }

    @Transactional
    @Override
    public int updateBsDeviceAlertBatch(List<BsDeviceAlert> bsDeviceAlertList) {
        return StreamUtil.of(bsDeviceAlertList)
                .mapToInt(this::updateBsDeviceAlert)
                .sum();
    }

    /**
     * 批量删除设备报警记录
     *
     * @param ids 需要删除的设备报警记录主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceAlertByIds(Long[] ids) {
        return bsDeviceAlertMapper.deleteBsDeviceAlertByIds(ids);
    }

    /**
     * 删除设备报警记录信息
     *
     * @param id 设备报警记录主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceAlertById(Long id) {
        return bsDeviceAlertMapper.deleteBsDeviceAlertById(id);
    }

    @Override
    public List<BsDeviceAlert> getCurrentAlertList() {
        List<Long> deviceIds = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList())
                .stream()
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        if (deviceIds.isEmpty()) {
            return Collections.emptyList();
        }
        return bsDeviceAlertMapper.getCurrentAlertList(deviceIds);
    }

    /**
     * 获取当前告警列表（带设备权限筛选）
     *
     * @param deviceIds 用户有权限访问的设备ID列表，null表示管理员权限
     * @return 当前告警列表
     */
    @Override
    public List<BsDeviceAlert> getCurrentAlertList(List<Long> deviceIds) {
        if (deviceIds == null) {
            // 管理员权限，获取所有设备的告警
            return bsDeviceAlertMapper.getCurrentAlertListForAdmin();
        }
        if (deviceIds.isEmpty()) {
            return Collections.emptyList();
        }
        return bsDeviceAlertMapper.getCurrentAlertList(deviceIds);
    }

    @Override
    public List<java.util.Map<String, Object>> getAlarmTrend(List<Long> deviceIds, String startTime, String endTime) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return Collections.emptyList();
        }
        return bsDeviceAlertMapper.getAlarmTrend(deviceIds, startTime, endTime);
    }

    @Override
    public Double getAlarmCount(List<Long> deviceIds, String startTime, String endTime) {
        return Optional.ofNullable(bsDeviceAlertMapper.getAlarmCount(deviceIds, startTime, endTime)).map(Double::valueOf).orElse(0.0);
    }
}
