package com.ruoyi.business.project.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.business.project.domain.BsCustomerConfiguration;

/**
 * 组态管理Mapper接口
 * 
 * @author hongru
 * @date 2025-04-04
 */
public interface BsCustomerConfigurationMapper {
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
     * 修改组态管理
     * 
     * @param bsCustomerConfiguration 组态管理
     * @return 结果
     */
    int updateBsCustomerConfiguration(BsCustomerConfiguration bsCustomerConfiguration);

    /**
     * 删除组态管理
     * 
     * @param id 组态管理主键
     * @return 结果
     */
    int deleteBsCustomerConfigurationById(Long id);

    /**
     * 批量删除组态管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsCustomerConfigurationByIds(Long[] ids);

    /**
     * 根据网关编码和组态类型查询最新的组态配置
     *
     * @param gatewayCode 网关编码
     * @param type 组态类型
     * @return 组态管理
     */
    BsCustomerConfiguration selectLatestByGatewayCodeAndType(@Param("gatewayCode") String gatewayCode, @Param("type") String type);
}
