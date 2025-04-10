package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsMaterial;

/**
 * 组态素材管理Mapper接口
 * 
 * @author hongru
 * @date 2025-04-10
 */
public interface BsMaterialMapper {
    /**
     * 查询组态素材管理
     * 
     * @param id 组态素材管理主键
     * @return 组态素材管理
     */
    BsMaterial selectBsMaterialById(Long id);

    /**
     * 查询组态素材管理列表
     * 
     * @param bsMaterial 组态素材管理
     * @return 组态素材管理集合
     */
    List<BsMaterial> selectBsMaterialList(BsMaterial bsMaterial);

    /**
     * 新增组态素材管理
     * 
     * @param bsMaterial 组态素材管理
     * @return 结果
     */
    int insertBsMaterial(BsMaterial bsMaterial);

    /**
     * 修改组态素材管理
     * 
     * @param bsMaterial 组态素材管理
     * @return 结果
     */
    int updateBsMaterial(BsMaterial bsMaterial);

    /**
     * 删除组态素材管理
     * 
     * @param id 组态素材管理主键
     * @return 结果
     */
    int deleteBsMaterialById(Long id);

    /**
     * 批量删除组态素材管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsMaterialByIds(Long[] ids);
}
