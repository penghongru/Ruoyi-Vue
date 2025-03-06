package com.ruoyi.finance.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.mapper.ManageFeeMapper;
import com.ruoyi.finance.domain.ManageFee;
import com.ruoyi.finance.service.IManageFeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 管理费用Service业务层处理
 *
 * @author hongru
 * @date 2025-03-06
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
