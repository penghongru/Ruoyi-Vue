package com.ruoyi.store.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.store.domain.*;
import com.ruoyi.store.service.*;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreUnitMapper;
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

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISysUserService userService;

    @Override
    public StoreUnitWrapper wrapper(StoreUnit storeUnit) {
        StoreUnitWrapper wrapper = appendixService.wrapper(storeUnit, new StoreUnitWrapper());
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        return wrapper;
    }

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
    public StoreUnitWrapper insertStoreUnit(StoreUnitWrapper storeUnit) {
        storeUnit.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeUnit.setCreateTime(DateUtils.getNowDate());
        storeUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeUnit.setUpdateTime(DateUtils.getNowDate());
        storeUnitMapper.insertStoreUnit(storeUnit);
        appendixService.insertAppendixList(storeUnit);
        return storeUnit;
    }

    /**
     * 修改仓储单位
     * 
     * @param storeUnit 仓储单位
     * @return 结果
     */
    @Override
    public StoreUnitWrapper updateStoreUnit(StoreUnitWrapper storeUnit) {
        storeUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeUnit.setUpdateTime(DateUtils.getNowDate());
        storeUnitMapper.updateStoreUnit(storeUnit);
        appendixService.updateAppendixList(storeUnit);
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
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectStoreUnitById(id)));
        }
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
        appendixService.deleteAppendixList(wrapper(selectStoreUnitById(id)));
        return storeUnitMapper.deleteStoreUnitById(id);
    }
}
