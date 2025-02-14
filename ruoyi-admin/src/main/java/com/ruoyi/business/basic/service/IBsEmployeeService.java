package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsEmployee;

/**
 * 员工Service接口
 * 
 * @author hongru
 * @date 2025-02-14
 */
public interface IBsEmployeeService {
    /**
     * 查询员工
     * 
     * @param id 员工主键
     * @return 员工
     */
    BsEmployee selectBsEmployeeById(Long id);

    /**
     * 查询员工列表
     * 
     * @param bsEmployee 员工
     * @return 员工集合
     */
    List<BsEmployee> selectBsEmployeeList(BsEmployee bsEmployee);

    /**
     * 新增员工
     * 
     * @param bsEmployee 员工
     * @return 结果
     */
    int insertBsEmployee(BsEmployee bsEmployee);

    /**
     * 批量新增员工
     *
     * @param bsEmployeeList 员工集合
     * @return 结果
     */
    int insertBsEmployeeBatch(List<BsEmployee> bsEmployeeList);

    /**
     * 修改员工
     * 
     * @param bsEmployee 员工
     * @return 结果
     */
    int updateBsEmployee(BsEmployee bsEmployee);

    /**
     * 批量修改员工
     * 
     * @param bsEmployeeList 员工集合
     * @return 结果
     */
    int updateBsEmployeeBatch(List<BsEmployee> bsEmployeeList);

    /**
     * 批量删除员工
     * 
     * @param ids 需要删除的员工主键集合
     * @return 结果
     */
    int deleteBsEmployeeByIds(Long[] ids);

    /**
     * 删除员工信息
     * 
     * @param id 员工主键
     * @return 结果
     */
    int deleteBsEmployeeById(Long id);
}
