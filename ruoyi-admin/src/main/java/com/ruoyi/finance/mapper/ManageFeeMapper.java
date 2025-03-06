package com.ruoyi.finance.mapper;

import java.util.List;
import com.ruoyi.finance.domain.ManageFee;

/**
 * 管理费用Mapper接口
 * 
 * @author hongru
 * @date 2025-03-06
 */
public interface ManageFeeMapper {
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
    int insertManageFee(ManageFee manageFee);

    /**
     * 修改管理费用
     * 
     * @param manageFee 管理费用
     * @return 结果
     */
    int updateManageFee(ManageFee manageFee);

    /**
     * 删除管理费用
     * 
     * @param id 管理费用主键
     * @return 结果
     */
    int deleteManageFeeById(Long id);

    /**
     * 批量删除管理费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteManageFeeByIds(Long[] ids);
}
