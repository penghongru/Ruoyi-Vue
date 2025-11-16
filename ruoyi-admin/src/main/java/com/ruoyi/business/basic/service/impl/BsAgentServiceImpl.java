package com.ruoyi.business.basic.service.impl;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.mapper.BsAgentMapper;
import com.ruoyi.business.basic.mapper.BsEndCustomerMapper;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.device.mapper.BsDeviceMapper;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.SysDeptConstant;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 代理商Service业务层处理
 *
 * @author hongru
 * @date 2025-04-11
 */
@Service
public class BsAgentServiceImpl implements IBsAgentService {
    @Resource
    private BsAgentMapper bsAgentMapper;
    @Resource
    private BsEndCustomerMapper endCustomerMapper;
    @Resource
    private BsDeviceMapper bsDeviceMapper;
    @Resource
    private ISysDeptService sysDeptService;
    @Resource
    private ISysUserService sysUserService;
    @Resource
    private ISysConfigService configService;

    /**
     * 查询代理商
     *
     * @param id 代理商主键
     * @return 代理商
     */
    @Override
    public BsAgent selectBsAgentById(Long id) {
        return bsAgentMapper.selectBsAgentById(id);
    }

    /**
     * 查询代理商列表
     *
     * @param bsAgent 代理商
     * @return 代理商
     */
    @Override
    public List<BsAgent> selectBsAgentList(BsAgent bsAgent) {
        return bsAgentMapper.selectBsAgentList(bsAgent);
    }

    /**
     * 新增代理商
     *
     * @param bsAgent 代理商
     * @return 结果
     */
    @Override
    @Transactional
    public int insertBsAgent(BsAgent bsAgent) {
        // 检查手机号是否已被其他代理商或终端客户使用
        checkPhoneUnique(bsAgent.getPhone(), null);

        bsAgent.setCode(Seq.getId());

        // 为渠道伙伴分配指定范围内的ID（1000000000-1999999999）
        Long agentId = generateUniqueAgentId();
        bsAgent.setId(agentId);

        // 插入代理商
        int result = bsAgentMapper.insertBsAgent(bsAgent);
        // 然后创建关联部门和系统用户
        if (result > 0) {
            createDept(bsAgent);
            createUser(bsAgent);
            // 更新代理商的部门和用户信息
            bsAgentMapper.updateBsAgent(bsAgent);
        }
        return result;
    }

    public void createDept(BsAgent agent) {
        SysDept dept = new SysDept();
        dept.setParentId(SysDeptConstant.ROOT_DEPT_ID);
        dept.setDeptName(agent.getName());
        dept.setStatus("0");
        dept.setOrderNum(1);
        sysDeptService.insertDept(dept);
        agent.setDeptId(dept.getDeptId());
        agent.setDeptName(dept.getDeptName());
    }

    public void createUser(BsAgent agent) {
        if (agent.getId() == null) {
            throw new RuntimeException("代理商ID不能为空");
        }

        if (agent.getDeptId() == null) {
            throw new RuntimeException("代理商部门ID不能为空");
        }

        SysUser user = new SysUser();
        user.setUserId(agent.getId()); // 用户ID使用代理商ID
        user.setUserName(agent.getPhone()); // 用户名使用联系电话
        user.setNickName(agent.getName()); // 昵称使用代理商名称
        user.setDeptId(agent.getDeptId()); // 关联部门
        user.setEmail(""); // 邮箱为空
        user.setPhonenumber(agent.getPhone() != null ? agent.getPhone() : ""); // 手机号
        user.setSex("0"); // 性别：0男 1女 2未知
        user.setStatus("0"); // 状态：0正常 1停用
        user.setUserType("00"); // 用户类型：00系统用户

        // 获取系统默认密码
        String defaultPassword = configService.selectConfigByKey("sys.user.initPassword");
        user.setPassword(SecurityUtils.encryptPassword(defaultPassword));

        // 插入用户
        sysUserService.insertUser(user);

        // 设置代理商的用户信息
        agent.setUserId(user.getUserId()); // 使用创建后的用户ID
        agent.setUserName(user.getUserName()); // 使用创建后的用户名
    }

