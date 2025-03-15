package com.ruoyi.stock.mapper;

import java.util.List;

import com.ruoyi.stock.domain.MaterialList;

/**
 * 材料清单Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface MaterialListMapper {
    /**
     * 查询材料清单
     *
     * @param id 材料清单主键
     * @return 材料清单
     */
    MaterialList selectMaterialListById(Long id);

    /**
     * 查询材料清单列表
     *
     * @param materialList 材料清单
     * @return 材料清单集合
     */
    List<MaterialList> selectMaterialListList(MaterialList materialList);

    /**
     * 新增材料清单
     *
     * @param materialList 材料清单
     * @return 结果
     */
    int insertMaterialList(MaterialList materialList);

    /**
     * 修改材料清单
     *
     * @param materialList 材料清单
     * @return 结果
     */
    int updateMaterialList(MaterialList materialList);

    /**
     * 删除材料清单 - (逻辑删除)
     *
     * @param id 材料清单主键
     * @return 结果
     */
    int deleteMaterialListById(Long id);

    /**
     * 删除材料清单 - (物理删除)
     *
     * @param id 材料清单主键
     * @return 结果
     */
    int deleteMaterialListByIdReal(Long id);

    /**
     * 批量删除材料清单 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteMaterialListByIds(Long[] ids);

    /**
     * 批量删除材料清单 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteMaterialListByIdsReal(Long[] ids);
}
