package com.ruoyi.finance.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.ManageFeeMapper;
import com.ruoyi.finance.domain.ManageFee;
import com.ruoyi.finance.service.IManageFeeService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 管理费用Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-18
 */
@Service
public class ManageFeeServiceImpl implements IManageFeeService {
    @Resource
    private ManageFeeMapper manageFeeMapper;

    /**
     * 查询管理费用
     * 
     * @param id 管理费用主键
     * @return 管理费用
     */
    @Override
    public ManageFee selectManageFeeById(Long id) {
        return manageFeeMapper.selectManageFeeById(id);
    }

    /**
     * 查询管理费用列表
     * 
     * @param manageFee 管理费用
     * @return 管理费用
     */
    @Override
    public List<ManageFee> selectManageFeeList(ManageFee manageFee) {
        return manageFeeMapper.selectManageFeeList(manageFee);
    }


    /**
     * 查询管理费用列表
     *
     * @param  ids
     * @return 管理费用集合
     */
    @Override
    public List<ManageFee> selectManageFeeListByIds(Long[] ids){
        return manageFeeMapper.selectManageFeeListByIds(ids);
    }

    /**
     * 新增管理费用
     * 
     * @param manageFee 管理费用
     * @return 结果
     */
    @Override
    public ManageFee insertManageFee(ManageFee manageFee) {
        manageFee.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        manageFee.setCreateTime(DateUtils.getNowDate());
        manageFee.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        manageFee.setUpdateTime(DateUtils.getNowDate());
        manageFeeMapper.insertManageFee(manageFee);
        return manageFee;
    }

    /**
     * 修改管理费用
     * 
     * @param manageFee 管理费用
     * @return 结果
     */
    @Override
    public ManageFee updateManageFee(ManageFee manageFee) {
        manageFee.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        manageFee.setUpdateTime(DateUtils.getNowDate());
        manageFeeMapper.updateManageFee(manageFee);
        return manageFee;
    }

    /**
     * 批量删除管理费用
     * 
     * @param ids 需要删除的管理费用主键
     * @return 结果
     */
    @Override
    public int deleteManageFeeByIds(Long[] ids) {
        return manageFeeMapper.deleteManageFeeByIds(ids);
    }

    /**
     * 删除管理费用信息
     * 
     * @param id 管理费用主键
     * @return 结果
     */
    @Override
    public int deleteManageFeeById(Long id) {
        return manageFeeMapper.deleteManageFeeById(id);
    }
}
