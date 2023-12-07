package com.ruoyi.store.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreUnitMapper;
import com.ruoyi.store.domain.StoreUnit;
import com.ruoyi.store.service.IStoreUnitService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 仓储单位Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class StoreUnitServiceImpl implements IStoreUnitService {
    @Resource
    private StoreUnitMapper storeUnitMapper;

    /**
     * 查询仓储单位
     * 
     * @param id 仓储单位主键
     * @return 仓储单位
     */
    @Override
    public StoreUnit selectStoreUnitById(Long id) {
        return storeUnitMapper.selectStoreUnitById(id);
    }

    /**
     * 查询仓储单位列表
     * 
     * @param storeUnit 仓储单位
     * @return 仓储单位
     */
    @Override
    public List<StoreUnit> selectStoreUnitList(StoreUnit storeUnit) {
        return storeUnitMapper.selectStoreUnitList(storeUnit);
    }

    /**
     * 新增仓储单位
     * 
     * @param storeUnit 仓储单位
     * @return 结果
     */
    @Override
    public StoreUnit insertStoreUnit(StoreUnit storeUnit) {
        storeUnit.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeUnit.setCreateTime(DateUtils.getNowDate());
        storeUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeUnit.setUpdateTime(DateUtils.getNowDate());
        storeUnitMapper.insertStoreUnit(storeUnit);
        return storeUnit;
    }

    /**
     * 修改仓储单位
     * 
     * @param storeUnit 仓储单位
     * @return 结果
     */
    @Override
    public StoreUnit updateStoreUnit(StoreUnit storeUnit) {
        storeUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeUnit.setUpdateTime(DateUtils.getNowDate());
        storeUnitMapper.updateStoreUnit(storeUnit);
        return storeUnit;
    }

    /**
     * 批量删除仓储单位
     * 
     * @param ids 需要删除的仓储单位主键
     * @return 结果
     */
    @Override
    public int deleteStoreUnitByIds(Long[] ids) {
        return storeUnitMapper.deleteStoreUnitByIds(ids);
    }

    /**
     * 删除仓储单位信息
     * 
     * @param id 仓储单位主键
     * @return 结果
     */
    @Override
    public int deleteStoreUnitById(Long id) {
        return storeUnitMapper.deleteStoreUnitById(id);
    }
}
