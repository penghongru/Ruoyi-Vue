package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.business.basic.mapper.BsEndCustomerMapper;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.constants.SysDeptConstant;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 终端客户Service业务层处理
 *
 * @author hongru
 * @date 2025-04-12
 */
@Service
public class BsEndCustomerServiceImpl implements IBsEndCustomerService {
    @Resource
    private BsEndCustomerMapper bsEndCustomerMapper;

    @Resource
    private ISysDeptService sysDeptService;

    @Resource
    private ISysUserService sysUserService;

    /**
     * 查询终端客户
     *
     * @param id 终端客户主键
     * @return 终端客户
     */
    @Override
    public BsEndCustomer selectBsEndCustomerById(Long id) {
        return bsEndCustomerMapper.selectBsEndCustomerById(id);
    }

    /**
     * 查询终端客户列表
     *
     * @param bsEndCustomer 终端客户
     * @return 终端客户
     */
    @Override
    public List<BsEndCustomer> selectBsEndCustomerList(BsEndCustomer bsEndCustomer) {
        return bsEndCustomerMapper.selectBsEndCustomerList(bsEndCustomer);
    }

    /**
     * 新增终端客户
     *
     * @param bsEndCustomer 终端客户
     * @return 结果
     */
    @Override
    public int insertBsEndCustomer(BsEndCustomer bsEndCustomer) {
        bsEndCustomer.setCode(Seq.getId());
        // 先插入终端客户获取ID
        int result = bsEndCustomerMapper.insertBsEndCustomer(bsEndCustomer);
        // 然后创建关联部门
        if (result > 0) {
            createDept(bsEndCustomer);
            // 更新终端客户的部门信息
            bsEndCustomerMapper.updateBsEndCustomer(bsEndCustomer);
        }
        return result;
    }

    public void createDept(BsEndCustomer customer) {
        if (customer.getId() == null) {
            throw new RuntimeException("终端客户ID不能为空");
        }

        SysDept dept = new SysDept();
        dept.setDeptId(customer.getId()); // 关键：部门ID使用终端客户ID
        dept.setParentId(SysDeptConstant.ROOT_DEPT_ID);
        dept.setDeptName(customer.getName());
        dept.setStatus("0");
        dept.setOrderNum(1);
        sysDeptService.insertDept(dept);
        customer.setDeptId(customer.getId()); // 设置部门ID为终端客户ID
        customer.setDeptName(dept.getDeptName());
    }

    public void updateDept(BsEndCustomer customer) {
        Optional.ofNullable(customer)
                .filter(c -> c.getDeptId() != null)
                .ifPresent(c -> {
                    SysDept dept = new SysDept();
                    dept.setDeptId(c.getDeptId());
                    dept.setDeptName(c.getName());
                    sysDeptService.updateDept(dept);
                });
    }

    public void deleteDept(BsEndCustomer customer) {
        Optional.ofNullable(customer)
                .map(BsEndCustomer::getDeptId)
                .ifPresent(deptId -> {
                    SysDept dept = new SysDept();
                    dept.setDeptId(deptId);
                    sysDeptService.deleteDeptById(deptId);
                });
    }

    public void deleteUser(BsEndCustomer customer) {
        Optional.ofNullable(customer)
                .map(BsEndCustomer::getUserId)
                .ifPresent(sysUserService::deleteUserById);
    }

    @Transactional
    @Override
    public int insertBsEndCustomerBatch(List<BsEndCustomer> bsEndCustomerList) {
        return StreamUtil.of(bsEndCustomerList)
                .mapToInt(this::insertBsEndCustomer)
                .sum();
    }

    /**
     * 修改终端客户
     *
     * @param bsEndCustomer 终端客户
     * @return 结果
     */
    @Override
    public int updateBsEndCustomer(BsEndCustomer bsEndCustomer) {
        updateDept(bsEndCustomer);
        return bsEndCustomerMapper.updateBsEndCustomer(bsEndCustomer);
    }

    @Transactional
    @Override
    public int updateBsEndCustomerBatch(List<BsEndCustomer> bsEndCustomerList) {
        return StreamUtil.of(bsEndCustomerList)
                .mapToInt(this::updateBsEndCustomer)
                .sum();
    }

    /**
     * 批量删除终端客户
     *
     * @param ids 需要删除的终端客户主键
     * @return 结果
     */
    @Override
    public int deleteBsEndCustomerByIds(Long[] ids) {
        for (Long id : ids) {
            Optional.ofNullable(selectBsEndCustomerById(id))
                    .ifPresent(bsEndCustomer -> {
                        deleteDept(bsEndCustomer);
                        deleteUser(bsEndCustomer);
                    });
        }
        return bsEndCustomerMapper.deleteBsEndCustomerByIds(ids);
    }

    /**
     * 删除终端客户信息
     *
     * @param id 终端客户主键
     * @return 结果
     */
    @Override
    public int deleteBsEndCustomerById(Long id) {
        Optional.ofNullable(selectBsEndCustomerById(id))
                .ifPresent(bsEndCustomer -> {
                    deleteDept(bsEndCustomer);
                    deleteUser(bsEndCustomer);
                });
        return bsEndCustomerMapper.deleteBsEndCustomerById(id);
    }
}
