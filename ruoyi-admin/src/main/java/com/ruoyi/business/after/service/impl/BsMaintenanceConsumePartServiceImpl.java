package com.ruoyi.business.after.service.impl;

import java.util.List;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.after.mapper.BsMaintenanceConsumePartMapper;
import com.ruoyi.business.after.domain.BsMaintenanceConsumePart;
import com.ruoyi.business.after.service.IBsMaintenanceConsumePartService;

import javax.annotation.Resource;

/**
 * 维保耗材配件明细Service业务层处理
 * 
 * @author hongru
 * @date 2025-11-10
 */
@Service
public class BsMaintenanceConsumePartServiceImpl implements IBsMaintenanceConsumePartService {
    @Resource
    private BsMaintenanceConsumePartMapper bsMaintenanceConsumePartMapper;

    /**
     * 查询维保耗材配件明细
     * 
     * @param id 维保耗材配件明细主键
     * @return 维保耗材配件明细
     */
    @Override
    public BsMaintenanceConsumePart selectBsMaintenanceConsumePartById(Long id) {
        return bsMaintenanceConsumePartMapper.selectBsMaintenanceConsumePartById(id);
    }

    /**
     * 查询维保耗材配件明细列表
     * 
     * @param bsMaintenanceConsumePart 维保耗材配件明细
     * @return 维保耗材配件明细
     */
    @Override
    public List<BsMaintenanceConsumePart> selectBsMaintenanceConsumePartList(BsMaintenanceConsumePart bsMaintenanceConsumePart) {
        return bsMaintenanceConsumePartMapper.selectBsMaintenanceConsumePartList(bsMaintenanceConsumePart);
    }

    /**
     * 根据维保耗材ID查询配件明细列表
     * 
     * @param maintenanceConsumeId 维保耗材ID
     * @return 配件明细集合
     */
    @Override
    public List<BsMaintenanceConsumePart> selectByMaintenanceConsumeId(Long maintenanceConsumeId) {
        return bsMaintenanceConsumePartMapper.selectByMaintenanceConsumeId(maintenanceConsumeId);
    }

    /**
     * 新增维保耗材配件明细
     * 
     * @param bsMaintenanceConsumePart 维保耗材配件明细
     * @return 结果
     */
    @Override
    public int insertBsMaintenanceConsumePart(BsMaintenanceConsumePart bsMaintenanceConsumePart) {
        return bsMaintenanceConsumePartMapper.insertBsMaintenanceConsumePart(bsMaintenanceConsumePart);
    }

    /**
     * 批量新增维保耗材配件明细
     * 
     * @param bsMaintenanceConsumePartList 维保耗材配件明细集合
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsMaintenanceConsumePartBatch(List<BsMaintenanceConsumePart> bsMaintenanceConsumePartList) {
        return StreamUtil.of(bsMaintenanceConsumePartList)
                .mapToInt(this::insertBsMaintenanceConsumePart)
                .sum();
    }

    /**
     * 修改维保耗材配件明细
     * 
     * @param bsMaintenanceConsumePart 维保耗材配件明细
     * @return 结果
     */
    @Override
    public int updateBsMaintenanceConsumePart(BsMaintenanceConsumePart bsMaintenanceConsumePart) {
        return bsMaintenanceConsumePartMapper.updateBsMaintenanceConsumePart(bsMaintenanceConsumePart);
    }

    /**
     * 批量修改维保耗材配件明细
     * 
     * @param bsMaintenanceConsumePartList 维保耗材配件明细集合
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsMaintenanceConsumePartBatch(List<BsMaintenanceConsumePart> bsMaintenanceConsumePartList) {
        return StreamUtil.of(bsMaintenanceConsumePartList)
                .mapToInt(this::updateBsMaintenanceConsumePart)
                .sum();
    }

    /**
     * 批量删除维保耗材配件明细
     * 
     * @param ids 需要删除的维保耗材配件明细主键
     * @return 结果
     */
    @Override
    public int deleteBsMaintenanceConsumePartByIds(Long[] ids) {
        return bsMaintenanceConsumePartMapper.deleteBsMaintenanceConsumePartByIds(ids);
    }

    /**
     * 删除维保耗材配件明细信息
     * 
     * @param id 维保耗材配件明细主键
     * @return 结果
     */
    @Override
    public int deleteBsMaintenanceConsumePartById(Long id) {
        return bsMaintenanceConsumePartMapper.deleteBsMaintenanceConsumePartById(id);
    }

    /**
     * 根据维保耗材ID删除所有配件明细
     * 
     * @param maintenanceConsumeId 维保耗材ID
     * @return 结果
     */
    @Override
    public int deleteByMaintenanceConsumeId(Long maintenanceConsumeId) {
        return bsMaintenanceConsumePartMapper.deleteByMaintenanceConsumeId(maintenanceConsumeId);
    }
}

