package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.BsEmployeeMapper;
import com.ruoyi.business.domain.BsEmployee;
import com.ruoyi.business.service.IBsEmployeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 员工Service业务层处理
 *
 * @author hongru
 * @date 2025-02-14
 */
@Service
public class BsEmployeeServiceImpl implements IBsEmployeeService {
    @Resource
    private BsEmployeeMapper bsEmployeeMapper;

    /**
     * 查询员工
     *
     * @param id 员工主键
     * @return 员工
     */
    @Override
    public BsEmployee selectBsEmployeeById(Long id) {
        return bsEmployeeMapper.selectBsEmployeeById(id);
    }

    /**
     * 查询员工列表
     *
     * @param bsEmployee 员工
     * @return 员工
     */
    @Override
    public List<BsEmployee> selectBsEmployeeList(BsEmployee bsEmployee) {
        return bsEmployeeMapper.selectBsEmployeeList(bsEmployee);
    }

    /**
     * 新增员工
     *
     * @param bsEmployee 员工
     * @return 结果
     */
    @Override
    public int insertBsEmployee(BsEmployee bsEmployee) {
        return bsEmployeeMapper.insertBsEmployee(bsEmployee);
    }

    @Transactional
    @Override
    public int insertBsEmployeeBatch(List<BsEmployee> bsEmployeeList) {
        return StreamUtil.of(bsEmployeeList)
                .mapToInt(this::insertBsEmployee)
                .sum();
    }

    /**
     * 修改员工
     *
     * @param bsEmployee 员工
     * @return 结果
     */
    @Override
    public int updateBsEmployee(BsEmployee bsEmployee) {
        return bsEmployeeMapper.updateBsEmployee(bsEmployee);
    }

    @Transactional
    @Override
    public int updateBsEmployeeBatch(List<BsEmployee> bsEmployeeList) {
        return StreamUtil.of(bsEmployeeList)
                .mapToInt(this::updateBsEmployee)
                .sum();
    }

    /**
     * 批量删除员工
     *
     * @param ids 需要删除的员工主键
     * @return 结果
     */
    @Override
    public int deleteBsEmployeeByIds(Long[] ids) {
        return bsEmployeeMapper.deleteBsEmployeeByIds(ids);
    }

    /**
     * 删除员工信息
     *
     * @param id 员工主键
     * @return 结果
     */
    @Override
    public int deleteBsEmployeeById(Long id) {
        return bsEmployeeMapper.deleteBsEmployeeById(id);
    }
}
