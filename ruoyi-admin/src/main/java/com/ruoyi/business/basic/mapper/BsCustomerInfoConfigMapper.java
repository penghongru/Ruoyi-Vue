package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsCustomerInfoConfig;
import org.apache.ibatis.annotations.Param;

/**
 * 客户信息配置Mapper接口
 * 
 * @author hongru
 * @date 2025-06-27
 */
public interface BsCustomerInfoConfigMapper {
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
     * 修改客户信息配置
     * 
     * @param bsCustomerInfoConfig 客户信息配置
     * @return 结果
     */
    int updateBsCustomerInfoConfig(BsCustomerInfoConfig bsCustomerInfoConfig);

    /**
     * 删除客户信息配置
     * 
     * @param id 客户信息配置主键
     * @return 结果
     */
    int deleteBsCustomerInfoConfigById(Long id);

    /**
     * 批量删除客户信息配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsCustomerInfoConfigByIds(Long[] ids);

    BsCustomerInfoConfig selectBsCustomerInfoConfigByAuthorized(@Param("agentId") Long agentId, @Param("customerId") Long customerId);
}
