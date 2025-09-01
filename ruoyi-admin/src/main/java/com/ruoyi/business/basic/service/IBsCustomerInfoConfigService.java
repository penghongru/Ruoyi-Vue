package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsCustomerInfoConfig;

/**
 * 客户信息配置Service接口
 * 
 * @author hongru
 * @date 2025-06-27
 */
public interface IBsCustomerInfoConfigService {
    /**
     * 查询客户信息配置
     * 
     * @param id 客户信息配置主键
     * @return 客户信息配置
     */
    BsCustomerInfoConfig selectBsCustomerInfoConfigById(Long id);

    /**
     * 查询客户信息配置列表
     * 
     * @param bsCustomerInfoConfig 客户信息配置
     * @return 客户信息配置集合
     */
    List<BsCustomerInfoConfig> selectBsCustomerInfoConfigList(BsCustomerInfoConfig bsCustomerInfoConfig);

    /**
     * 新增客户信息配置
     * 
     * @param bsCustomerInfoConfig 客户信息配置
     * @return 结果
     */
    int insertBsCustomerInfoConfig(BsCustomerInfoConfig bsCustomerInfoConfig);

    /**
     * 批量新增客户信息配置
     *
     * @param bsCustomerInfoConfigList 客户信息配置集合
     * @return 结果
     */
    int insertBsCustomerInfoConfigBatch(List<BsCustomerInfoConfig> bsCustomerInfoConfigList);

    /**
     * 修改客户信息配置
     * 
     * @param bsCustomerInfoConfig 客户信息配置
     * @return 结果
     */
    int updateBsCustomerInfoConfig(BsCustomerInfoConfig bsCustomerInfoConfig);

    /**
     * 批量修改客户信息配置
     * 
     * @param bsCustomerInfoConfigList 客户信息配置集合
     * @return 结果
     */
    int updateBsCustomerInfoConfigBatch(List<BsCustomerInfoConfig> bsCustomerInfoConfigList);

    /**
     * 批量删除客户信息配置
     * 
     * @param ids 需要删除的客户信息配置主键集合
     * @return 结果
     */
    int deleteBsCustomerInfoConfigByIds(Long[] ids);

    /**
     * 删除客户信息配置信息
     * 
     * @param id 客户信息配置主键
     * @return 结果
     */
    int deleteBsCustomerInfoConfigById(Long id);

    BsCustomerInfoConfig selectBsCustomerInfoConfigByAuthorized(Long agentId, Long customerId);
}
