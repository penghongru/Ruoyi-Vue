package com.ruoyi.business.statistic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.statistic.mapper.BsStatisticDeviceStatusMapper;
import com.ruoyi.business.statistic.domain.BsStatisticDeviceStatus;
import com.ruoyi.business.statistic.service.IBsStatisticDeviceStatusService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 设备状态统计报表Service业务层处理
 *
 * @author hongru
 * @date 2025-02-19
 */
@Service
public class BsStatisticDeviceStatusServiceImpl implements IBsStatisticDeviceStatusService {
    @Resource
    private BsStatisticDeviceStatusMapper bsStatisticDeviceStatusMapper;

    /**
     * 查询设备状态统计报表
     *
     * @param id 设备状态统计报表主键
     * @return 设备状态统计报表
     */
    @Override
    public BsStatisticDeviceStatus selectBsStatisticDeviceStatusById(Long id) {
        return bsStatisticDeviceStatusMapper.selectBsStatisticDeviceStatusById(id);
    }

    /**
     * 查询设备状态统计报表列表
     *
     * @param bsStatisticDeviceStatus 设备状态统计报表
     * @return 设备状态统计报表
     */
    @Override
    public List<BsStatisticDeviceStatus> selectBsStatisticDeviceStatusList(BsStatisticDeviceStatus bsStatisticDeviceStatus) {
        return bsStatisticDeviceStatusMapper.selectBsStatisticDeviceStatusList(bsStatisticDeviceStatus);
    }

    /**
     * 新增设备状态统计报表
     *
     * @param bsStatisticDeviceStatus 设备状态统计报表
     * @return 结果
     */
    @Override
    public int insertBsStatisticDeviceStatus(BsStatisticDeviceStatus bsStatisticDeviceStatus) {
        return bsStatisticDeviceStatusMapper.insertBsStatisticDeviceStatus(bsStatisticDeviceStatus);
    }

    @Transactional
    @Override
    public int insertBsStatisticDeviceStatusBatch(List<BsStatisticDeviceStatus> bsStatisticDeviceStatusList) {
        return StreamUtil.of(bsStatisticDeviceStatusList)
                .mapToInt(this::insertBsStatisticDeviceStatus)
                .sum();
    }

    /**
     * 修改设备状态统计报表
     *
     * @param bsStatisticDeviceStatus 设备状态统计报表
     * @return 结果
     */
    @Override
    public int updateBsStatisticDeviceStatus(BsStatisticDeviceStatus bsStatisticDeviceStatus) {
        return bsStatisticDeviceStatusMapper.updateBsStatisticDeviceStatus(bsStatisticDeviceStatus);
    }

    @Transactional
    @Override
    public int updateBsStatisticDeviceStatusBatch(List<BsStatisticDeviceStatus> bsStatisticDeviceStatusList) {
        return StreamUtil.of(bsStatisticDeviceStatusList)
                .mapToInt(this::updateBsStatisticDeviceStatus)
                .sum();
    }

    /**
     * 批量删除设备状态统计报表
     *
     * @param ids 需要删除的设备状态统计报表主键
     * @return 结果
     */
    @Override
    public int deleteBsStatisticDeviceStatusByIds(Long[] ids) {
        return bsStatisticDeviceStatusMapper.deleteBsStatisticDeviceStatusByIds(ids);
    }

    /**
     * 删除设备状态统计报表信息
     *
     * @param id 设备状态统计报表主键
     * @return 结果
     */
    @Override
    public int deleteBsStatisticDeviceStatusById(Long id) {
        return bsStatisticDeviceStatusMapper.deleteBsStatisticDeviceStatusById(id);
    }
}
