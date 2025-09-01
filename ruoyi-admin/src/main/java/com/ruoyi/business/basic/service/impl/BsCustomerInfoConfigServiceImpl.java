package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsCustomerInfoConfigMapper;
import com.ruoyi.business.basic.domain.BsCustomerInfoConfig;
import com.ruoyi.business.basic.service.IBsCustomerInfoConfigService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 客户信息配置Service业务层处理
 *
 * @author hongru
 * @date 2025-06-27
 */
@Service
public class BsCustomerInfoConfigServiceImpl implements IBsCustomerInfoConfigService {
    @Resource
    private BsCustomerInfoConfigMapper bsCustomerInfoConfigMapper;

    /**
     * 查询客户信息配置
     *
     * @param id 客户信息配置主键
     * @return 客户信息配置
     */
    @Override
    public BsCustomerInfoConfig selectBsCustomerInfoConfigById(Long id) {
        return bsCustomerInfoConfigMapper.selectBsCustomerInfoConfigById(id);
    }

    /**
     * 查询客户信息配置列表
     *
     * @param bsCustomerInfoConfig 客户信息配置
     * @return 客户信息配置
     */
    @Override
    public List<BsCustomerInfoConfig> selectBsCustomerInfoConfigList(BsCustomerInfoConfig bsCustomerInfoConfig) {
        return bsCustomerInfoConfigMapper.selectBsCustomerInfoConfigList(bsCustomerInfoConfig);
    }

    /**
     * 新增客户信息配置
     *
     * @param bsCustomerInfoConfig 客户信息配置
     * @return 结果
     */
    @Override
    public int insertBsCustomerInfoConfig(BsCustomerInfoConfig bsCustomerInfoConfig) {
        return bsCustomerInfoConfigMapper.insertBsCustomerInfoConfig(bsCustomerInfoConfig);
    }

    @Transactional
    @Override
    public int insertBsCustomerInfoConfigBatch(List<BsCustomerInfoConfig> bsCustomerInfoConfigList) {
        return StreamUtil.of(bsCustomerInfoConfigList)
                .mapToInt(this::insertBsCustomerInfoConfig)
                .sum();
    }

    /**
     * 修改客户信息配置
     *
     * @param bsCustomerInfoConfig 客户信息配置
     * @return 结果
     */
    @Override
    public int updateBsCustomerInfoConfig(BsCustomerInfoConfig bsCustomerInfoConfig) {
        return bsCustomerInfoConfigMapper.updateBsCustomerInfoConfig(bsCustomerInfoConfig);
    }

    @Transactional
    @Override
    public int updateBsCustomerInfoConfigBatch(List<BsCustomerInfoConfig> bsCustomerInfoConfigList) {
        return StreamUtil.of(bsCustomerInfoConfigList)
                .mapToInt(this::updateBsCustomerInfoConfig)
                .sum();
    }

    /**
     * 批量删除客户信息配置
     *
     * @param ids 需要删除的客户信息配置主键
     * @return 结果
     */
    @Override
    public int deleteBsCustomerInfoConfigByIds(Long[] ids) {
        return bsCustomerInfoConfigMapper.deleteBsCustomerInfoConfigByIds(ids);
    }

    /**
     * 删除客户信息配置信息
     *
     * @param id 客户信息配置主键
     * @return 结果
     */
    @Override
    public int deleteBsCustomerInfoConfigById(Long id) {
        return bsCustomerInfoConfigMapper.deleteBsCustomerInfoConfigById(id);
    }

    @Override
    public BsCustomerInfoConfig selectBsCustomerInfoConfigByAuthorized(Long agentId, Long customerId) {
        return bsCustomerInfoConfigMapper.selectBsCustomerInfoConfigByAuthorized(agentId, customerId);
    }
}
