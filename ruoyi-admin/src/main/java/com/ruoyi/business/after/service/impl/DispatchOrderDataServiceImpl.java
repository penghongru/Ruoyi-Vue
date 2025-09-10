package com.ruoyi.business.after.service.impl;

import java.math.BigDecimal;
import javax.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.domain.BsFaultBill;
import com.ruoyi.business.after.domain.dto.DispatchOrderDTO;
import com.ruoyi.business.after.mapper.BsRepairBillMapper;
import com.ruoyi.business.after.service.IBsFaultBillService;
import com.ruoyi.business.after.service.IDispatchOrderDataService;
import com.ruoyi.business.after.utils.DispatchOrderCodeGenerator;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.utils.Belong;
import com.ruoyi.constants.BelongType;

/**
 * 派工单数据服务实现类
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Service
public class DispatchOrderDataServiceImpl implements IDispatchOrderDataService {

    private static final Logger log = LoggerFactory.getLogger(DispatchOrderDataServiceImpl.class);

    @Resource
    private BsRepairBillMapper repairBillMapper;

    @Resource
    private IBsFaultBillService faultBillService;

    @Resource
    private DispatchOrderCodeGenerator dispatchOrderCodeGenerator;

    @Resource
    private IBsAgentService agentService;

    @Resource
    private IBsEndCustomerService endCustomerService;

    @Resource
    private IBsDeviceService deviceService;

    @Resource
    private BelongUtil belongUtil;

    // 派工单位常量
    private static final String DISPATCH_UNIT = "深圳市贝腾科技有限公司";

    @Override
    public AjaxResult generateDispatchOrderData(Long repairBillId) {
        try {
            // 验证维修单
            AjaxResult validateResult = validateRepairBillForDispatch(repairBillId);
            if (!validateResult.isSuccess()) {
                return validateResult;
            }

            // 生成派工单数据
            DispatchOrderDTO dispatchOrderDTO = getDispatchOrderDTO(repairBillId);
            if (dispatchOrderDTO == null) {
                return AjaxResult.error("生成派工单数据失败");
            }

            log.info("成功生成维修单[{}]的派工单数据，派工单号：{}", 
                    dispatchOrderDTO.getRepairBillCode(), dispatchOrderDTO.getDispatchOrderCode());

            return AjaxResult.success("生成派工单数据成功", dispatchOrderDTO);

        } catch (Exception e) {
            log.error("生成派工单数据失败，维修单ID：{}", repairBillId, e);
            return AjaxResult.error("生成派工单数据失败：" + e.getMessage());
        }
    }

    @Override
    public DispatchOrderDTO getDispatchOrderDTO(Long repairBillId) {
        try {
            // 获取维修单信息
            BsRepairBill repairBill = repairBillMapper.selectBsRepairBillById(repairBillId);
            if (repairBill == null) {
                log.warn("维修单不存在，ID：{}", repairBillId);
                return null;
            }

            // 获取故障单信息
            BsFaultBill faultBill = null;
            if (repairBill.getFaultBillId() != null) {
                faultBill = faultBillService.selectBsFaultBillById(repairBill.getFaultBillId());
            }

            // 创建派工单DTO
            DispatchOrderDTO dto = new DispatchOrderDTO();

            // 基本信息
            dto.setDispatchTime(repairBill.getDispatchTime());
            dto.setDispatchOrderCode(dispatchOrderCodeGenerator.generateDispatchOrderCodeByRepairBill(repairBill.getCode()));
            dto.setRepairBillCode(repairBill.getCode());
            dto.setApplicantName(repairBill.getCreateBy()); // 维修申请人使用创建人

            // 代理商信息（优先从 belongUtil 获取，备用从维修单获取）
            setAgentInfoFromBelong(dto, repairBill);

            // 客户信息（优先从 belongUtil 获取，备用从维修单获取）
            setCustomerInfoFromBelong(dto, repairBill);

            // 设备信息
            dto.setDeviceModel(getDeviceModel(repairBill.getDeviceId())); // 需要从设备表获取
            dto.setDeviceCode(getDeviceCode(repairBill.getDeviceId())); // 需要从设备表获取
            dto.setDeviceName(repairBill.getDeviceName());

            // 派工信息
            dto.setDispatchSubject(generateDispatchSubject(repairBill, faultBill));
            dto.setIsCharged(determineIsCharged(repairBill));
            dto.setRepairContentType(determineRepairContentType(repairBill));
            dto.setRepairContentDescription(repairBill.getFaultDescription());
            dto.setRepairAmount(BigDecimal.valueOf(repairBill.getRepairAmount()));
            dto.setPaymentMethod(determinePaymentMethod(repairBill));
            dto.setDispatchDescription(generateDispatchDescription(repairBill, faultBill));

            // 执行信息
            dto.setDispatchUnit(DISPATCH_UNIT);
            dto.setRepairEngineerName(repairBill.getRepairEngineerName());

            // 审批信息
            dto.setApproverName(getApproverName(repairBill));
            dto.setFinanceApproverName(getFinanceApproverName(repairBill));

            // 故障单信息
            if (faultBill != null) {
                dto.setFaultBillCode(repairBill.getFaultBillCode());
                dto.setFaultDescription(faultBill.getDescription());
            }

            // 项目信息
            dto.setProjectName(repairBill.getProjectName());

            // 维修信息
            dto.setRepairType(repairBill.getRepairType());
            dto.setUrgencyLevel(determineUrgencyLevel(repairBill));

            return dto;

        } catch (Exception e) {
            log.error("获取派工单数据失败，维修单ID：{}", repairBillId, e);
            return null;
        }
    }

    @Override
    public AjaxResult validateRepairBillForDispatch(Long repairBillId) {
        if (repairBillId == null) {
            return AjaxResult.error("维修单ID不能为空");
        }

        BsRepairBill repairBill = repairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            return AjaxResult.error("维修单不存在");
        }

        // 检查维修单状态是否允许生成派工单
        if (StringUtils.isEmpty(repairBill.getRepairStatus())) {
            return AjaxResult.error("维修单状态异常");
        }

        // 检查必要字段
        if (StringUtils.isEmpty(repairBill.getCode())) {
            return AjaxResult.error("维修单号不能为空");
        }

        if (StringUtils.isEmpty(repairBill.getCustomerName())) {
            return AjaxResult.error("客户名称不能为空");
        }

        return AjaxResult.success("验证通过");
    }

    @Override
    public AjaxResult generateDispatchOrderDataByCode(String repairBillCode) {
        if (StringUtils.isEmpty(repairBillCode)) {
            return AjaxResult.error("维修单编号不能为空");
        }

        try {
            // 根据维修单编号查询维修单
            BsRepairBill queryParam = new BsRepairBill();
            queryParam.setCode(repairBillCode);
            // 这里需要添加根据编号查询的方法，暂时使用列表查询
            // List<BsRepairBill> repairBills = repairBillMapper.selectBsRepairBillList(queryParam);
            // 暂时返回错误，需要实现根据编号查询的方法
            return AjaxResult.error("暂不支持根据维修单编号查询，请使用维修单ID");

        } catch (Exception e) {
            log.error("根据维修单编号生成派工单数据失败，维修单编号：{}", repairBillCode, e);
            return AjaxResult.error("生成派工单数据失败：" + e.getMessage());
        }
    }

    // ==================== 私有辅助方法 ====================

    /**
     * 生成派工主题
     */
    private String generateDispatchSubject(BsRepairBill repairBill, BsFaultBill faultBill) {
        if (faultBill != null && StringUtils.isNotEmpty(faultBill.getDescription())) {
            return faultBill.getDescription();
        }
        if (StringUtils.isNotEmpty(repairBill.getFaultDescription())) {
            return repairBill.getFaultDescription();
        }
        return repairBill.getRepairType() + "维修";
    }

    /**
     * 判断是否收费
     */
    private Boolean determineIsCharged(BsRepairBill repairBill) {
        if ("1".equals(repairBill.getIsCharge())) {
            return true;
        }
        if (repairBill.getRepairAmount() != null && repairBill.getRepairAmount().compareTo(0.0) > 0) {
            return true;
        }
        return false;
    }

    /**
     * 确定维修内容类型
     */
    private String determineRepairContentType(BsRepairBill repairBill) {
        if ("1".equals(repairBill.getIsChangePart())) {
            return "1"; // 更换模芯
        }
        if ("检修".equals(repairBill.getRepairType()) || "技术支持".equals(repairBill.getRepairType())) {
            return "2"; // 检修及技术支持
        }
        return "3"; // 其他
    }

    /**
     * 确定费用收取途径
     */
    private String determinePaymentMethod(BsRepairBill repairBill) {
        // 根据业务规则确定，这里提供默认逻辑
        if ("1".equals(repairBill.getIsShelfLife())) {
            return "3"; // 保质期内，贝腾承担
        }
        return "1"; // 默认业主承担
    }

    /**
     * 生成派工内容描述
     */
    private String generateDispatchDescription(BsRepairBill repairBill, BsFaultBill faultBill) {
        StringBuilder description = new StringBuilder();
        
        if (faultBill != null && StringUtils.isNotEmpty(faultBill.getDescription())) {
            description.append("故障描述：").append(faultBill.getDescription()).append("\n");
        }
        
        if (StringUtils.isNotEmpty(repairBill.getSolveMethod())) {
            description.append("解决方案：").append(repairBill.getSolveMethod()).append("\n");
        }
        
        if (StringUtils.isNotEmpty(repairBill.getRepairType())) {
            description.append("维修类型：").append(repairBill.getRepairType());
        }
        
        return description.toString();
    }

    /**
     * 确定紧急程度
     */
    private String determineUrgencyLevel(BsRepairBill repairBill) {
        // 根据业务规则确定紧急程度，这里提供默认逻辑
        if (repairBill.getRequireArriveTime() != null) {
            // 根据要求到达时间判断紧急程度
            return "普通";
        }
        return "普通";
    }

    // ==================== 数据获取辅助方法 ====================

    /**
     * 设置代理商信息（优先从 belongUtil 获取）
     */
    private void setAgentInfoFromBelong(DispatchOrderDTO dto, BsRepairBill repairBill) {
        try {
            Belong belong = belongUtil.getBelong();
            if (belong != null && BelongType.AGENT.equals(belong.getBelongType())) {
                // 从 belongUtil 获取代理商信息
                BsAgent agent = belong.getAgent();
                if (agent != null) {
                    dto.setAgentName(agent.getName());
                    dto.setAgentContact(StringUtils.isNotEmpty(agent.getChargerName()) ?
                                       agent.getChargerName() : agent.getUserName());
                    dto.setAgentPhone(agent.getPhone());
                    return;
                }
            }

            // 备用：从维修单和代理商表获取
            dto.setAgentName(repairBill.getAgentName());
            dto.setAgentContact(getAgentContact(repairBill.getAgentId()));
            dto.setAgentPhone(getAgentPhone(repairBill.getAgentId()));

        } catch (Exception e) {
            log.warn("设置代理商信息失败", e);
            // 异常时使用维修单中的基本信息
            dto.setAgentName(repairBill.getAgentName());
        }
    }

    /**
     * 设置客户信息（优先从 belongUtil 获取）
     */
    private void setCustomerInfoFromBelong(DispatchOrderDTO dto, BsRepairBill repairBill) {
        try {
            Belong belong = belongUtil.getBelong();
            if (belong != null && BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
                // 从 belongUtil 获取客户信息
                BsEndCustomer endCustomer = belong.getEndCustomer();
                if (endCustomer != null) {
                    dto.setCustomerName(endCustomer.getName());
                    dto.setCustomerContact(StringUtils.isNotEmpty(endCustomer.getChargerName()) ?
                                          endCustomer.getChargerName() : endCustomer.getUserName());
                    dto.setCustomerPhone(endCustomer.getPhone());
                    dto.setCustomerAddress(endCustomer.getAddress());
                    return;
                }
            }

            // 备用：从维修单获取
            dto.setCustomerName(repairBill.getCustomerName());
            dto.setCustomerContact(repairBill.getCustomerContract());
            dto.setCustomerPhone(repairBill.getCustomerContractPhone());
            dto.setCustomerAddress(""); // 项目地址暂时为空，因为没有项目服务

        } catch (Exception e) {
            log.warn("设置客户信息失败", e);
            // 异常时使用维修单中的基本信息
            dto.setCustomerName(repairBill.getCustomerName());
            dto.setCustomerContact(repairBill.getCustomerContract());
            dto.setCustomerPhone(repairBill.getCustomerContractPhone());
        }
    }

    /**
     * 获取代理商联系人
     */
    private String getAgentContact(Long agentId) {
        if (agentId == null) {
            return "";
        }
        try {
            BsAgent agent = agentService.selectBsAgentById(agentId);
            if (agent != null) {
                return StringUtils.isNotEmpty(agent.getChargerName()) ? agent.getChargerName() : agent.getUserName();
            }
        } catch (Exception e) {
            log.warn("获取代理商联系人失败，代理商ID：{}", agentId, e);
        }
        return "";
    }

    /**
     * 获取代理商联系电话
     */
    private String getAgentPhone(Long agentId) {
        if (agentId == null) {
            return "";
        }
        try {
            BsAgent agent = agentService.selectBsAgentById(agentId);
            if (agent != null) {
                return agent.getPhone();
            }
        } catch (Exception e) {
            log.warn("获取代理商联系电话失败，代理商ID：{}", agentId, e);
        }
        return "";
    }

    /**
     * 通过 belongUtil 获取客户地址
     */
    private String getCustomerAddressFromBelong() {
        try {
            Belong belong = belongUtil.getBelong();
            if (belong == null) {
                return "";
            }

            if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
                BsEndCustomer endCustomer = belong.getEndCustomer();
                if (endCustomer != null) {
                    return StringUtils.isNotEmpty(endCustomer.getAddress()) ? endCustomer.getAddress() : "";
                }
            } else if (BelongType.AGENT.equals(belong.getBelongType())) {
                BsAgent agent = belong.getAgent();
                if (agent != null) {
                    return StringUtils.isNotEmpty(agent.getAddress()) ? agent.getAddress() : "";
                }
            }
        } catch (Exception e) {
            log.warn("通过 belongUtil 获取客户地址失败", e);
        }
        return "";
    }



    /**
     * 获取设备型号
     */
    private String getDeviceModel(Long deviceId) {
        if (deviceId == null) {
            return "";
        }
        try {
            BsDevice device = deviceService.selectBsDeviceById(deviceId);
            if (device != null) {
                return device.getModel();
            }
        } catch (Exception e) {
            log.warn("获取设备型号失败，设备ID：{}", deviceId, e);
        }
        return "";
    }

    /**
     * 获取设备编号
     */
    private String getDeviceCode(Long deviceId) {
        if (deviceId == null) {
            return "";
        }
        try {
            BsDevice device = deviceService.selectBsDeviceById(deviceId);
            if (device != null) {
                return device.getCode();
            }
        } catch (Exception e) {
            log.warn("获取设备编号失败，设备ID：{}", deviceId, e);
        }
        return "";
    }

    /**
     * 获取审批人姓名
     */
    private String getApproverName(BsRepairBill repairBill) {
        // 根据审批类型获取审批人
        if ("custom".equals(repairBill.getApprovalType())) {
            // 客户自定义审批流程，需要从审批单获取
            return "待审批";
        } else if ("fixed".equals(repairBill.getApprovalType())) {
            // 固定审批流程，根据当前阶段返回
            String auditStage = repairBill.getAuditStage();
            if ("audit1".equals(auditStage)) {
                return "销售人员";
            } else if ("audit2".equals(auditStage)) {
                return "客服专员";
            } else if ("audit3".equals(auditStage)) {
                return "技术负责人";
            } else if ("audit4".equals(auditStage)) {
                return "生产中心负责人";
            }
        }
        return "";
    }

    /**
     * 获取财务审批人姓名
     */
    private String getFinanceApproverName(BsRepairBill repairBill) {
        // 如果维修费用超过一定金额，需要财务审批
        if (repairBill.getRepairAmount() != null &&
            repairBill.getRepairAmount().compareTo(1000.0) > 0) {
            return "财务人员";
        }
        return "";
    }
}
