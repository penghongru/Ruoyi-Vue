package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsEmployee;

/**
 * 员工Mapper接口
 * 
 * @author hongru
 * @date 2025-02-14
 */
public interface BsEmployeeMapper {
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
     * 修改员工
     * 
     * @param bsEmployee 员工
     * @return 结果
     */
    int updateBsEmployee(BsEmployee bsEmployee);

    /**
     * 删除员工
     * 
     * @param id 员工主键
     * @return 结果
     */
    int deleteBsEmployeeById(Long id);

    /**
     * 批量删除员工
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsEmployeeByIds(Long[] ids);
}
