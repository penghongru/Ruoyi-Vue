package com.ruoyi.store.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.store.domain.StoreOutboundWrapper;
import com.ruoyi.store.service.IStoreUnitService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreOutboundMapper;
import com.ruoyi.store.domain.StoreOutbound;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 出库Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class StoreOutboundServiceImpl implements IStoreOutboundService {
    @Resource
    private StoreOutboundMapper storeOutboundMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private IStoreUnitService storeUnitService;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Override
    public StoreOutboundWrapper wrapper(StoreOutbound storeStorage) {
        StoreOutboundWrapper wrapper = new StoreOutboundWrapper();
        wrapper.copySource(storeStorage);
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        wrapper.setStoreUnitInfo(storeUnitService.wrapper(storeUnitService.selectStoreUnitById(wrapper.getStoreUnitId())));
        wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getPurchaseOrderId())));
        return wrapper;
    }

    /**
     * 查询出库
     * 
     * @param id 出库主键
     * @return 出库
     */
    @Override
    public StoreOutbound selectStoreOutboundById(Long id) {
        return storeOutboundMapper.selectStoreOutboundById(id);
    }

    /**
     * 查询出库列表
     * 
     * @param storeOutbound 出库
     * @return 出库
     */
    @Override
    public List<StoreOutbound> selectStoreOutboundList(StoreOutbound storeOutbound) {
        return storeOutboundMapper.selectStoreOutboundList(storeOutbound);
    }

    /**
     * 新增出库
     * 
     * @param storeOutbound 出库
     * @return 结果
     */
    @Override
    public StoreOutbound insertStoreOutbound(StoreOutbound storeOutbound) {
        storeOutbound.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutbound.setCreateTime(DateUtils.getNowDate());
        storeOutbound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutbound.setUpdateTime(DateUtils.getNowDate());
        storeOutboundMapper.insertStoreOutbound(storeOutbound);
        return storeOutbound;
    }

    /**
     * 修改出库
     * 
     * @param storeOutbound 出库
     * @return 结果
     */
    @Override
    public StoreOutbound updateStoreOutbound(StoreOutbound storeOutbound) {
        storeOutbound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutbound.setUpdateTime(DateUtils.getNowDate());
        storeOutboundMapper.updateStoreOutbound(storeOutbound);
        return storeOutbound;
    }

    /**
     * 批量删除出库
     * 
     * @param ids 需要删除的出库主键
     * @return 结果
     */
    @Override
    public int deleteStoreOutboundByIds(Long[] ids) {
        return storeOutboundMapper.deleteStoreOutboundByIds(ids);
    }

    /**
     * 删除出库信息
     * 
     * @param id 出库主键
     * @return 结果
     */
    @Override
    public int deleteStoreOutboundById(Long id) {
        return storeOutboundMapper.deleteStoreOutboundById(id);
    }
}
