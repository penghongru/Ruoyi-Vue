package com.ruoyi.store.service.impl;

import java.util.List;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.store.domain.StoreStorageWrapper;
import com.ruoyi.store.service.IStoreUnitService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.service.IFleetService;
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
 * @date 2023-12-19
 */
@Service
public class StoreStorageServiceImpl implements IStoreStorageService {
    @Resource
    private StoreStorageMapper storeStorageMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private IProductService productService;

    @Override
    public StoreStorageWrapper wrapper(StoreStorage storeStorage) {
        StoreStorageWrapper wrapper = new StoreStorageWrapper();
        wrapper.copySource(storeStorage);
        wrapper.setGibberellaPrincipalInfo(userService.selectUserById(wrapper.getGibberellaPrincipal()));
        wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        wrapper.setFleetInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getFleetId())));
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        wrapper.setStoreUnitInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStoreUnitId())));
        wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getPurchaseOrderId())));
        return wrapper;
    }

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
     * 查询入库列表
     *
     * @param  ids
     * @return 入库集合
     */
    @Override
    public List<StoreStorage> selectStoreStorageListByIds(Long[] ids){
        return storeStorageMapper.selectStoreStorageListByIds(ids);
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
