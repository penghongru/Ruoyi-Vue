package com.ruoyi.store.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.store.domain.StoreStorageDetailWrapper;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.transport.service.IFleetService;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreStorageDetailMapper;
import com.ruoyi.store.domain.StoreStorageDetail;
import com.ruoyi.store.service.IStoreStorageDetailService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 入库详情Service业务层处理
 *
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class StoreStorageDetailServiceImpl implements IStoreStorageDetailService {
    @Resource
    private StoreStorageDetailMapper storeStorageDetailMapper;

    @Resource
    private IStoreStorageService storeStorageService;

    @Resource
    private IProductService productService;

    @Resource
    private IFleetService fleetService;

    @Override
    public StoreStorageDetailWrapper wrapper(StoreStorageDetail storeStorageDetail) {
        StoreStorageDetailWrapper wrapper = new StoreStorageDetailWrapper();
        wrapper.copySource(storeStorageDetail);
        wrapper.setFleetInfo(fleetService.wrapper(fleetService.selectFleetById(wrapper.getFleetId())));
        wrapper.setStoreStorageInfo(storeStorageService.wrapper(storeStorageService.selectStoreStorageById(wrapper.getStoreStorageId())));
        wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        return wrapper;
    }

    /**
     * 查询入库详情
     *
     * @param id 入库详情主键
     * @return 入库详情
     */
    @Override
    public StoreStorageDetail selectStoreStorageDetailById(Long id) {
        return storeStorageDetailMapper.selectStoreStorageDetailById(id);
    }

    /**
     * 查询入库详情列表
     *
     * @param storeStorageDetail 入库详情
     * @return 入库详情
     */
    @Override
    public List<StoreStorageDetail> selectStoreStorageDetailList(StoreStorageDetail storeStorageDetail) {
        return storeStorageDetailMapper.selectStoreStorageDetailList(storeStorageDetail);
    }

    /**
     * 新增入库详情
     *
     * @param storeStorageDetail 入库详情
     * @return 结果
     */
    @Override
    public StoreStorageDetail insertStoreStorageDetail(StoreStorageDetail storeStorageDetail) {
        storeStorageDetail.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageDetail.setCreateTime(DateUtils.getNowDate());
        storeStorageDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageDetail.setUpdateTime(DateUtils.getNowDate());
        storeStorageDetailMapper.insertStoreStorageDetail(storeStorageDetail);
        return storeStorageDetail;
    }

    /**
     * 修改入库详情
     *
     * @param storeStorageDetail 入库详情
     * @return 结果
     */
    @Override
    public StoreStorageDetail updateStoreStorageDetail(StoreStorageDetail storeStorageDetail) {
        storeStorageDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageDetail.setUpdateTime(DateUtils.getNowDate());
        storeStorageDetailMapper.updateStoreStorageDetail(storeStorageDetail);
        return storeStorageDetail;
    }

    /**
     * 批量删除入库详情
     *
     * @param ids 需要删除的入库详情主键
     * @return 结果
     */
    @Override
    public int deleteStoreStorageDetailByIds(Long[] ids) {
        return storeStorageDetailMapper.deleteStoreStorageDetailByIds(ids);
    }

    /**
     * 删除入库详情信息
     *
     * @param id 入库详情主键
     * @return 结果
     */
    @Override
    public int deleteStoreStorageDetailById(Long id) {
        return storeStorageDetailMapper.deleteStoreStorageDetailById(id);
    }
}
