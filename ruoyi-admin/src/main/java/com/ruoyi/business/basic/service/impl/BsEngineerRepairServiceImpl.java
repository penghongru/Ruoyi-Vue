package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsEngineerRepairMapper;
import com.ruoyi.business.basic.domain.BsEngineerRepair;
import com.ruoyi.business.basic.service.IBsEngineerRepairService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 维修工程师Service业务层处理
 *
 * @author hongru
 * @date 2025-04-11
 */
@Service
public class BsEngineerRepairServiceImpl implements IBsEngineerRepairService {
    @Resource
    private BsEngineerRepairMapper bsEngineerRepairMapper;

    /**
     * 查询维修工程师
     *
     * @param id 维修工程师主键
     * @return 维修工程师
     */
    @Override
    public BsEngineerRepair selectBsEngineerRepairById(Long id) {
        return bsEngineerRepairMapper.selectBsEngineerRepairById(id);
    }

    /**
     * 查询维修工程师列表
     *
     * @param bsEngineerRepair 维修工程师
     * @return 维修工程师
     */
    @Override
    public List<BsEngineerRepair> selectBsEngineerRepairList(BsEngineerRepair bsEngineerRepair) {
        return bsEngineerRepairMapper.selectBsEngineerRepairList(bsEngineerRepair);
    }

    /**
     * 新增维修工程师
     *
     * @param bsEngineerRepair 维修工程师
     * @return 结果
     */
    @Override
    public int insertBsEngineerRepair(BsEngineerRepair bsEngineerRepair) {
        return bsEngineerRepairMapper.insertBsEngineerRepair(bsEngineerRepair);
    }

    @Transactional
    @Override
    public int insertBsEngineerRepairBatch(List<BsEngineerRepair> bsEngineerRepairList) {
        return StreamUtil.of(bsEngineerRepairList)
                .mapToInt(this::insertBsEngineerRepair)
                .sum();
    }

    /**
     * 修改维修工程师
     *
     * @param bsEngineerRepair 维修工程师
     * @return 结果
     */
    @Override
    public int updateBsEngineerRepair(BsEngineerRepair bsEngineerRepair) {
        return bsEngineerRepairMapper.updateBsEngineerRepair(bsEngineerRepair);
    }

    @Transactional
    @Override
    public int updateBsEngineerRepairBatch(List<BsEngineerRepair> bsEngineerRepairList) {
        return StreamUtil.of(bsEngineerRepairList)
                .mapToInt(this::updateBsEngineerRepair)
                .sum();
    }

    /**
     * 批量删除维修工程师
     *
     * @param ids 需要删除的维修工程师主键
     * @return 结果
     */
    @Override
    public int deleteBsEngineerRepairByIds(Long[] ids) {
        return bsEngineerRepairMapper.deleteBsEngineerRepairByIds(ids);
    }

    /**
     * 删除维修工程师信息
     *
     * @param id 维修工程师主键
     * @return 结果
     */
    @Override
    public int deleteBsEngineerRepairById(Long id) {
        return bsEngineerRepairMapper.deleteBsEngineerRepairById(id);
    }
}
