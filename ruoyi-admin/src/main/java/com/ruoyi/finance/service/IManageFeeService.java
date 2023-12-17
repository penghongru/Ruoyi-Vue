package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.ManageFee;

/**
 * 管理费用Service接口
 * 
 * @author hongru
 * @date 2023-12-18
 */
public interface IManageFeeService {
    /**
     * 查询管理费用
     * 
     * @param id 管理费用主键
     * @return 管理费用
     */
     ManageFee selectManageFeeById(Long id);

    /**
     * 查询管理费用列表
     *
     * @param  ids
     * @return 管理费用集合
     */
    List<ManageFee> selectManageFeeListByIds(Long[] ids);

    /**
     * 查询管理费用列表
     * 
     * @param manageFee 管理费用
     * @return 管理费用集合
     */
     List<ManageFee> selectManageFeeList(ManageFee manageFee);

    /**
     * 新增管理费用
     * 
     * @param manageFee 管理费用
     * @return 结果
     */
     ManageFee insertManageFee(ManageFee manageFee);

    /**
     * 修改管理费用
     * 
     * @param manageFee 管理费用
     * @return 结果
     */
     ManageFee updateManageFee(ManageFee manageFee);

    /**
     * 批量删除管理费用
     * 
     * @param ids 需要删除的管理费用主键集合
     * @return 结果
     */
     int deleteManageFeeByIds(Long[] ids);

    /**
     * 删除管理费用信息
     * 
     * @param id 管理费用主键
     * @return 结果
     */
     int deleteManageFeeById(Long id);
}
