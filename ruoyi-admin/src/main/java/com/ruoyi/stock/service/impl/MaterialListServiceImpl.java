package com.ruoyi.stock.service.impl;

import java.util.List;

import com.ruoyi.common.utils.uuid.Seq;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.stock.mapper.MaterialListMapper;
import com.ruoyi.stock.domain.MaterialList;
import com.ruoyi.stock.domain.wrapper.MaterialListWrapper;
import com.ruoyi.stock.service.IMaterialListService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 材料清单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class MaterialListServiceImpl extends BaseService<MaterialListWrapper> implements IMaterialListService {
    @Resource
    private MaterialListMapper materialListMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        MaterialList query = new MaterialList();
        query.setCode(code);
        return Optional.of(query)
                .map(materialListMapper::selectMaterialListList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public MaterialListWrapper wrapper(MaterialList materialList) {
        MaterialListWrapper wrapper = new MaterialListWrapper(materialList);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(MaterialListWrapper wrapper, ServiceFunction<MaterialListWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询材料清单
     *
     * @param id 材料清单主键
     * @return 材料清单
     */
    @Override
    public MaterialListWrapper selectMaterialListById(Long id) {
        return this.wrapper(materialListMapper.selectMaterialListById(id));
    }

    /**
     * 查询材料清单列表
     *
     * @param materialList 材料清单
     * @return 材料清单
     */
    @Override
    public List<MaterialList> selectMaterialListList(MaterialList materialList) {
        return materialListMapper.selectMaterialListList(materialList);
    }

    /**
     * 新增材料清单
     *
     * @param materialList 材料清单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertMaterialList(MaterialListWrapper materialList) {
        materialList.setTenantId(getTenantId());
        materialList.setCode(Seq.getId("ML"));
        return this.addRel(materialList, materialListMapper::insertMaterialList);
    }

    @Transactional
    @Override
    public int insertMaterialListBatch(List<MaterialListWrapper> materialListList) {
        return StreamUtil.of(materialListList)
                .mapToInt(this::insertMaterialList)
                .sum();
    }

    /**
     * 修改材料清单
     *
     * @param materialList 材料清单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateMaterialList(MaterialListWrapper materialList) {
        this.deleteRel(materialList.getId());
        materialList.setVersion(materialList.getVersion() + 1);
        return checkVersion(this.addRel(materialList, materialListMapper::updateMaterialList));
    }

    /**
     * 修改材料清单 不包含子表数据
     *
     * @param materialList 材料清单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateMaterialListOrigin(MaterialListWrapper materialList) {
        materialList.setVersion(materialList.getVersion() + 1);
        return checkVersion(materialListMapper.updateMaterialList(materialList));
    }

    @Transactional
    @Override
    public int updateMaterialListBatch(List<MaterialListWrapper> materialListList) {
        return StreamUtil.of(materialListList)
                .mapToInt(this::updateMaterialList)
                .sum();
    }

    /**
     * 批量删除材料清单 - (逻辑删除)
     *
     * @param ids 需要删除的材料清单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteMaterialListByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return materialListMapper.deleteMaterialListByIds(ids);
    }

    /**
     * 批量删除材料清单 - (物理删除)
     *
     * @param ids 需要删除的材料清单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteMaterialListByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return materialListMapper.deleteMaterialListByIdsReal(ids);
    }

    /**
     * 删除材料清单信息 - (逻辑删除)
     *
     * @param id 材料清单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteMaterialListById(Long id) {
        this.deleteRel(id);
        return materialListMapper.deleteMaterialListById(id);
    }

    /**
     * 删除材料清单信息 - (物理删除)
     *
     * @param id 材料清单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteMaterialListByIdReal(Long id) {
        this.deleteRel(id);
        return materialListMapper.deleteMaterialListByIdReal(id);
    }
}
