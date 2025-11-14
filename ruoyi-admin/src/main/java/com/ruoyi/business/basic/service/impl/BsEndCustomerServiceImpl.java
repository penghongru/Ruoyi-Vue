package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.business.basic.mapper.BsEndCustomerMapper;
import com.ruoyi.business.basic.mapper.BsAgentMapper;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.business.device.mapper.BsDeviceMapper;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.constants.SysDeptConstant;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.ISysConfigService;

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
    private BsAgentMapper bsAgentMapper;

    @Resource
    private BsDeviceMapper bsDeviceMapper;

    @Resource
    private ISysDeptService sysDeptService;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private ISysConfigService configService;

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
    @Transactional
    public int insertBsEndCustomer(BsEndCustomer bsEndCustomer) {
        // 检查手机号是否已被其他终端客户或代理商使用
        checkPhoneUnique(bsEndCustomer.getPhone(), null);

        bsEndCustomer.setCode(Seq.getId());

        // 为终端客户分配指定范围内的ID（2000000000-2999999999）
        Long customerId = generateUniqueCustomerId();
        bsEndCustomer.setId(customerId);

        // 自动填充销售人员信息（从所属渠道伙伴获取）
        autoFillSalesInfo(bsEndCustomer);

        // 插入终端客户
        int result = bsEndCustomerMapper.insertBsEndCustomer(bsEndCustomer);
        // 然后创建关联部门和系统用户
        if (result > 0) {
            createDept(bsEndCustomer);
            createUser(bsEndCustomer);
            // 更新终端客户的部门和用户信息
            bsEndCustomerMapper.updateBsEndCustomer(bsEndCustomer);
        }
        return result;
    }

    public void createDept(BsEndCustomer customer) {
        if (customer.getId() == null) {
            throw new RuntimeException("终端客户ID不能为空");
        }

        // 检查部门是否已存在
        SysDept existingDept = sysDeptService.selectDeptById(customer.getId());

        if (existingDept != null) {
            // 部门已存在，更新部门信息
            existingDept.setDeptName(customer.getName());
            existingDept.setStatus("0"); // 确保部门状态为正常
            sysDeptService.updateDept(existingDept);
            customer.setDeptId(existingDept.getDeptId());
            customer.setDeptName(existingDept.getDeptName());
        } else {
            // 部门不存在，创建新部门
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
    }

    public void createUser(BsEndCustomer customer) {
        if (customer.getId() == null) {
            throw new RuntimeException("终端客户ID不能为空");
        }

        if (customer.getDeptId() == null) {
            throw new RuntimeException("终端客户部门ID不能为空");
        }

        // 检查用户是否已存在
        SysUser existingUser = sysUserService.selectUserById(customer.getId());

        if (existingUser != null) {
            // 用户已存在，更新用户信息
            existingUser.setUserName(customer.getPhone()); // 更新用户名
            existingUser.setNickName(customer.getName()); // 更新昵称
            existingUser.setDeptId(customer.getDeptId()); // 更新部门
            existingUser.setPhonenumber(customer.getPhone() != null ? customer.getPhone() : ""); // 更新手机号
            existingUser.setStatus("0"); // 确保用户状态为正常
            sysUserService.updateUser(existingUser);
            customer.setUserId(existingUser.getUserId());
            customer.setUserName(existingUser.getUserName());
        } else {
            // 用户不存在，创建新用户
            SysUser user = new SysUser();
            user.setUserId(customer.getId()); // 用户ID使用终端客户ID
            user.setUserName(customer.getPhone()); // 用户名使用联系电话
            user.setNickName(customer.getName()); // 昵称使用终端客户名称
            user.setDeptId(customer.getDeptId()); // 关联部门
            user.setEmail(""); // 邮箱为空
            user.setPhonenumber(customer.getPhone() != null ? customer.getPhone() : ""); // 手机号
            user.setSex("0"); // 性别：0男 1女 2未知
            user.setStatus("0"); // 状态：0正常 1停用
            user.setUserType("00"); // 用户类型：00系统用户

            // 获取系统默认密码
            String defaultPassword = configService.selectConfigByKey("sys.user.initPassword");
            user.setPassword(SecurityUtils.encryptPassword(defaultPassword));

            // 插入用户
            sysUserService.insertUser(user);

            // 设置终端客户的用户信息
            customer.setUserId(user.getUserId()); // 使用创建后的用户ID
            customer.setUserName(user.getUserName()); // 使用创建后的用户名
        }
    }

    /**
     * 生成终端客户的唯一ID
     * 终端客户ID范围：2000000000-2999999999
     * 渠道伙伴ID范围：1000000000-1999999999
     * 老系统数据：保持原有大数值不变
     */
    private Long generateUniqueCustomerId() {
        // 查询终端客户ID范围内的最大ID
        Long maxCustomerId = bsEndCustomerMapper.selectMaxCustomerIdInRange(2000000000L, 2999999999L);

        // 查询用户表中该范围内的最大ID(因为用户ID使用终端客户ID)
        Long maxUserId = sysUserService.selectMaxUserIdInRange(2000000000L, 2999999999L);

        // 取两者中的较大值,确保生成的ID不会与现有用户冲突
        Long maxId = maxCustomerId;
        if (maxUserId != null && (maxId == null || maxUserId > maxId)) {
            maxId = maxUserId;
        }

        // 如果没有数据，从2000000000开始
        if (maxId == null || maxId < 2000000000L) {
            return 2000000000L;
        }

        // 如果已有数据，在最大ID基础上+1
        return maxId + 1;
    }

    public void updateDept(BsEndCustomer customer) {
        Optional.ofNullable(customer)
                .filter(c -> c.getDeptId() != null)
                .ifPresent(c -> {
                    SysDept dept = sysDeptService.selectDeptById(c.getDeptId());
                    if (dept != null) {
                        // 只更新部门名称，保持其他字段不变
                        dept.setDeptName(c.getName()); // 同步终端客户名称到部门名称
                        // 确保 parentId 不为空（updateDept 方法需要）
                        if (dept.getParentId() == null) {
                            dept.setParentId(SysDeptConstant.ROOT_DEPT_ID);
                        }
                        sysDeptService.updateDept(dept);
                        // 更新终端客户的部门名称字段
                        c.setDeptName(c.getName());
                    }
                });
    }

    public void updateUser(BsEndCustomer customer) {
        Optional.ofNullable(customer)
                .filter(c -> c.getUserId() != null)
                .ifPresent(c -> {
                    SysUser user = sysUserService.selectUserById(c.getUserId());
                    if (user != null) {
                        user.setUserName(c.getPhone()); // 同步联系电话到用户名
                        user.setNickName(c.getName()); // 同步终端客户名称到昵称
                        user.setPhonenumber(c.getPhone() != null ? c.getPhone() : ""); // 同步手机号
                        sysUserService.updateUser(user);
                        // 更新终端客户的用户名称字段
                        c.setUserName(c.getPhone());
                    }
                });
    }

    public void deleteDept(BsEndCustomer customer) {
        Optional.ofNullable(customer)
                .map(BsEndCustomer::getDeptId)
                .ifPresent(deptId -> {
                    // 先删除部门下的所有用户
                    deleteDeptUsers(deptId);
                    // 再删除部门
                    sysDeptService.deleteDeptById(deptId);
                });
    }

    public void deleteUser(BsEndCustomer customer) {
        Optional.ofNullable(customer)
                .map(BsEndCustomer::getUserId)
                .ifPresent(sysUserService::deleteUserById);
    }

    /**
     * 删除部门下的所有用户
     */
    private void deleteDeptUsers(Long deptId) {
        if (deptId != null) {
            // 查询部门下的所有用户
            SysUser userQuery = new SysUser();
            userQuery.setDeptId(deptId);
            List<SysUser> users = sysUserService.selectUserList(userQuery);

            // 删除所有用户
            for (SysUser user : users) {
                sysUserService.deleteUserById(user.getUserId());
            }
        }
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
    @Transactional
    public int updateBsEndCustomer(BsEndCustomer bsEndCustomer) {
        // 检查手机号是否已被其他终端客户或代理商使用
        checkPhoneUnique(bsEndCustomer.getPhone(), bsEndCustomer.getId());

        // 先同步更新部门和用户信息（这会设置 deptName 和 userName）
        updateDept(bsEndCustomer); // 同步更新部门信息
        updateUser(bsEndCustomer); // 同步更新用户信息

        // 然后更新终端客户基本信息（包括同步后的 deptName 和 userName）
        int result = bsEndCustomerMapper.updateBsEndCustomer(bsEndCustomer);

        return result;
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
    @Transactional
    public int deleteBsEndCustomerByIds(Long[] ids) {
        for (Long id : ids) {
            Optional.ofNullable(selectBsEndCustomerById(id))
                    .ifPresent(bsEndCustomer -> {
                        deleteDept(bsEndCustomer); // 删除部门及部门下所有用户
                        deleteUser(bsEndCustomer); // 删除关联的系统管理用户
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
    @Transactional
    public int deleteBsEndCustomerById(Long id) {
        Optional.ofNullable(selectBsEndCustomerById(id))
                .ifPresent(bsEndCustomer -> {
                    deleteDept(bsEndCustomer); // 删除部门及部门下所有用户
                    deleteUser(bsEndCustomer); // 删除关联的系统管理用户
                });
        return bsEndCustomerMapper.deleteBsEndCustomerById(id);
    }

    @Override
    public boolean containsCustomer(Long deptId) {
        return bsEndCustomerMapper.countByDeptId(deptId) > 0;
    }

    /**
     * 检查手机号是否已被其他终端客户或代理商使用
     *
     * @param phone 手机号
     * @param excludeId 排除的ID（编辑时排除自己，新增时传null）
     */
    private void checkPhoneUnique(String phone, Long excludeId) {
        if (StringUtils.isEmpty(phone)) {
            return;
        }

        // 检查是否有其他终端客户使用了这个手机号
        BsEndCustomer queryCustomer = new BsEndCustomer();
        queryCustomer.setPhone(phone);
        List<BsEndCustomer> customers = bsEndCustomerMapper.selectBsEndCustomerList(queryCustomer);

        for (BsEndCustomer customer : customers) {
            // 排除自己
            if (excludeId != null && customer.getId().equals(excludeId)) {
                continue;
            }
            throw new ServiceException("手机号 " + phone + " 已被终端客户【" + customer.getName() + "】使用，不能重复配置");
        }

        // 检查是否有代理商使用了这个手机号
        BsAgent queryAgent = new BsAgent();
        queryAgent.setPhone(phone);
        List<BsAgent> agents = bsAgentMapper.selectBsAgentList(queryAgent);

        if (!agents.isEmpty()) {
            BsAgent agent = agents.get(0);
            throw new ServiceException("手机号 " + phone + " 已被代理商【" + agent.getName() + "】使用，不能重复配置");
        }
    }

    /**
     * 自动填充终端客户的销售人员信息
     * 从所属渠道伙伴获取销售人员信息
     *
     * @param bsEndCustomer 终端客户
     */
    private void autoFillSalesInfo(BsEndCustomer bsEndCustomer) {
        // 如果已经有销售人员信息，不自动填充
        if (bsEndCustomer.getSalesId() != null) {
            return;
        }

        // 从所属渠道伙伴获取销售人员信息
        if (bsEndCustomer.getAgentId() != null) {
            BsAgent agent = bsAgentMapper.selectBsAgentById(bsEndCustomer.getAgentId());
            if (agent != null && agent.getSalesId() != null) {
                bsEndCustomer.setSalesId(agent.getSalesId());
                bsEndCustomer.setSalesName(agent.getSalesName());
            }
        }
    }

    /**
     * 同步终端客户的销售人员信息到下级设备
     *
     * @param customerId 终端客户ID
     * @return 影响的记录数
     */
    @Override
    @Transactional
    public int syncSalesToDevices(Long customerId) {
        // 查询终端客户信息
        BsEndCustomer customer = selectBsEndCustomerById(customerId);
        if (customer == null) {
            throw new ServiceException("终端客户不存在");
        }

        Long salesId = customer.getSalesId();
        String salesName = customer.getSalesName();

        // 更新终端客户下所有设备的销售人员
        return bsDeviceMapper.updateSalesByCustomerId(customerId, salesId, salesName);
    }
}
