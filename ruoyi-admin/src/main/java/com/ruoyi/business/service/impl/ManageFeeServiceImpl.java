package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.ManageFee;
import com.ruoyi.business.mapper.ManageFeeMapper;
import com.ruoyi.business.service.IManageFeeService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 管理费用Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class ManageFeeServiceImpl implements IManageFeeService {
    @Resource
    private ManageFeeMapper manageFeeMapper;

    /**
     * 查询管理费用
     * 
     * @param manageFeeId 管理费用主键
     * @return 管理费用
     */
    @Override
    public ManageFee selectManageFeeByManageFeeId(Long manageFeeId) {
        return manageFeeMapper.selectManageFeeByManageFeeId(manageFeeId);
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
     * 新增管理费用
     * 
     * @param manageFee 管理费用
     * @return 结果
     */
    @Override
    public int insertManageFee(ManageFee manageFee) {
        return manageFeeMapper.insertManageFee(manageFee);
    }

    @Transactional
    @Override
    public int insertManageFeeBatch(List<ManageFee> manageFeeList) {
        return StreamUtil.of(manageFeeList)
                .mapToInt(this::insertManageFee)
                .sum();
    }

    /**
     * 修改管理费用
     * 
     * @param manageFee 管理费用
     * @return 结果
     */
    @Override
    public int updateManageFee(ManageFee manageFee) {
        return manageFeeMapper.updateManageFee(manageFee);
    }

    @Transactional
    @Override
    public int updateManageFeeBatch(List<ManageFee> manageFeeList) {
        return StreamUtil.of(manageFeeList)
                .mapToInt(this::updateManageFee)
                .sum();
    }

    /**
     * 批量删除管理费用
     * 
     * @param manageFeeIds 需要删除的管理费用主键
     * @return 结果
     */
    @Override
    public int deleteManageFeeByManageFeeIds(Long[] manageFeeIds) {
        return manageFeeMapper.deleteManageFeeByManageFeeIds(manageFeeIds);
    }

    /**
     * 删除管理费用信息
     * 
     * @param manageFeeId 管理费用主键
     * @return 结果
     */
    @Override
    public int deleteManageFeeByManageFeeId(Long manageFeeId) {
        return manageFeeMapper.deleteManageFeeByManageFeeId(manageFeeId);
    }
}
