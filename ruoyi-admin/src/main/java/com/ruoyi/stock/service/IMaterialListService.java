package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.stock.domain.MaterialList;
import com.ruoyi.stock.domain.wrapper.MaterialListWrapper;

/**
 * 材料清单Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IMaterialListService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取材料清单包装数据
     *
     * @return
     */
    MaterialListWrapper wrapper(MaterialList materialList);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(MaterialListWrapper wrapper, ServiceFunction<MaterialListWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询材料清单
     *
     * @param id 材料清单主键
     * @return 材料清单
     */
    MaterialListWrapper selectMaterialListById(Long id);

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
    int insertMaterialList(MaterialListWrapper materialList);

    /**
     * 批量新增材料清单
     *
     * @param materialListList 材料清单集合
     * @return 结果
     */
    int insertMaterialListBatch(List<MaterialListWrapper> materialListList);

    /**
     * 修改材料清单
     *
     * @param materialList 材料清单
     * @return 结果
     */
    int updateMaterialList(MaterialListWrapper materialList);

    /**
     * 修改材料清单 不包含子表数据
     *
     * @param materialList 材料清单
     * @return 结果
     */
    int updateMaterialListOrigin(MaterialListWrapper materialList);

    /**
     * 批量修改材料清单
     *
     * @param materialListList 材料清单集合
     * @return 结果
     */
    int updateMaterialListBatch(List<MaterialListWrapper> materialListList);

    /**
     * 批量删除材料清单 - (逻辑删除)
     *
     * @param ids 需要删除的材料清单主键集合
     * @return 结果
     */
    int deleteMaterialListByIds(Long[] ids);

    /**
     * 批量删除材料清单 - (物理删除)
     *
     * @param ids 需要删除的材料清单主键集合
     * @return 结果
     */
    int deleteMaterialListByIdsReal(Long[] ids);

    /**
     * 删除材料清单信息 - (逻辑删除)
     *
     * @param id 材料清单主键
     * @return 结果
     */
    int deleteMaterialListById(Long id);

    /**
     * 删除材料清单信息 - (物理删除)
     *
     * @param id 材料清单主键
     * @return 结果
     */
    int deleteMaterialListByIdReal(Long id);
}
