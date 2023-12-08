package com.ruoyi.store.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreStorageMapper;
import com.ruoyi.store.domain.StoreStorage;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 入库Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class StoreStorageServiceImpl implements IStoreStorageService {
    @Resource
    private StoreStorageMapper storeStorageMapper;

    /**
     * 查询入库
     * 
     * @param id 入库主键
     * @return 入库
     */
    @Override
    public StoreStorage selectStoreStorageById(Long id) {
        return storeStorageMapper.selectStoreStorageById(id);
    }

    /**
     * 查询入库列表
     * 
     * @param storeStorage 入库
     * @return 入库
     */
    @Override
    public List<StoreStorage> selectStoreStorageList(StoreStorage storeStorage) {
        return storeStorageMapper.selectStoreStorageList(storeStorage);
    }

    /**
     * 新增入库
     * 
     * @param storeStorage 入库
     * @return 结果
     */
    @Override
    public StoreStorage insertStoreStorage(StoreStorage storeStorage) {
        storeStorage.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorage.setCreateTime(DateUtils.getNowDate());
        storeStorage.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorage.setUpdateTime(DateUtils.getNowDate());
        storeStorageMapper.insertStoreStorage(storeStorage);
        return storeStorage;
    }

    /**
     * 修改入库
     * 
     * @param storeStorage 入库
     * @return 结果
     */
    @Override
    public StoreStorage updateStoreStorage(StoreStorage storeStorage) {
        storeStorage.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorage.setUpdateTime(DateUtils.getNowDate());
        storeStorageMapper.updateStoreStorage(storeStorage);
        return storeStorage;
    }

    /**
     * 批量删除入库
     * 
     * @param ids 需要删除的入库主键
     * @return 结果
     */
    @Override
    public int deleteStoreStorageByIds(Long[] ids) {
        return storeStorageMapper.deleteStoreStorageByIds(ids);
    }

    /**
     * 删除入库信息
     * 
     * @param id 入库主键
     * @return 结果
     */
    @Override
    public int deleteStoreStorageById(Long id) {
        return storeStorageMapper.deleteStoreStorageById(id);
    }
}