    /**
     * 生成渠道伙伴的唯一ID
     * 渠道伙伴ID范围：1000000000-1999999999
     */
    private Long generateUniqueAgentId() {
        // 查询渠道伙伴ID范围内的最大ID
        Long maxAgentId = bsAgentMapper.selectMaxAgentIdInRange(1000000000L, 1999999999L);

        // 查询用户表中该范围内的最大ID(因为用户ID使用代理商ID)
        Long maxUserId = sysUserService.selectMaxUserIdInRange(1000000000L, 1999999999L);

        // 取两者中的较大值,确保生成的ID不会与现有用户冲突
        Long maxId = maxAgentId;
        if (maxUserId != null && (maxId == null || maxUserId > maxId)) {
            maxId = maxUserId;
        }

        // 如果没有数据，从1000000000开始
        if (maxId == null || maxId < 1000000000L) {
            return 1000000000L;
        }

        // 如果已有数据，在最大ID基础上+1
        return maxId + 1;
    }

    public void updateDept(BsAgent agent) {
        Optional.ofNullable(agent)
                .filter(a -> a.getDeptId() != null)
                .ifPresent(a -> {
                    SysDept dept = sysDeptService.selectDeptById(a.getDeptId());
                    if (dept != null) {
                        dept.setDeptName(a.getName()); // 同步代理商名称到部门名称
                        sysDeptService.updateDept(dept);
                        // 更新代理商的部门名称字段
                        a.setDeptName(a.getName());
                    }
                });
    }

    public void updateUser(BsAgent agent) {
        Optional.ofNullable(agent)
                .filter(a -> a.getUserId() != null)
                .ifPresent(a -> {
                    SysUser user = sysUserService.selectUserById(a.getUserId());
                    if (user != null) {
                        user.setUserName(a.getPhone()); // 同步联系电话到用户名
                        user.setNickName(a.getName()); // 同步代理商名称到昵称
                        user.setPhonenumber(a.getPhone() != null ? a.getPhone() : ""); // 同步手机号
                        sysUserService.updateUser(user);
                        // 更新代理商的用户名称字段
                        a.setUserName(a.getPhone());
                    }
                });
    }

    public void deleteDept(BsAgent agent) {
        Optional.ofNullable(agent)
                .map(BsAgent::getDeptId)
                .ifPresent(deptId -> {
                    // 先删除部门下的所有用户
                    deleteDeptUsers(deptId);
                    // 再删除部门
                    sysDeptService.deleteDeptById(deptId);
                });
    }

