package com.ruoyi.finance.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.finance.domain.StoreStorageFeeWrapper;
import com.ruoyi.store.service.IStoreStorageService;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.StoreStorageFeeMapper;
import com.ruoyi.finance.domain.StoreStorageFee;
import com.ruoyi.finance.service.IStoreStorageFeeService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 入库费用Service业务层处理
 *
 * @author hongru
 * @date 2023-12-18
 */
@Service
public class StoreStorageFeeServiceImpl implements IStoreStorageFeeService {
    @Resource
    private StoreStorageFeeMapper storeStorageFeeMapper;

    @Resource
    private IStoreStorageService storeStorageService;

    @Override
    public StoreStorageFeeWrapper wrapper(StoreStorageFee receiveAccountDetail) {
        StoreStorageFeeWrapper wrapper = new StoreStorageFeeWrapper();
        wrapper.copySource(receiveAccountDetail);
        wrapper.setStoreStorageInfo(storeStorageService.wrapper(storeStorageService.selectStoreStorageById(wrapper.getStoreStorageId())));
        return wrapper;
    }

    /**
     * 查询入库费用
     *
     * @param id 入库费用主键
     * @return 入库费用
     */
    @Override
    public StoreStorageFee selectStoreStorageFeeById(Long id) {
        return storeStorageFeeMapper.selectStoreStorageFeeById(id);
    }

    /**
     * 查询入库费用列表
     *
     * @param storeStorageFee 入库费用
     * @return 入库费用
     */
    @Override
    public List<StoreStorageFee> selectStoreStorageFeeList(StoreStorageFee storeStorageFee) {
        return storeStorageFeeMapper.selectStoreStorageFeeList(storeStorageFee);
    }


    /**
     * 查询入库费用列表
     *
     * @param ids
     * @return 入库费用集合
     */
    @Override
    public List<StoreStorageFee> selectStoreStorageFeeListByIds(Long[] ids) {
        return storeStorageFeeMapper.selectStoreStorageFeeListByIds(ids);
    }

    /**
     * 新增入库费用
     *
     * @param storeStorageFee 入库费用
     * @return 结果
     */
    @Override
    public StoreStorageFee insertStoreStorageFee(StoreStorageFee storeStorageFee) {
        storeStorageFee.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageFee.setCreateTime(DateUtils.getNowDate());
        storeStorageFee.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageFee.setUpdateTime(DateUtils.getNowDate());
        storeStorageFeeMapper.insertStoreStorageFee(storeStorageFee);
        return storeStorageFee;
    }

    /**
     * 修改入库费用
     *
     * @param storeStorageFee 入库费用
     * @return 结果
     */
    @Override
    public StoreStorageFee updateStoreStorageFee(StoreStorageFee storeStorageFee) {
        storeStorageFee.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorageFee.setUpdateTime(DateUtils.getNowDate());
        storeStorageFeeMapper.updateStoreStorageFee(storeStorageFee);
        return storeStorageFee;
    }

    /**
     * 批量删除入库费用
     *
     * @param ids 需要删除的入库费用主键
     * @return 结果
     */
    @Override
    public int deleteStoreStorageFeeByIds(Long[] ids) {
        return storeStorageFeeMapper.deleteStoreStorageFeeByIds(ids);
    }

    /**
     * 删除入库费用信息
     *
     * @param id 入库费用主键
     * @return 结果
     */
    @Override
    public int deleteStoreStorageFeeById(Long id) {
        return storeStorageFeeMapper.deleteStoreStorageFeeById(id);
    }
}
