package com.ruoyi.business.basic.service.impl;

import java.util.List;

import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsProductionDeviceMapper;
import com.ruoyi.business.basic.domain.BsProductionDevice;
import com.ruoyi.business.basic.service.IBsProductionDeviceService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生产设备Service业务层处理
 *
 * @author hongru
 * @date 2025-06-09
 */
@Service
public class BsProductionDeviceServiceImpl implements IBsProductionDeviceService {
    @Resource
    private BsProductionDeviceMapper bsProductionDeviceMapper;

    /**
     * 查询生产设备
     *
     * @param id 生产设备主键
     * @return 生产设备
     */
    @Override
    public BsProductionDevice selectBsProductionDeviceById(Long id) {
        return bsProductionDeviceMapper.selectBsProductionDeviceById(id);
    }

    /**
     * 查询生产设备列表
     *
     * @param bsProductionDevice 生产设备
     * @return 生产设备
     */
    @Override
    public List<BsProductionDevice> selectBsProductionDeviceList(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.selectBsProductionDeviceList(bsProductionDevice);
    }

    /**
     * 新增生产设备
     *
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    @Override
    public int insertBsProductionDevice(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.insertBsProductionDevice(bsProductionDevice);
    }

    @Transactional
    @Override
    public int insertBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList) {
        return StreamUtil.of(bsProductionDeviceList)
                .mapToInt(this::insertBsProductionDevice)
                .sum();
    }

    /**
     * 修改生产设备
     *
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    @Override
    public int updateBsProductionDevice(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.updateBsProductionDevice(bsProductionDevice);
    }

    @Transactional
    @Override
    public int updateBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList) {
        return StreamUtil.of(bsProductionDeviceList)
                .mapToInt(this::updateBsProductionDevice)
                .sum();
    }

    /**
     * 批量删除生产设备
     *
     * @param ids 需要删除的生产设备主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionDeviceByIds(Long[] ids) {
        return bsProductionDeviceMapper.deleteBsProductionDeviceByIds(ids);
    }

    /**
     * 删除生产设备信息
     *
     * @param id 生产设备主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionDeviceById(Long id) {
        return bsProductionDeviceMapper.deleteBsProductionDeviceById(id);
    }
}
