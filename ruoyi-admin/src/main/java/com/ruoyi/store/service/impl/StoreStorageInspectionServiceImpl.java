package com.ruoyi.store.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.store.domain.StoreStorageInspectionWrapper;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreStorageInspectionMapper;
import com.ruoyi.store.domain.StoreStorageInspection;
import com.ruoyi.store.service.IStoreStorageInspectionService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 入库质检Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class StoreStorageInspectionServiceImpl implements IStoreStorageInspectionService {
    @Resource
    private StoreStorageInspectionMapper storeStorageInspectionMapper;

    @Resource
    private IStoreStorageService storeStorageService;

    @Resource
    private ISysUserService sysUserService;

    @Override
    public StoreStorageInspectionWrapper wrapper(StoreStorageInspection storeStorageInspection) {
        StoreStorageInspectionWrapper wrapper = new StoreStorageInspectionWrapper();
        wrapper.copySource(storeStorageInspection);
        wrapper.setStoreStorageInfo(storeStorageService.wrapper(storeStorageService.selectStoreStorageById(wrapper.getStoreStorageId())));
        wrapper.setGibberellaPrincipalInfo(sysUserService.selectUserById(wrapper.getGibberellaPrincipal()));
        return wrapper;
    }

    /**
     * 查询入库质检
     * 
     * @param id 入库质检主键
     * @return 入库质检
     */
    @Override
    public StoreStorageInspection selectStoreStorageInspectionById(Long id) {
        return storeStorageInspectionMapper.selectStoreStorageInspectionById(id);
    }

    /**
     * 查询入库质检列表
     * 
     * @param storeStorageInspection 入库质检
     * @return 入库质检
     */
    @Override
    public List<StoreStorageInspection> selectStoreStorageInspectionList(StoreStorageInspection storeStorageInspection) {
        return storeStorageInspectionMapper.selectStoreStorageInspectionList(storeStorageInspection);
    }

    /**
     * 新增入库质检
     * 
     * @param storeStorageInspection 入库质检
     * @return 结果
     */
    @Override
    public StoreStorageInspection insertStoreStorageInspection(StoreStorageInspection storeStorageInspection) {
        storeStorageInspection.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageInspection.setCreateTime(DateUtils.getNowDate());
        storeStorageInspection.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageInspection.setUpdateTime(DateUtils.getNowDate());
        storeStorageInspectionMapper.insertStoreStorageInspection(storeStorageInspection);
        return storeStorageInspection;
    }

    /**
     * 修改入库质检
     * 
     * @param storeStorageInspection 入库质检
     * @return 结果
     */
    @Override
    public StoreStorageInspection updateStoreStorageInspection(StoreStorageInspection storeStorageInspection) {
        storeStorageInspection.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageInspection.setUpdateTime(DateUtils.getNowDate());
        storeStorageInspectionMapper.updateStoreStorageInspection(storeStorageInspection);
        return storeStorageInspection;
    }

    /**
     * 批量删除入库质检
     * 
     * @param ids 需要删除的入库质检主键
     * @return 结果
     */
    @Override
    public int deleteStoreStorageInspectionByIds(Long[] ids) {
        return storeStorageInspectionMapper.deleteStoreStorageInspectionByIds(ids);
    }

    /**
     * 删除入库质检信息
     * 
     * @param id 入库质检主键
     * @return 结果
     */
    @Override
    public int deleteStoreStorageInspectionById(Long id) {
        return storeStorageInspectionMapper.deleteStoreStorageInspectionById(id);
    }
}
