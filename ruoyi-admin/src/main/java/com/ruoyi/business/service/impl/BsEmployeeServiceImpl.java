package com.ruoyi.business.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.ruoyi.business.domain.BsAgent;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysConfigService;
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
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private ISysConfigService configService;

    /**
     * 查询员工
     *
     * @param id 员工主键
     * @return 员工
     */
    @Transactional
    @Override
    public BsEmployee selectBsEmployeeById(Long id) {
        BsEmployee bsEmployee = bsEmployeeMapper.selectBsEmployeeById(id);
        SysUser sysUser = sysUserMapper.selectUserById(bsEmployee.getUserId());
        BeanUtils.copyBeanProp(bsEmployee, sysUser);
        bsEmployee.setPassword(null);
        return bsEmployee;
    }

    /**
     * 查询员工列表
     *
     * @param bsEmployee 员工
     * @return 员工
     */
    @Override
    public List<BsEmployee> selectBsEmployeeList(BsEmployee bsEmployee) {
        return Optional.ofNullable(bsEmployeeMapper.selectBsEmployeeList(bsEmployee))
                .orElse(Collections.emptyList())
                .stream()
                .peek(obj -> obj.setPassword(null))
                .collect(Collectors.toList());
    }

    /**
     * 新增员工
     *
     * @param bsEmployee 员工
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsEmployee(BsEmployee bsEmployee) {
        if (StringUtils.isNotEmpty(bsEmployee.getPassword())) {
            bsEmployee.setPassword(configService.selectConfigByKey("sys.user.initPassword"));
        }
        bsEmployee.setPassword(SecurityUtils.encryptPassword(bsEmployee.getPassword()));
        sysUserMapper.insertUser(bsEmployee);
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
    @Transactional
    @Override
    public int updateBsEmployee(BsEmployee bsEmployee) {
        if (StringUtils.isNotEmpty(bsEmployee.getPassword())) {
            bsEmployee.setPassword(SecurityUtils.encryptPassword(bsEmployee.getPassword()));
        }
        sysUserMapper.updateUser(bsEmployee);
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
    @Transactional
    @Override
    public int deleteBsEmployeeByIds(Long[] ids) {
        sysUserMapper.deleteUserByIds(ids);
        return bsEmployeeMapper.deleteBsEmployeeByIds(ids);
    }

    /**
     * 删除员工信息
     *
     * @param id 员工主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsEmployeeById(Long id) {
        sysUserMapper.deleteUserById(id);
        return bsEmployeeMapper.deleteBsEmployeeById(id);
    }
}
