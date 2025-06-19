package com.ruoyi.utils;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.constants.BelongType;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.constants.UserDashboardFlag;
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

    public Belong getBelong() {
        Belong result = new Belong();
        SysUser user = SecurityUtils.getLoginUser().getUser();
        SysDept dept = user.getDept();
        if (cacheMap.containsKey(dept.getDeptId())) {
            return cacheMap.get(dept.getDeptId());
        }
        BsEndCustomer endCustomerQuery = new BsEndCustomer();
        endCustomerQuery.setDeptId(dept.getDeptId());
        List<BsEndCustomer> endCustomerList = endCustomerService.selectBsEndCustomerList(endCustomerQuery);
        if (endCustomerList != null && !endCustomerList.isEmpty()) {
            result.setBelongType(BelongType.END_CUSTOMER);
            result.setEndCustomer(endCustomerList.get(0));
            cacheMap.put(dept.getDeptId(), result);
            return result;
        }
        BsAgent agentQuery = new BsAgent();
        agentQuery.setDeptId(dept.getDeptId());
        List<BsAgent> agentList = agentService.selectBsAgentList(agentQuery);
        if (agentList != null && !agentList.isEmpty()) {
            result.setBelongType(BelongType.AGENT);
            result.setAgent(agentList.get(0));
            cacheMap.put(dept.getDeptId(), result);
            return result;
        }
        return null;
    }

    public List<BsDevice> getBelongDeviceList() {
        Belong belong = getBelong();
        if (belong == null) {
            return null;
        }
        BsDevice deviceQuery = new BsDevice();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            deviceQuery.setCustomerId(belong.getEndCustomer().getId());
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            deviceQuery.setAgentId(belong.getAgent().getId());
        }
        return deviceService.selectBsDeviceList(deviceQuery);
    }

    public List<Long> getBelongDeviceIds() {
        Belong belong = getBelong();
        if (belong == null) {
            return null;
        }
        BsDevice deviceQuery = new BsDevice();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            deviceQuery.setCustomerId(belong.getEndCustomer().getId());
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            deviceQuery.setAgentId(belong.getAgent().getId());
        }
        List<Long> deviceIds = deviceService.getBelongDeviceIds(deviceQuery);
        if (deviceIds == null) {
            deviceIds = new ArrayList<>();
        }
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return deviceIds;
    }


    public static void belongSet(IDataBelong data, Belong belong) {
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            data.setCustomerId(belong.getEndCustomer().getId());
            data.setCustomerName(belong.getEndCustomer().getName());
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            data.setAgentId(belong.getAgent().getId());
            data.setAgentName(belong.getAgent().getName());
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
