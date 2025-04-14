package com.ruoyi.business.device.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.device.mapper.BsProductFitMapper;
import com.ruoyi.business.device.domain.BsProductFit;
import com.ruoyi.business.device.service.IBsProductFitService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 产品配件Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsProductFitServiceImpl implements IBsProductFitService {
    @Resource
    private BsProductFitMapper bsProductFitMapper;

    /**
     * 查询产品配件
     *
     * @param id 产品配件主键
     * @return 产品配件
     */
    @Override
    public BsProductFit selectBsProductFitById(Long id) {
        return bsProductFitMapper.selectBsProductFitById(id);
    }

    /**
     * 查询产品配件列表
     *
     * @param bsProductFit 产品配件
     * @return 产品配件
     */
    @Override
    public List<BsProductFit> selectBsProductFitList(BsProductFit bsProductFit) {
        return bsProductFitMapper.selectBsProductFitList(bsProductFit);
    }

    /**
     * 新增产品配件
     *
     * @param bsProductFit 产品配件
     * @return 结果
     */
    @Override
    public int insertBsProductFit(BsProductFit bsProductFit) {
        return bsProductFitMapper.insertBsProductFit(bsProductFit);
    }

    @Transactional
    @Override
    public int insertBsProductFitBatch(List<BsProductFit> bsProductFitList) {
        return StreamUtil.of(bsProductFitList)
                .mapToInt(this::insertBsProductFit)
                .sum();
    }

    /**
     * 修改产品配件
     *
     * @param bsProductFit 产品配件
     * @return 结果
     */
    @Override
    public int updateBsProductFit(BsProductFit bsProductFit) {
        return bsProductFitMapper.updateBsProductFit(bsProductFit);
    }

    @Transactional
    @Override
    public int updateBsProductFitBatch(List<BsProductFit> bsProductFitList) {
        return StreamUtil.of(bsProductFitList)
                .mapToInt(this::updateBsProductFit)
                .sum();
    }

    /**
     * 批量删除产品配件
     *
     * @param ids 需要删除的产品配件主键
     * @return 结果
     */
    @Override
    public int deleteBsProductFitByIds(Long[] ids) {
        return bsProductFitMapper.deleteBsProductFitByIds(ids);
    }

    /**
     * 删除产品配件信息
     *
     * @param id 产品配件主键
     * @return 结果
     */
    @Override
    public int deleteBsProductFitById(Long id) {
        return bsProductFitMapper.deleteBsProductFitById(id);
    }

    @Override
    public List<BsProductFit> selectBsProductFitListByDeviceId(Long deviceId) {
        return bsProductFitMapper.selectBsProductFitListByDeviceId(deviceId);
    }
}
