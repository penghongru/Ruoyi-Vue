package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsMaterialConfig;

/**
 * 物料配置Service接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface IBsMaterialConfigService {
    /**
     * 查询物料配置
     * 
     * @param id 物料配置主键
     * @return 物料配置
     */
    BsMaterialConfig selectBsMaterialConfigById(Long id);

    /**
     * 查询物料配置列表
     *
     * @param bsMaterialConfig 物料配置
     * @return 物料配置集合
     */
    List<BsMaterialConfig> selectBsMaterialConfigList(BsMaterialConfig bsMaterialConfig);

    /**
     * 根据ID数组查询物料配置列表
     *
     * @param ids 物料配置主键数组
     * @return 物料配置集合
     */
    List<BsMaterialConfig> selectBsMaterialConfigByIds(Long[] ids);

    /**
     * 新增物料配置
     * 
     * @param bsMaterialConfig 物料配置
     * @return 结果
     */
    int insertBsMaterialConfig(BsMaterialConfig bsMaterialConfig);

    /**
     * 批量新增物料配置
     *
     * @param bsMaterialConfigList 物料配置集合
     * @return 结果
     */
    int insertBsMaterialConfigBatch(List<BsMaterialConfig> bsMaterialConfigList);

    /**
     * 修改物料配置
     * 
     * @param bsMaterialConfig 物料配置
     * @return 结果
     */
    int updateBsMaterialConfig(BsMaterialConfig bsMaterialConfig);

    /**
     * 批量修改物料配置
     * 
     * @param bsMaterialConfigList 物料配置集合
     * @return 结果
     */
    int updateBsMaterialConfigBatch(List<BsMaterialConfig> bsMaterialConfigList);

    /**
     * 批量删除物料配置
     * 
     * @param ids 需要删除的物料配置主键集合
     * @return 结果
     */
    int deleteBsMaterialConfigByIds(Long[] ids);

    /**
     * 删除物料配置信息
     *
     * @param id 物料配置主键
     * @return 结果
     */
    int deleteBsMaterialConfigById(Long id);

    /**
     * 批量导入物料配置数据（完整版，支持更新已存在数据）
     *
     * @param materialConfigList 物料配置数据列表
     * @param isUpdateSupport 是否更新已存在的物料配置数据
     * @return 结果
     */
    String importMaterialConfigBatch(List<BsMaterialConfig> materialConfigList, Boolean isUpdateSupport);
}
