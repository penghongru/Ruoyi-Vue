package com.ruoyi.store.service.impl;

import java.util.List;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.store.domain.StoreAgreementWrapper;
import com.ruoyi.store.service.IStoreUnitService;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreAgreementMapper;
import com.ruoyi.store.domain.StoreAgreement;
import com.ruoyi.store.service.IStoreAgreementService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 仓储协议Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class StoreAgreementServiceImpl implements IStoreAgreementService {
    @Resource
    private StoreAgreementMapper storeAgreementMapper;

    @Resource
    private ICompanyService companyService;

    @Override
    public StoreAgreementWrapper wrapper(StoreAgreement storeUnit) {
        StoreAgreementWrapper wrapper = new StoreAgreementWrapper();
        wrapper.copySource(storeUnit);
        wrapper.setStoreUnitInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStoreId())));
        return wrapper;
    }

    /**
     * 查询仓储协议
     * 
     * @param id 仓储协议主键
     * @return 仓储协议
     */
    @Override
    public StoreAgreement selectStoreAgreementById(Long id) {
        return storeAgreementMapper.selectStoreAgreementById(id);
    }

    /**
     * 查询仓储协议列表
     * 
     * @param storeAgreement 仓储协议
     * @return 仓储协议
     */
    @Override
    public List<StoreAgreement> selectStoreAgreementList(StoreAgreement storeAgreement) {
        return storeAgreementMapper.selectStoreAgreementList(storeAgreement);
    }

    /**
     * 新增仓储协议
     * 
     * @param storeAgreement 仓储协议
     * @return 结果
     */
    @Override
    public StoreAgreement insertStoreAgreement(StoreAgreement storeAgreement) {
        storeAgreement.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeAgreement.setCreateTime(DateUtils.getNowDate());
        storeAgreement.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeAgreement.setUpdateTime(DateUtils.getNowDate());
        storeAgreementMapper.insertStoreAgreement(storeAgreement);
        return storeAgreement;
    }

    /**
     * 修改仓储协议
     * 
     * @param storeAgreement 仓储协议
     * @return 结果
     */
    @Override
    public StoreAgreement updateStoreAgreement(StoreAgreement storeAgreement) {
        storeAgreement.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeAgreement.setUpdateTime(DateUtils.getNowDate());
        storeAgreementMapper.updateStoreAgreement(storeAgreement);
        return storeAgreement;
    }

    /**
     * 批量删除仓储协议
     * 
     * @param ids 需要删除的仓储协议主键
     * @return 结果
     */
    @Override
    public int deleteStoreAgreementByIds(Long[] ids) {
        return storeAgreementMapper.deleteStoreAgreementByIds(ids);
    }

    /**
     * 删除仓储协议信息
     * 
     * @param id 仓储协议主键
     * @return 结果
     */
    @Override
    public int deleteStoreAgreementById(Long id) {
        return storeAgreementMapper.deleteStoreAgreementById(id);
    }
}
