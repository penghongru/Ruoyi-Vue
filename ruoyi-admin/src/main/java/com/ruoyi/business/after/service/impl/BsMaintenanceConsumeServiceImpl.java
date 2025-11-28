package com.ruoyi.business.after.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.after.mapper.BsMaintenanceConsumeMapper;
import com.ruoyi.business.after.domain.BsMaintenanceConsume;
import com.ruoyi.business.after.domain.BsMaintenanceConsumePart;
import com.ruoyi.business.after.service.IBsMaintenanceConsumeService;
import com.ruoyi.business.after.service.IBsMaintenanceConsumePartService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 维保耗材Service业务层处理
 *
 * @author hongru
 * @date 2025-04-15
 */
@Service
public class BsMaintenanceConsumeServiceImpl implements IBsMaintenanceConsumeService {
    @Resource
    private BsMaintenanceConsumeMapper bsMaintenanceConsumeMapper;

    @Resource
    private IBsMaintenanceConsumePartService bsMaintenanceConsumePartService;

    /**
     * 查询维保耗材
     *
     * @param id 维保耗材主键
     * @return 维保耗材
     */
    @Override
    public BsMaintenanceConsume selectBsMaintenanceConsumeById(Long id) {
        BsMaintenanceConsume maintenanceConsume = bsMaintenanceConsumeMapper.selectBsMaintenanceConsumeById(id);
        if (maintenanceConsume != null) {
            // 查询配件明细列表
            List<BsMaintenanceConsumePart> partList = bsMaintenanceConsumePartService.selectByMaintenanceConsumeId(id);
            maintenanceConsume.setPartList(partList);
        }
        return maintenanceConsume;
    }

    /**
     * 查询维保耗材列表
     *
     * @param bsMaintenanceConsume 维保耗材
     * @return 维保耗材
     */
    @Override
    public List<BsMaintenanceConsume> selectBsMaintenanceConsumeList(BsMaintenanceConsume bsMaintenanceConsume) {
        List<BsMaintenanceConsume> list = bsMaintenanceConsumeMapper.selectBsMaintenanceConsumeList(bsMaintenanceConsume);
        // 加载每条记录的配件明细列表
        for (BsMaintenanceConsume item : list) {
            List<BsMaintenanceConsumePart> partList = bsMaintenanceConsumePartService.selectByMaintenanceConsumeId(item.getId());
            item.setPartList(partList);
        }
        return list;
    }

    /**
     * 新增维保耗材
     *
     * @param bsMaintenanceConsume 维保耗材
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsMaintenanceConsume(BsMaintenanceConsume bsMaintenanceConsume) {
        // 1. 插入主表
        int result = bsMaintenanceConsumeMapper.insertBsMaintenanceConsume(bsMaintenanceConsume);

        // 2. 插入配件明细
        if (result > 0 && bsMaintenanceConsume.getPartList() != null && !bsMaintenanceConsume.getPartList().isEmpty()) {
            List<BsMaintenanceConsumePart> partList = bsMaintenanceConsume.getPartList();
            for (BsMaintenanceConsumePart part : partList) {
                part.setMaintenanceConsumeId(bsMaintenanceConsume.getId());
            }
            bsMaintenanceConsumePartService.insertBsMaintenanceConsumePartBatch(partList);
        }

        return result;
    }

    @Transactional
    @Override
    public int insertBsMaintenanceConsumeBatch(List<BsMaintenanceConsume> bsMaintenanceConsumeList) {
        return StreamUtil.of(bsMaintenanceConsumeList)
                .mapToInt(this::insertBsMaintenanceConsume)
                .sum();
    }

    /**
     * 修改维保耗材
     *
     * @param bsMaintenanceConsume 维保耗材
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsMaintenanceConsume(BsMaintenanceConsume bsMaintenanceConsume) {
        // 1. 更新主表
        int result = bsMaintenanceConsumeMapper.updateBsMaintenanceConsume(bsMaintenanceConsume);

        // 2. 删除旧的配件明细
        bsMaintenanceConsumePartService.deleteByMaintenanceConsumeId(bsMaintenanceConsume.getId());

        // 3. 插入新的配件明细
        if (bsMaintenanceConsume.getPartList() != null && !bsMaintenanceConsume.getPartList().isEmpty()) {
            List<BsMaintenanceConsumePart> partList = bsMaintenanceConsume.getPartList();
            for (BsMaintenanceConsumePart part : partList) {
                part.setMaintenanceConsumeId(bsMaintenanceConsume.getId());
            }
            bsMaintenanceConsumePartService.insertBsMaintenanceConsumePartBatch(partList);
        }

        return result;
    }

    @Transactional
    @Override
    public int updateBsMaintenanceConsumeBatch(List<BsMaintenanceConsume> bsMaintenanceConsumeList) {
        return StreamUtil.of(bsMaintenanceConsumeList)
                .mapToInt(this::updateBsMaintenanceConsume)
                .sum();
    }

    /**
     * 批量删除维保耗材
     *
     * @param ids 需要删除的维保耗材主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsMaintenanceConsumeByIds(Long[] ids) {
        // 1. 删除配件明细
        for (Long id : ids) {
            bsMaintenanceConsumePartService.deleteByMaintenanceConsumeId(id);
        }

        // 2. 删除主表
        return bsMaintenanceConsumeMapper.deleteBsMaintenanceConsumeByIds(ids);
    }

    /**
     * 删除维保耗材信息
     *
     * @param id 维保耗材主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsMaintenanceConsumeById(Long id) {
        // 1. 删除配件明细
        bsMaintenanceConsumePartService.deleteByMaintenanceConsumeId(id);

        // 2. 删除主表
        return bsMaintenanceConsumeMapper.deleteBsMaintenanceConsumeById(id);
    }
}
