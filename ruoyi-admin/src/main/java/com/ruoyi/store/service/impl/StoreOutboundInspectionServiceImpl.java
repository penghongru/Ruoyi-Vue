package com.ruoyi.store.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.store.domain.StoreOutboundInspectionWrapper;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreOutboundInspectionMapper;
import com.ruoyi.store.domain.StoreOutboundInspection;
import com.ruoyi.store.service.IStoreOutboundInspectionService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 出库质检Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class StoreOutboundInspectionServiceImpl implements IStoreOutboundInspectionService {
    @Resource
    private StoreOutboundInspectionMapper storeOutboundInspectionMapper;
    @Resource
    private IStoreOutboundService storeOutboundService;

    @Resource
    private ISysUserService sysUserService;

    @Override
    public StoreOutboundInspectionWrapper wrapper(StoreOutboundInspection storeOutboundInspection) {
        StoreOutboundInspectionWrapper wrapper = new StoreOutboundInspectionWrapper();
        wrapper.copySource(storeOutboundInspection);
        wrapper.setStoreOutboundInfo(storeOutboundService.wrapper(storeOutboundService.selectStoreOutboundById(wrapper.getStoreOutboundId())));
        wrapper.setGibberellaPrincipalInfo(sysUserService.selectUserById(wrapper.getGibberellaPrincipal()));
        return wrapper;
    }

    /**
     * 查询出库质检
     * 
     * @param id 出库质检主键
     * @return 出库质检
     */
    @Override
    public StoreOutboundInspection selectStoreOutboundInspectionById(Long id) {
        return storeOutboundInspectionMapper.selectStoreOutboundInspectionById(id);
    }

    /**
     * 查询出库质检列表
     * 
     * @param storeOutboundInspection 出库质检
     * @return 出库质检
     */
    @Override
    public List<StoreOutboundInspection> selectStoreOutboundInspectionList(StoreOutboundInspection storeOutboundInspection) {
        return storeOutboundInspectionMapper.selectStoreOutboundInspectionList(storeOutboundInspection);
    }

    /**
     * 新增出库质检
     * 
     * @param storeOutboundInspection 出库质检
     * @return 结果
     */
    @Override
    public StoreOutboundInspection insertStoreOutboundInspection(StoreOutboundInspection storeOutboundInspection) {
        storeOutboundInspection.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutboundInspection.setCreateTime(DateUtils.getNowDate());
        storeOutboundInspection.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutboundInspection.setUpdateTime(DateUtils.getNowDate());
        storeOutboundInspectionMapper.insertStoreOutboundInspection(storeOutboundInspection);
        return storeOutboundInspection;
    }

    /**
     * 修改出库质检
     * 
     * @param storeOutboundInspection 出库质检
     * @return 结果
     */
    @Override
    public StoreOutboundInspection updateStoreOutboundInspection(StoreOutboundInspection storeOutboundInspection) {
        storeOutboundInspection.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutboundInspection.setUpdateTime(DateUtils.getNowDate());
        storeOutboundInspectionMapper.updateStoreOutboundInspection(storeOutboundInspection);
        return storeOutboundInspection;
    }

    /**
     * 批量删除出库质检
     * 
     * @param ids 需要删除的出库质检主键
     * @return 结果
     */
    @Override
    public int deleteStoreOutboundInspectionByIds(Long[] ids) {
        return storeOutboundInspectionMapper.deleteStoreOutboundInspectionByIds(ids);
    }

    /**
     * 删除出库质检信息
     * 
     * @param id 出库质检主键
     * @return 结果
     */
    @Override
    public int deleteStoreOutboundInspectionById(Long id) {
        return storeOutboundInspectionMapper.deleteStoreOutboundInspectionById(id);
    }
}
