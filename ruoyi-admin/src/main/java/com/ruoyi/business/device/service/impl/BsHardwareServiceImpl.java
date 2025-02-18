package com.ruoyi.business.device.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.mapper.BsHardwareMapper;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.service.IBsHardwareService;

import javax.annotation.Resource;

/**
 * 硬件管理Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsHardwareServiceImpl implements IBsHardwareService {
    @Resource
    private BsHardwareMapper bsHardwareMapper;

    /**
     * 查询硬件管理
     *
     * @param id 硬件管理主键
     * @return 硬件管理
     */
    @Override
    public BsHardware selectBsHardwareById(Long id) {
        return bsHardwareMapper.selectBsHardwareById(id);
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
        int rows = bsHardwareMapper.insertBsHardware(bsHardware);
        insertBsHardwareProperty(bsHardware);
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
        return bsHardwareMapper.updateBsHardware(bsHardware);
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
        return bsHardwareMapper.deleteBsHardwareByIds(ids);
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
        return bsHardwareMapper.deleteBsHardwareById(id);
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
