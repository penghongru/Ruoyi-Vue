package com.ruoyi.relation.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.relation.mapper.StorageUnitMapper;
import com.ruoyi.relation.domain.StorageUnit;
import com.ruoyi.relation.service.IStorageUnitService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 仓储单位Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class StorageUnitServiceImpl implements IStorageUnitService {
    @Resource
    private StorageUnitMapper storageUnitMapper;

    /**
     * 查询仓储单位
     * 
     * @param id 仓储单位主键
     * @return 仓储单位
     */
    @Override
    public StorageUnit selectStorageUnitById(Long id) {
        return storageUnitMapper.selectStorageUnitById(id);
    }

    /**
     * 查询仓储单位列表
     * 
     * @param storageUnit 仓储单位
     * @return 仓储单位
     */
    @Override
    public List<StorageUnit> selectStorageUnitList(StorageUnit storageUnit) {
        return storageUnitMapper.selectStorageUnitList(storageUnit);
    }

    /**
     * 新增仓储单位
     * 
     * @param storageUnit 仓储单位
     * @return 结果
     */
    @Override
    public int insertStorageUnit(StorageUnit storageUnit) {
        storageUnit.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storageUnit.setCreateTime(DateUtils.getNowDate());
        storageUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storageUnit.setUpdateTime(DateUtils.getNowDate());
        return storageUnitMapper.insertStorageUnit(storageUnit);
    }

    /**
     * 修改仓储单位
     * 
     * @param storageUnit 仓储单位
     * @return 结果
     */
    @Override
    public int updateStorageUnit(StorageUnit storageUnit) {
        storageUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storageUnit.setUpdateTime(DateUtils.getNowDate());
        return storageUnitMapper.updateStorageUnit(storageUnit);
    }

    /**
     * 批量删除仓储单位
     * 
     * @param ids 需要删除的仓储单位主键
     * @return 结果
     */
    @Override
    public int deleteStorageUnitByIds(Long[] ids) {
        return storageUnitMapper.deleteStorageUnitByIds(ids);
    }

    /**
     * 删除仓储单位信息
     * 
     * @param id 仓储单位主键
     * @return 结果
     */
    @Override
    public int deleteStorageUnitById(Long id) {
        return storageUnitMapper.deleteStorageUnitById(id);
    }
}
