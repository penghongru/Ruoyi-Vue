package com.ruoyi.business.after.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.constants.BelongType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.domain.BsPartRequestBillDetail;
import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.domain.BsFaultBill;
import com.ruoyi.business.after.domain.dto.PartRequestOrderDTO;
import com.ruoyi.business.after.domain.dto.PartRequestItemDTO;
import com.ruoyi.business.after.service.IPartRequestOrderDataService;
import com.ruoyi.business.after.service.IBsPartRequestBillService;
import com.ruoyi.business.after.service.IBsPartRequestBillStatusService;
import com.ruoyi.business.after.service.IBsRepairBillService;
import com.ruoyi.business.after.service.IBsFaultBillService;
import com.ruoyi.business.after.utils.PartRequestOrderCodeGenerator;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.utils.Belong;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StringUtils;

/**
 * 配件申请单数据服务实现类
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Service
public class PartRequestOrderDataServiceImpl implements IPartRequestOrderDataService {

    private static final Logger log = LoggerFactory.getLogger(PartRequestOrderDataServiceImpl.class);

    @Resource
    private IBsPartRequestBillService partRequestBillService;

    @Resource
    private IBsPartRequestBillStatusService partRequestBillStatusService;

    @Resource
    private IBsRepairBillService repairBillService;

    @Resource
    private IBsFaultBillService faultBillService;

    @Resource
    private IBsDeviceService deviceService;

    @Resource
    private IBsAgentService agentService;

    @Resource
    private IBsEndCustomerService endCustomerService;

    @Resource
    private PartRequestOrderCodeGenerator partRequestOrderCodeGenerator;

    @Resource
    private BelongUtil belongUtil;

    @Override
    public AjaxResult generatePartRequestOrderData(Long partRequestBillId) {
        try {
            if (partRequestBillId == null) {
                return AjaxResult.error("配件申请单ID不能为空");
            }

            PartRequestOrderDTO partRequestOrderData = assemblePartRequestOrderData(partRequestBillId);
            if (partRequestOrderData == null) {
                return AjaxResult.error("配件申请单不存在或数据异常");
            }

            return AjaxResult.success("配件申请单数据生成成功", partRequestOrderData);

        } catch (Exception e) {
            log.error("生成配件申请单数据失败，配件申请单ID：{}", partRequestBillId, e);
            return AjaxResult.error("生成配件申请单数据失败：" + e.getMessage());
        }
    }

    @Override
    public AjaxResult generatePartRequestOrderDataByCode(String partRequestBillCode) {
        try {
            if (StringUtils.isEmpty(partRequestBillCode)) {
                return AjaxResult.error("配件申请单编号不能为空");
            }

            // 根据编号查找配件申请单
            BsPartRequestBill queryBill = new BsPartRequestBill();
            queryBill.setCode(partRequestBillCode);
            List<BsPartRequestBill> bills = partRequestBillService.selectBsPartRequestBillList(queryBill);

            if (bills == null || bills.isEmpty()) {
                return AjaxResult.error("配件申请单不存在：" + partRequestBillCode);
            }

            BsPartRequestBill partRequestBill = bills.get(0);
            return generatePartRequestOrderData(partRequestBill.getId());

        } catch (Exception e) {
            log.error("根据编号生成配件申请单数据失败，编号：{}", partRequestBillCode, e);
            return AjaxResult.error("生成配件申请单数据失败：" + e.getMessage());
        }
    }

    @Override
    public AjaxResult validatePartRequestOrder(Long partRequestBillId) {
        try {
            if (partRequestBillId == null) {
                return AjaxResult.error("配件申请单ID不能为空");
            }

            BsPartRequestBill partRequestBill = partRequestBillService.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                return AjaxResult.error("配件申请单不存在");
            }

            // 检查配件申请单状态
            if (!"approved".equals(partRequestBill.getApprovalStatus())) {
                return AjaxResult.error("只有审批通过的配件申请单才能生成配件申请单");
            }

            return AjaxResult.success("配件申请单验证通过，可以生成配件申请单");

        } catch (Exception e) {
            log.error("验证配件申请单失败，ID：{}", partRequestBillId, e);
            return AjaxResult.error("验证配件申请单失败：" + e.getMessage());
        }
    }

    @Override
    public PartRequestOrderDTO assemblePartRequestOrderData(Long partRequestBillId) {
        try {
            // 获取配件申请单基本信息
            BsPartRequestBill partRequestBill = partRequestBillService.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                log.warn("配件申请单不存在，ID：{}", partRequestBillId);
                return null;
            }

            PartRequestOrderDTO dto = new PartRequestOrderDTO();

            // 设置基本信息
            setBasicInfo(dto, partRequestBill);

            // 设置代理商信息
            setAgentInfo(dto, partRequestBill);

            // 设置客户信息
            setCustomerInfo(dto, partRequestBill);

            // 设置设备信息
            setDeviceInfo(dto, partRequestBill);

            // 设置故障信息
            setFaultInfo(dto, partRequestBill);

            // 设置配件明细
            setPartItems(dto, partRequestBillId);

            // 设置审批信息
            setApprovalInfo(dto, partRequestBill);

            return dto;

        } catch (Exception e) {
            log.error("组装配件申请单数据失败，ID：{}", partRequestBillId, e);
            return null;
        }
    }

    /**
     * 设置基本信息
     */
    private void setBasicInfo(PartRequestOrderDTO dto, BsPartRequestBill partRequestBill) {
        // 生成配件申请单号
        String partRequestOrderCode = partRequestOrderCodeGenerator.generatePartRequestOrderCodeByBill(partRequestBill.getCode());
        dto.setPartRequestOrderCode(partRequestOrderCode);

        // 录入日期
        dto.setEntryDate(partRequestBill.getRequestDate() != null ? partRequestBill.getRequestDate() : new Date());

        // 维修工单号
        dto.setRepairBillCode(partRequestBill.getRepairBillCode());

        // 销售类型（根据维修单类型判断）
        dto.setSalesType(determineSalesType(partRequestBill));

        // 故障单号
        dto.setFaultBillCode(partRequestBill.getFaultBillCode());

        // 项目名称
        dto.setProjectName(partRequestBill.getProjectName());

        // 设备名称
        dto.setDeviceName(partRequestBill.getDeviceName());

        // 配件总费用
        dto.setTotalAmount(partRequestBill.getTotalAmount());

        // 审批状态和阶段
        dto.setApprovalStatus(partRequestBill.getApprovalStatus());
        dto.setApprovalStage(partRequestBill.getApprovalStage());
    }

    /**
     * 确定销售类型
     */
    private String determineSalesType(BsPartRequestBill partRequestBill) {
        // 根据维修单信息判断销售类型
        if (partRequestBill.getRepairBillId() != null) {
            try {
                BsRepairBill repairBill = repairBillService.selectBsRepairBillById(partRequestBill.getRepairBillId());
                if (repairBill != null && StringUtils.isNotEmpty(repairBill.getRepairType())) {
                    String repairType = repairBill.getRepairType();
                    if ("debug".equals(repairType)) {
                        return "调试";
                    } else if ("repair".equals(repairType)) {
                        return "维修";
                    } else if ("maintain".equals(repairType)) {
                        return "保养";
                    }
                }
            } catch (Exception e) {
                log.warn("获取维修单类型失败", e);
            }
        }
        return "维修"; // 默认为维修
    }

    /**
     * 设置代理商信息
     */
    private void setAgentInfo(PartRequestOrderDTO dto, BsPartRequestBill partRequestBill) {
        try {
            // 优先从 belongUtil 获取代理商信息
            Belong belong = belongUtil.getBelong();
            if (belong != null && BelongType.AGENT.equals(belong.getBelongType())) {
                BsAgent agent = belong.getAgent();
                if (agent != null) {
                    dto.setAgentName(agent.getName());
                    dto.setAgentPhone(agent.getPhone());
                    dto.setAgentAddress(agent.getAddress());
                    dto.setAgentService(agent.getDescription()); // 使用描述字段作为服务类型
                    dto.setApplicantName(StringUtils.isNotEmpty(agent.getChargerName()) ?
                                        agent.getChargerName() : agent.getUserName());
                    dto.setApplicantMobile(agent.getPhone()); // 使用phone字段
                    return;
                }
            }

            // 备用：从配件申请单获取
            dto.setAgentName(partRequestBill.getAgentName());
            dto.setApplicantName(partRequestBill.getCreateBy());

            // 如果有代理商ID，尝试获取详细信息
            if (partRequestBill.getAgentId() != null) {
                BsAgent agent = agentService.selectBsAgentById(partRequestBill.getAgentId());
                if (agent != null) {
                    dto.setAgentPhone(agent.getPhone());
                    dto.setAgentAddress(agent.getAddress());
                    dto.setAgentService(agent.getDescription()); // 使用描述字段作为服务类型
                    dto.setApplicantMobile(agent.getPhone()); // 使用phone字段
                }
            }

        } catch (Exception e) {
            log.warn("设置代理商信息失败", e);
            // 异常时使用配件申请单中的基本信息
            dto.setAgentName(partRequestBill.getAgentName());
            dto.setApplicantName(partRequestBill.getCreateBy());
        }
    }

    /**
     * 设置客户信息
     */
    private void setCustomerInfo(PartRequestOrderDTO dto, BsPartRequestBill partRequestBill) {
        try {
            // 优先从 belongUtil 获取客户信息
            Belong belong = belongUtil.getBelong();
            if (belong != null && BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
                BsEndCustomer endCustomer = belong.getEndCustomer();
                if (endCustomer != null) {
                    dto.setCustomerName(endCustomer.getName());
                    dto.setCustomerPhone(endCustomer.getPhone());
                    dto.setCustomerContact(StringUtils.isNotEmpty(endCustomer.getChargerName()) ?
                                          endCustomer.getChargerName() : endCustomer.getUserName());
                    dto.setCustomerAddress(endCustomer.getAddress());
                    dto.setCustomerService(endCustomer.getIndustry()); // 使用行业字段作为服务类型
                    dto.setCustomerMobile(endCustomer.getPhone()); // 使用phone字段

                    // 收货信息默认使用客户信息
                    dto.setDeliveryAddress(endCustomer.getAddress());
                    dto.setDeliveryContact(endCustomer.getChargerName());
                    dto.setDeliveryPhone(endCustomer.getPhone());
                    return;
                }
            }

            // 备用：从配件申请单获取
            dto.setCustomerName(partRequestBill.getCustomerName());
            dto.setCustomerContact(partRequestBill.getCustomerContract());
            dto.setCustomerPhone(partRequestBill.getCustomerPhone());

            // 如果有客户ID，尝试获取详细信息
            if (partRequestBill.getCustomerId() != null) {
                BsEndCustomer customer = endCustomerService.selectBsEndCustomerById(partRequestBill.getCustomerId());
                if (customer != null) {
                    dto.setCustomerAddress(customer.getAddress());
                    dto.setCustomerService(customer.getIndustry()); // 使用行业字段作为服务类型
                    dto.setCustomerMobile(customer.getPhone()); // 使用phone字段

                    // 收货信息
                    dto.setDeliveryAddress(customer.getAddress());
                    dto.setDeliveryContact(customer.getChargerName());
                    dto.setDeliveryPhone(customer.getPhone());
                }
            }

        } catch (Exception e) {
            log.warn("设置客户信息失败", e);
            // 异常时使用配件申请单中的基本信息
            dto.setCustomerName(partRequestBill.getCustomerName());
            dto.setCustomerContact(partRequestBill.getCustomerContract());
            dto.setCustomerPhone(partRequestBill.getCustomerPhone());
        }
    }

    /**
     * 设置设备信息
     */
    private void setDeviceInfo(PartRequestOrderDTO dto, BsPartRequestBill partRequestBill) {
        try {
            if (partRequestBill.getDeviceId() != null) {
                BsDevice device = deviceService.selectBsDeviceById(partRequestBill.getDeviceId());
                if (device != null) {
                    dto.setDeviceModel(device.getModel());
                    dto.setDeviceCode(device.getCode());
                    dto.setManufactureDate(device.getSalesDate()); // 使用销售日期作为出厂日期
                    dto.setStartupTime(device.getActiveDate() != null ? device.getActiveDate().toString() : ""); // 使用激活日期作为开机时间
                    dto.setOperatingPressure(device.getRateFlow()); // 使用额定流量作为运行压力
                    dto.setExpiryDate(null); // 设备表中没有保修结束日期字段
                    return;
                }
            }

            // 备用：从配件申请单获取设备名称
            dto.setDeviceModel(partRequestBill.getDeviceName());

        } catch (Exception e) {
            log.warn("设置设备信息失败", e);
            dto.setDeviceModel(partRequestBill.getDeviceName());
        }
    }

    /**
     * 设置故障信息
     */
    private void setFaultInfo(PartRequestOrderDTO dto, BsPartRequestBill partRequestBill) {
        try {
            // 从配件申请单获取故障描述
            dto.setFaultDescription(partRequestBill.getFaultDescription());

            // 如果有故障单ID，获取更详细的故障信息
            if (partRequestBill.getFaultBillId() != null) {
                BsFaultBill faultBill = faultBillService.selectBsFaultBillById(partRequestBill.getFaultBillId());
                if (faultBill != null) {
                    dto.setFaultDescription(faultBill.getDescription()); // 使用description字段作为故障描述
                    dto.setFaultReason(faultBill.getType()); // 使用type字段作为故障原因
                    dto.setMeasures(""); // 故障单中没有解决方案字段，设为空
                }
            }

            // 设置故障件类别（默认为免费更换）
            dto.setFaultPartType("免费更换");

            // 设置包装整洁情况描述
            dto.setPackageCondition("包装完好");

        } catch (Exception e) {
            log.warn("设置故障信息失败", e);
            dto.setFaultDescription(partRequestBill.getFaultDescription());
        }
    }

    /**
     * 设置配件明细
     */
    private void setPartItems(PartRequestOrderDTO dto, Long partRequestBillId) {
        try {
            // 获取配件明细
            AjaxResult detailResult = partRequestBillStatusService.getPartRequestBillDetail(partRequestBillId);
            if (detailResult.isSuccess()) {
                Object data = detailResult.get("data");
                if (data instanceof java.util.Map) {
                    @SuppressWarnings("unchecked")
                    java.util.Map<String, Object> dataMap = (java.util.Map<String, Object>) data;
                    Object partDetailsObj = dataMap.get("partDetails");

                    if (partDetailsObj instanceof List) {
                        @SuppressWarnings("unchecked")
                        List<BsPartRequestBillDetail> partDetails = (List<BsPartRequestBillDetail>) partDetailsObj;

                        List<PartRequestItemDTO> partItems = partDetails.stream()
                            .map(this::convertToPartRequestItemDTO)
                            .collect(Collectors.toList());

                        dto.setPartItems(partItems);
                    }
                }
            }

        } catch (Exception e) {
            log.warn("设置配件明细失败", e);
            dto.setPartItems(new ArrayList<>());
        }
    }

    /**
     * 转换配件明细为DTO
     */
    private PartRequestItemDTO convertToPartRequestItemDTO(BsPartRequestBillDetail detail) {
        PartRequestItemDTO itemDTO = new PartRequestItemDTO();
        itemDTO.setPartNumber(detail.getPartCode());
        itemDTO.setPartName(detail.getPartName());
        itemDTO.setPartModel(detail.getPartModel());
        itemDTO.setPartBrand(detail.getPartBrand());
        itemDTO.setQuantity(detail.getQuantity());
        itemDTO.setUnitPrice(detail.getUnitPrice());
        itemDTO.setTotalPrice(detail.getTotalPrice());

        // 默认设置为更换
        itemDTO.setReplace(true);
        itemDTO.setClean(false);
        itemDTO.setOther("");

        return itemDTO;
    }

    /**
     * 设置审批信息
     */
    private void setApprovalInfo(PartRequestOrderDTO dto, BsPartRequestBill partRequestBill) {
        try {
            // 审核人（销售审核人）
            dto.setAuditorName(partRequestBill.getSalesReviewerName());

            // 批准人（最后审核人）
            String approverName = "";
            if (StringUtils.isNotEmpty(partRequestBill.getFinanceReviewerName())) {
                approverName = partRequestBill.getFinanceReviewerName();
            } else if (StringUtils.isNotEmpty(partRequestBill.getServiceReviewerName())) {
                approverName = partRequestBill.getServiceReviewerName();
            } else {
                approverName = partRequestBill.getSalesReviewerName();
            }
            dto.setApproverName(approverName);

            // 故障件返厂（默认为否）
            dto.setReturnToFactory(false);

            // 运输单号（手工录入）
            dto.setTransportNumber("");

        } catch (Exception e) {
            log.warn("设置审批信息失败", e);
        }
    }
}
