package com.ruoyi.business.after.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.after.mapper.BsMaintenanceConsumeMapper;
import com.ruoyi.business.after.domain.BsMaintenanceConsume;
import com.ruoyi.business.after.service.IBsMaintenanceConsumeService;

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

    /**
     * 查询维保耗材
     *
     * @param id 维保耗材主键
     * @return 维保耗材
     */
    @Override
    public BsMaintenanceConsume selectBsMaintenanceConsumeById(Long id) {
        return bsMaintenanceConsumeMapper.selectBsMaintenanceConsumeById(id);
    }

    /**
     * 查询维保耗材列表
     *
     * @param bsMaintenanceConsume 维保耗材
     * @return 维保耗材
     */
    @Override
    public List<BsMaintenanceConsume> selectBsMaintenanceConsumeList(BsMaintenanceConsume bsMaintenanceConsume) {
        return bsMaintenanceConsumeMapper.selectBsMaintenanceConsumeList(bsMaintenanceConsume);
    }

    /**
     * 新增维保耗材
     *
     * @param bsMaintenanceConsume 维保耗材
     * @return 结果
     */
    @Override
    public int insertBsMaintenanceConsume(BsMaintenanceConsume bsMaintenanceConsume) {
        return bsMaintenanceConsumeMapper.insertBsMaintenanceConsume(bsMaintenanceConsume);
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
    @Override
    public int updateBsMaintenanceConsume(BsMaintenanceConsume bsMaintenanceConsume) {
        return bsMaintenanceConsumeMapper.updateBsMaintenanceConsume(bsMaintenanceConsume);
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
    @Override
    public int deleteBsMaintenanceConsumeByIds(Long[] ids) {
        return bsMaintenanceConsumeMapper.deleteBsMaintenanceConsumeByIds(ids);
    }

    /**
     * 删除维保耗材信息
     *
     * @param id 维保耗材主键
     * @return 结果
     */
    @Override
    public int deleteBsMaintenanceConsumeById(Long id) {
        return bsMaintenanceConsumeMapper.deleteBsMaintenanceConsumeById(id);
    }
}
