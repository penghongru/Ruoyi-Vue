package com.ruoyi.business.project.service;

import java.util.List;
import com.ruoyi.business.project.domain.BsCustomerConfiguration;

/**
 * 组态管理Service接口
 * 
 * @author hongru
 * @date 2025-04-04
 */
public interface IBsCustomerConfigurationService {
    /**
     * 查询组态管理
     * 
     * @param id 组态管理主键
     * @return 组态管理
     */
    BsCustomerConfiguration selectBsCustomerConfigurationById(Long id);

    /**
     * 查询组态管理列表
     * 
     * @param bsCustomerConfiguration 组态管理
     * @return 组态管理集合
     */
    List<BsCustomerConfiguration> selectBsCustomerConfigurationList(BsCustomerConfiguration bsCustomerConfiguration);

    /**
     * 新增组态管理
     * 
     * @param bsCustomerConfiguration 组态管理
     * @return 结果
     */
    int insertBsCustomerConfiguration(BsCustomerConfiguration bsCustomerConfiguration);

    /**
     * 批量新增组态管理
     *
     * @param bsCustomerConfigurationList 组态管理集合
     * @return 结果
     */
    int insertBsCustomerConfigurationBatch(List<BsCustomerConfiguration> bsCustomerConfigurationList);

    /**
     * 修改组态管理
     * 
     * @param bsCustomerConfiguration 组态管理
     * @return 结果
     */
    int updateBsCustomerConfiguration(BsCustomerConfiguration bsCustomerConfiguration);

    /**
     * 批量修改组态管理
     * 
     * @param bsCustomerConfigurationList 组态管理集合
     * @return 结果
     */
    int updateBsCustomerConfigurationBatch(List<BsCustomerConfiguration> bsCustomerConfigurationList);

    /**
     * 批量删除组态管理
     * 
     * @param ids 需要删除的组态管理主键集合
     * @return 结果
     */
    int deleteBsCustomerConfigurationByIds(Long[] ids);

    /**
     * 删除组态管理信息
     * 
     * @param id 组态管理主键
     * @return 结果
     */
    int deleteBsCustomerConfigurationById(Long id);

    /**
     * 根据网关编码获取最新的安卓大屏组态
     *
     * @param gatewayCode 网关编码
     * @return 组态管理
     */
    BsCustomerConfiguration getByGatewayCode(String gatewayCode);
}