    public void deleteUser(BsAgent agent) {
        Optional.ofNullable(agent)
                .map(BsAgent::getUserId)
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
    public int insertBsAgentBatch(List<BsAgent> bsAgentList) {
        return StreamUtil.of(bsAgentList)
                .mapToInt(this::insertBsAgent)
                .sum();
    }

    /**
     * 修改代理商
     *
     * @param bsAgent 代理商
     * @return 结果
     */
    @Override
    @Transactional
    public int updateBsAgent(BsAgent bsAgent) {
        // 检查手机号是否已被其他代理商或终端客户使用
        checkPhoneUnique(bsAgent.getPhone(), bsAgent.getId());

        // 先更新代理商基本信息
        int result = bsAgentMapper.updateBsAgent(bsAgent);

        // 然后同步更新部门和用户信息
        if (result > 0) {
            updateDept(bsAgent); // 同步更新部门信息
            updateUser(bsAgent); // 同步更新用户信息
        }

        return result;
    }

    @Transactional
    @Override
    public int updateBsAgentBatch(List<BsAgent> bsAgentList) {
        return StreamUtil.of(bsAgentList)
                .mapToInt(this::updateBsAgent)
                .sum();
    }

    /**
     * 批量删除代理商
     *
     * @param ids 需要删除的代理商主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteBsAgentByIds(Long[] ids) {
        for (Long id : ids) {
            Optional.ofNullable(selectBsAgentById(id))
                    .ifPresent(bsAgent -> {
                        deleteDept(bsAgent); // 删除部门及部门下所有用户
                        deleteUser(bsAgent); // 删除关联的系统管理用户
                    });
        }
        return bsAgentMapper.deleteBsAgentByIds(ids);
    }

    /**
     * 删除代理商信息
     *
     * @param id 代理商主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteBsAgentById(Long id) {
        Optional.ofNullable(selectBsAgentById(id))
                .ifPresent(bsAgent -> {
                    deleteDept(bsAgent); // 删除部门及部门下所有用户
                    deleteUser(bsAgent); // 删除关联的系统管理用户
                });
        return bsAgentMapper.deleteBsAgentById(id);
    }

    @Override
    public boolean containsAgent(Long deptId) {
        return bsAgentMapper.countAgentByDeptId(deptId) > 0;
    }

    /**
     * 检查手机号是否已被其他代理商或终端客户使用
     *
     * @param phone 手机号
     * @param excludeId 排除的ID（编辑时排除自己，新增时传null）
     */
    private void checkPhoneUnique(String phone, Long excludeId) {
        if (StringUtils.isEmpty(phone)) {
            return;
        }

        // 检查是否有其他代理商使用了这个手机号
        BsAgent queryAgent = new BsAgent();
        queryAgent.setPhone(phone);
        List<BsAgent> agents = bsAgentMapper.selectBsAgentList(queryAgent);

        for (BsAgent agent : agents) {
            // 排除自己
            if (excludeId != null && agent.getId().equals(excludeId)) {
                continue;
            }
            throw new ServiceException("手机号 " + phone + " 已被代理商【" + agent.getName() + "】使用，不能重复配置");
        }

        // 检查是否有终端客户使用了这个手机号
        BsEndCustomer queryCustomer = new BsEndCustomer();
        queryCustomer.setPhone(phone);
        List<BsEndCustomer> customers = endCustomerMapper.selectBsEndCustomerList(queryCustomer);

        if (!customers.isEmpty()) {
            BsEndCustomer customer = customers.get(0);
            throw new ServiceException("手机号 " + phone + " 已被终端客户【" + customer.getName() + "】使用，不能重复配置");
        }
    }

    /**
     * 同步渠道伙伴的销售人员信息到下级数据
     * 包括：直属设备、终端客户、终端客户的设备
     *
     * @param agentId 渠道伙伴ID
     * @return 影响的记录数
     */
    @Override
    @Transactional
    public int syncSalesToChildren(Long agentId) {
        // 查询渠道伙伴信息
        BsAgent agent = selectBsAgentById(agentId);
        if (agent == null) {
            throw new ServiceException("渠道伙伴不存在");
        }

        Long salesId = agent.getSalesId();
        String salesName = agent.getSalesName();

        int totalCount = 0;

        // 1. 更新直属设备的销售人员（customer_id为空的设备）
        int directDeviceCount = bsDeviceMapper.updateSalesByAgentId(agentId, salesId, salesName);
        totalCount += directDeviceCount;

        // 2. 更新终端客户的销售人员
        int customerCount = endCustomerMapper.updateSalesByAgentId(agentId, salesId, salesName);
        totalCount += customerCount;

        // 3. 更新终端客户下的设备的销售人员（包括customer_id不为空的设备）
        int customerDeviceCount = bsDeviceMapper.updateSalesByAgentIdIncludeCustomer(agentId, salesId, salesName);
        // 减去直属设备数量，避免重复计数
        totalCount += (customerDeviceCount - directDeviceCount);

        return totalCount;
    }
}
