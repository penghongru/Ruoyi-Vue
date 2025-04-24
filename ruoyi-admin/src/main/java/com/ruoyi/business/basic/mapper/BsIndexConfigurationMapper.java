package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsIndexConfiguration;

/**
 * 首页组态配置Mapper接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface BsIndexConfigurationMapper {
    /**
     * 查询首页组态配置
     * 
     * @param id 首页组态配置主键
     * @return 首页组态配置
     */
    BsIndexConfiguration selectBsIndexConfigurationById(Long id);

    /**
     * 查询首页组态配置列表
     * 
     * @param bsIndexConfiguration 首页组态配置
     * @return 首页组态配置集合
     */
    List<BsIndexConfiguration> selectBsIndexConfigurationList(BsIndexConfiguration bsIndexConfiguration);

    /**
     * 新增首页组态配置
     * 
     * @param bsIndexConfiguration 首页组态配置
     * @return 结果
     */
    int insertBsIndexConfiguration(BsIndexConfiguration bsIndexConfiguration);

    /**
     * 修改首页组态配置
     * 
     * @param bsIndexConfiguration 首页组态配置
     * @return 结果
     */
    int updateBsIndexConfiguration(BsIndexConfiguration bsIndexConfiguration);

    /**
     * 删除首页组态配置
     * 
     * @param id 首页组态配置主键
     * @return 结果
     */
    int deleteBsIndexConfigurationById(Long id);

    /**
     * 批量删除首页组态配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsIndexConfigurationByIds(Long[] ids);
}
