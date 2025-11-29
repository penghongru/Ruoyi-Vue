package com.ruoyi.utils;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.constants.BelongType;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.constants.UserDashboardFlag;
import com.ruoyi.common.utils.IDataBelong;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;

@Component
public class BelongUtil {
    @Resource
    private IBsEndCustomerService endCustomerService;
    @Resource
    private IBsAgentService agentService;
    @Resource
    private IBsDeviceService deviceService;

    private static final Map<Long,Belong> cacheMap = new HashMap<>();

    public String getUserDashboardFlag() {
        Long customerId = null;
        Long agentId = null;
        if (SecurityUtils.getDeptId() == SpecialUser.ADMIN_ID) {
            return UserDashboardFlag.MANAGE;
        }
        Belong belong = getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        if (customerId != null) {
            return Optional.ofNullable(endCustomerService.selectBsEndCustomerById(customerId)).map(BsEndCustomer::getFlag).orElse(UserDashboardFlag.NONE);
        }
        if (agentId != null) {
            return UserDashboardFlag.AGENT;
        }
        return UserDashboardFlag.NONE;

    }

    /**
     * 获取当前用户的归属信息
     *
     * @return Belong 对象，永远不会返回 null
     *         - 终端客户用户：belongType = END_CUSTOMER
     *         - 代理商用户：belongType = AGENT
     *         - 系统用户（无租户归属）：belongType = SYSTEM
     */
    public Belong getBelong() {
        Belong result = new Belong();
        SysUser user = SecurityUtils.getLoginUser().getUser();
        SysDept dept = user.getDept();

        // 检查缓存
        if (cacheMap.containsKey(dept.getDeptId())) {
            return cacheMap.get(dept.getDeptId());
        }

        // 查询终端客户
        BsEndCustomer endCustomerQuery = new BsEndCustomer();
        endCustomerQuery.setDeptId(dept.getDeptId());
        List<BsEndCustomer> endCustomerList = endCustomerService.selectBsEndCustomerList(endCustomerQuery);
        if (endCustomerList != null && !endCustomerList.isEmpty()) {
            result.setBelongType(BelongType.END_CUSTOMER);
            result.setEndCustomer(endCustomerList.get(0));
            cacheMap.put(dept.getDeptId(), result);
            return result;
        }

        // 查询代理商
        BsAgent agentQuery = new BsAgent();
        agentQuery.setDeptId(dept.getDeptId());
        List<BsAgent> agentList = agentService.selectBsAgentList(agentQuery);
        if (agentList != null && !agentList.isEmpty()) {
            result.setBelongType(BelongType.AGENT);
            result.setAgent(agentList.get(0));
            cacheMap.put(dept.getDeptId(), result);
            return result;
        }

        // 系统用户（无租户归属）
        result.setBelongType(BelongType.SYSTEM);
        cacheMap.put(dept.getDeptId(), result);
        return result;
    }

    public List<BsDevice> getBelongDeviceList() {
        Belong belong = getBelong();
        BsDevice deviceQuery = new BsDevice();

        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            deviceQuery.setCustomerId(belong.getEndCustomer().getId());
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            deviceQuery.setAgentId(belong.getAgent().getId());
        }
        // 系统用户：不设置任何过滤条件，查询所有设备

        return deviceService.selectBsDeviceList(deviceQuery);
    }

    public List<Long> getBelongDeviceIds() {
        Belong belong = getBelong();
        BsDevice deviceQuery = new BsDevice();

        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            deviceQuery.setCustomerId(belong.getEndCustomer().getId());
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            deviceQuery.setAgentId(belong.getAgent().getId());
        }
        // 系统用户：不设置任何过滤条件，查询所有设备

        List<Long> deviceIds = deviceService.getBelongDeviceIds(deviceQuery);
        if (deviceIds == null) {
            deviceIds = new ArrayList<>();
        }
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return deviceIds;
    }


    /**
     * 根据归属信息设置数据的租户字段
     *
     * @param data 需要设置租户信息的数据对象
     * @param belong 归属信息
     */
    public static void belongSet(IDataBelong data, Belong belong) {
        if (belong == null) {
            // 兼容旧代码：如果 belong 为 null，不做任何处理
            return;
        }

        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            // 终端客户用户：设置 customerId 和 customerName
            data.setCustomerId(belong.getEndCustomer().getId());
            data.setCustomerName(belong.getEndCustomer().getName());
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            // 代理商用户：设置 agentId 和 agentName
            data.setAgentId(belong.getAgent().getId());
            data.setAgentName(belong.getAgent().getName());
        }
        // 系统用户（BelongType.SYSTEM）：不设置任何租户信息
    }

    /**
     * 应用数据权限过滤
     * - 管理员：不做任何过滤，可查看所有数据
     * - 终端客户/渠道伙伴用户：按租户过滤，只能查看自己公司/渠道的数据
     * - 系统用户（内部员工）：按销售人员过滤，只能查看自己负责的终端客户/渠道伙伴的数据
     *
     * @param data 需要设置权限过滤的数据对象
     */
    public void applyDataPermission(IDataBelong data) {
        // 管理员不做任何过滤
        if (SecurityUtils.getDeptId() != null && SecurityUtils.getDeptId().equals(SpecialUser.ADMIN_ID)) {
            return;
        }

        // 获取用户归属信息
        Belong belong = getBelong();

        if (BelongType.SYSTEM.equals(belong.getBelongType())) {
            // 系统用户（内部员工）：按销售人员过滤
            data.setSalesUserId(SecurityUtils.getUserId());
        } else {
            // 终端客户/渠道伙伴用户：按租户过滤
            belongSet(data, belong);
        }
    }

    public List<Long> getBelongBIDeviceIds() {
        String dashboardFlag = getUserDashboardFlag();
        List<Long> deviceIds = new ArrayList<>();
        if (UserDashboardFlag.AGENT.equals(dashboardFlag)) {
            deviceIds.addAll(deviceService.getBelongBIDeviceIds(getBelong().getAgent().getId()));
        } else if (UserDashboardFlag.MANAGE.equals(dashboardFlag)) {
            deviceIds.addAll(deviceService.getBelongBIDeviceIds(null));
        } else {
            throw new ServiceException("当前用户类型无权获取该接口数据");
        }
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return deviceIds;
    }
}
