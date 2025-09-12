package com.ruoyi.business.after.service.impl;

import java.util.Collections;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import com.ruoyi.common.core.domain.entity.SysRole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.ruoyi.business.after.service.IApprovalPermissionService;
import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.mapper.BsRepairBillMapper;
import com.ruoyi.business.after.mapper.BsPartRequestBillMapper;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.service.ISysUserService;

/**
 * 审批权限判断服务实现类
 * 
 * @author system
 * @date 2025-01-15
 */
@Service
public class ApprovalPermissionServiceImpl implements IApprovalPermissionService {

    private static final Logger log = LoggerFactory.getLogger(ApprovalPermissionServiceImpl.class);

    @Resource
    private BsRepairBillMapper bsRepairBillMapper;

    @Resource
    private BsPartRequestBillMapper bsPartRequestBillMapper;

    @Resource
    private IBsDeviceService bsDeviceService;

    @Resource
    private ISysUserService sysUserService;

    // 维修单审批阶段常量
    private static final String REPAIR_AUDIT_STAGE_1 = "audit1";
    private static final String REPAIR_AUDIT_STAGE_2 = "audit2";
    private static final String REPAIR_AUDIT_STAGE_3 = "audit3";
    private static final String REPAIR_AUDIT_STAGE_4 = "audit4";

    // 配件申请单审批阶段常量
    private static final String PART_SALES_REVIEW = "sales_review";
    private static final String PART_SERVICE_REVIEW = "service_review";
    private static final String PART_FINANCE_REVIEW = "finance_review";
    private static final String PART_WAREHOUSE_OUT = "warehouse_out";

    // 角色权限字符常量
    private static final String ROLE_CUSTOMER_SERVICE_SPECIALIST = "customer_service_pecialist";
    private static final String ROLE_PRODUCTION_ASSISTANT = "production_assistant";
    private static final String ROLE_PRODUCTION_MANAGER = "production_manager";
    private static final String ROLE_FINANCE_MANAGER = "finance_manager";
    private static final String ROLE_PART_STORAGE_MANAGE = "part_storage_manage";

    @Override
    public boolean canApproveRepairBill(Long repairBillId, String auditStage) {
        try {
            if (repairBillId == null || StringUtils.isEmpty(auditStage)) {
                return false;
            }

            // 获取维修单信息
            BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
            if (repairBill == null) {
                return false;
            }

            // 根据审批阶段判断权限
            switch (auditStage) {
                case REPAIR_AUDIT_STAGE_1:
                    // 审核1: 设备归属的销售联系人
                    return isDeviceSalesContact(repairBill.getDeviceId());
                    
                case REPAIR_AUDIT_STAGE_2:
                    // 审核2: 客服专员
                    return hasRolePermission(ROLE_CUSTOMER_SERVICE_SPECIALIST);
                    
                case REPAIR_AUDIT_STAGE_3:
                    // 审核3: 生产助理
                    return hasRolePermission(ROLE_PRODUCTION_ASSISTANT);
                    
                case REPAIR_AUDIT_STAGE_4:
                    // 审核4: 生产中心负责人
                    return hasRolePermission(ROLE_PRODUCTION_MANAGER);
                    
                default:
                    return false;
            }
        } catch (Exception e) {
            log.error("判断维修单审批权限失败，维修单ID: {}, 审批阶段: {}", repairBillId, auditStage, e);
            return false;
        }
    }

    @Override
    public boolean canApprovePartRequestBill(Long partRequestBillId, String approvalStage) {
        try {
            if (partRequestBillId == null || StringUtils.isEmpty(approvalStage)) {
                return false;
            }

            // 获取配件申请单信息
            BsPartRequestBill partRequestBill = bsPartRequestBillMapper.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                return false;
            }

            // 根据审批阶段判断权限
            switch (approvalStage) {
                case PART_SALES_REVIEW:
                    // 审核1: 设备归属的销售联系人
                    return isDeviceSalesContact(partRequestBill.getDeviceId());
                    
                case PART_SERVICE_REVIEW:
                    // 审核2: 客服专员
                    return hasRolePermission(ROLE_CUSTOMER_SERVICE_SPECIALIST);
                    
                case PART_FINANCE_REVIEW:
                    // 审核3: 财务经理
                    return hasRolePermission(ROLE_FINANCE_MANAGER);
                    
                case PART_WAREHOUSE_OUT:
                    // 审核4: 配件库管
                    return hasRolePermission(ROLE_PART_STORAGE_MANAGE);
                    
                default:
                    return false;
            }
        } catch (Exception e) {
            log.error("判断配件申请单审批权限失败，配件申请单ID: {}, 审批阶段: {}", partRequestBillId, approvalStage, e);
            return false;
        }
    }

    @Override
    public boolean hasRolePermission(String roleKey) {
        try {
            if (StringUtils.isEmpty(roleKey)) {
                return false;
            }

            // 获取当前用户
            SysUser currentUser = SecurityUtils.getLoginUser().getUser();
            if (currentUser == null) {
                return false;
            }
            // 判断用户是否有指定角色
            return Optional.ofNullable(currentUser).map(SysUser::getRoles)
                    .orElse(Collections.emptyList())
                    .stream()
                    .map(SysRole::getRoleKey)
                    .collect(Collectors.toSet())
                    .contains(roleKey);
        } catch (Exception e) {
            log.error("判断角色权限失败，角色: {}", roleKey, e);
            return false;
        }
    }

    @Override
    public boolean isDeviceSalesContact(Long deviceId) {
        try {
            if (deviceId == null) {
                return false;
            }

            // 获取设备信息
            BsDevice device = bsDeviceService.selectBsDeviceById(deviceId);
            if (device == null) {
                return false;
            }

            // 获取当前用户
            SysUser currentUser = SecurityUtils.getLoginUser().getUser();
            if (currentUser == null) {
                return false;
            }

            // 判断当前用户是否为该设备的销售联系人
            return Objects.equals(currentUser.getUserId(), device.getSalesId());
        } catch (Exception e) {
            log.error("判断设备销售联系人失败，设备ID: {}", deviceId, e);
            return false;
        }
    }
}
