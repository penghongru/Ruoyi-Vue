package com.ruoyi.store.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.store.domain.StoreOutboundDetailWrapper;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreStorageService;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreOutboundDetailMapper;
import com.ruoyi.store.domain.StoreOutboundDetail;
import com.ruoyi.store.service.IStoreOutboundDetailService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 出库详情Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class StoreOutboundDetailServiceImpl implements IStoreOutboundDetailService {
    @Resource
    private StoreOutboundDetailMapper storeOutboundDetailMapper;

    @Resource
    private IStoreStorageService storeStorageService;

    @Resource
    private IStoreOutboundService storeOutboundService;

    @Resource
    private IProductService productService;


    @Override
    public StoreOutboundDetailWrapper wrapper(StoreOutboundDetail storeOutboundDetail) {
        StoreOutboundDetailWrapper wrapper = new StoreOutboundDetailWrapper();
        wrapper.copySource(storeOutboundDetail);
        wrapper.setStoreStorageInfo(storeStorageService.wrapper(storeStorageService.selectStoreStorageById(wrapper.getStoreStorageId())));
        wrapper.setStoreOutboundInfo(storeOutboundService.wrapper(storeOutboundService.selectStoreOutboundById(wrapper.getStoreOutboundId())));
        wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        return wrapper;
    }

    /**
     * 查询出库详情
     * 
     * @param id 出库详情主键
     * @return 出库详情
     */
    @Override
    public StoreOutboundDetail selectStoreOutboundDetailById(Long id) {
        return storeOutboundDetailMapper.selectStoreOutboundDetailById(id);
    }

    /**
     * 查询出库详情列表
     * 
     * @param storeOutboundDetail 出库详情
     * @return 出库详情
     */
    @Override
    public List<StoreOutboundDetail> selectStoreOutboundDetailList(StoreOutboundDetail storeOutboundDetail) {
        return storeOutboundDetailMapper.selectStoreOutboundDetailList(storeOutboundDetail);
    }

    /**
     * 新增出库详情
     * 
     * @param storeOutboundDetail 出库详情
     * @return 结果
     */
    @Override
    public StoreOutboundDetail insertStoreOutboundDetail(StoreOutboundDetail storeOutboundDetail) {
        storeOutboundDetail.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutboundDetail.setCreateTime(DateUtils.getNowDate());
        storeOutboundDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutboundDetail.setUpdateTime(DateUtils.getNowDate());
        storeOutboundDetailMapper.insertStoreOutboundDetail(storeOutboundDetail);
        return storeOutboundDetail;
    }

    /**
     * 修改出库详情
     * 
     * @param storeOutboundDetail 出库详情
     * @return 结果
     */
    @Override
    public StoreOutboundDetail updateStoreOutboundDetail(StoreOutboundDetail storeOutboundDetail) {
        storeOutboundDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutboundDetail.setUpdateTime(DateUtils.getNowDate());
        storeOutboundDetailMapper.updateStoreOutboundDetail(storeOutboundDetail);
        return storeOutboundDetail;
    }

    /**
     * 批量删除出库详情
     * 
     * @param ids 需要删除的出库详情主键
     * @return 结果
     */
    @Override
    public int deleteStoreOutboundDetailByIds(Long[] ids) {
        return storeOutboundDetailMapper.deleteStoreOutboundDetailByIds(ids);
    }

    /**
     * 删除出库详情信息
     * 
     * @param id 出库详情主键
     * @return 结果
     */
    @Override
    public int deleteStoreOutboundDetailById(Long id) {
        return storeOutboundDetailMapper.deleteStoreOutboundDetailById(id);
    }
}
