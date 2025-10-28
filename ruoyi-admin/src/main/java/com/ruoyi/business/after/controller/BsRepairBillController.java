package com.ruoyi.business.after.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.domain.BsRepairBillStatusLog;
import com.ruoyi.business.after.service.IBsRepairBillService;
import com.ruoyi.business.after.service.IBsRepairBillStatusLogService;
import com.ruoyi.business.after.service.IDispatchOrderDataService;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 维修单Controller
 * 
 * @author hongru
 * @date 2025-04-15
 */
@Api(tags = "维修单")
@RestController
@RequestMapping("/after/repaire_bill")
public class BsRepairBillController extends BaseController {
    @Resource
    private IBsRepairBillService bsRepairBillService;

    @Resource
    private IBsRepairBillStatusLogService repairBillStatusLogService;

    @Resource
    private IDispatchOrderDataService dispatchOrderDataService;

    @Resource
    private BelongUtil belongUtil;

    @Resource
    private IBsAgentService bsAgentService;

    @Resource
    private IBsEndCustomerService bsEndCustomerService;

    @ApiOperation("查询维修单列表")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsRepairBill bsRepairBill) {
        // 非管理员用户只能查看归属当前用户的设备的维修单
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsRepairBill, belongUtil.getBelong());
        }
        startPage();
        List<BsRepairBill> list = bsRepairBillService.selectBsRepairBillList(bsRepairBill);
        return getDataTable(list);
    }

    @ApiOperation("导出维修单列表")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:export')")
    @Log(title = "维修单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsRepairBill bsRepairBill) {
        // 非管理员用户只能导出归属当前用户的设备的维修单
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsRepairBill, belongUtil.getBelong());
        }
        List<BsRepairBill> list = bsRepairBillService.selectBsRepairBillList(bsRepairBill);
        ExcelUtil<BsRepairBill> util = new ExcelUtil<BsRepairBill>(BsRepairBill.class);
        util.exportExcel(response, list, "维修单数据");
    }

    @ApiOperation("获取维修单详细信息")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsRepairBillService.selectBsRepairBillById(id));
    }

    @ApiOperation("新增维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:add')")
    @Log(title = "维修单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsRepairBill bsRepairBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsRepairBill.setCreateBy(username);
        bsRepairBill.setCreateTime(nowDate);
        bsRepairBill.setUpdateBy(username);
        bsRepairBill.setUpdateTime(nowDate);

        // 对于非admin用户，自动填充终端客户/渠道伙伴信息
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsRepairBill, belongUtil.getBelong());
        }

        // 补全代理商和客户名称
        fillAgentAndCustomerName(bsRepairBill);

        return toAjax(bsRepairBillService.insertBsRepairBill(bsRepairBill));
    }

    @ApiOperation("批量新增维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:add')")
    @Log(title = "维修单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsRepairBill> bsRepairBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsRepairBillList).forEach(bsRepairBill -> {
            bsRepairBill.setCreateBy(username);
            bsRepairBill.setCreateTime(nowDate);
            bsRepairBill.setUpdateBy(username);
            bsRepairBill.setUpdateTime(nowDate);

            // 对于非admin用户，自动填充终端客户/渠道伙伴信息
            if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
                BelongUtil.belongSet(bsRepairBill, belongUtil.getBelong());
            }

            // 补全代理商和客户名称
            fillAgentAndCustomerName(bsRepairBill);
        });
        return toAjax(bsRepairBillService.insertBsRepairBillBatch(bsRepairBillList));
    }

    @ApiOperation("修改维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:edit')")
    @Log(title = "维修单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsRepairBill bsRepairBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsRepairBill.setUpdateBy(username);
        bsRepairBill.setUpdateTime(nowDate);

        // 对于非admin用户，自动填充终端客户/渠道伙伴信息
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsRepairBill, belongUtil.getBelong());
        }

        // 补全代理商和客户名称
        fillAgentAndCustomerName(bsRepairBill);

        return toAjax(bsRepairBillService.updateBsRepairBill(bsRepairBill));
    }

    @ApiOperation("批量修改维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:edit')")
    @Log(title = "维修单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsRepairBill> bsRepairBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsRepairBillList).forEach(bsRepairBill -> {
            bsRepairBill.setUpdateBy(username);
            bsRepairBill.setUpdateTime(nowDate);

            // 对于非admin用户，自动填充终端客户/渠道伙伴信息
            if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
                BelongUtil.belongSet(bsRepairBill, belongUtil.getBelong());
            }

            // 补全代理商和客户名称
            fillAgentAndCustomerName(bsRepairBill);
        });
        return toAjax(bsRepairBillService.updateBsRepairBillBatch(bsRepairBillList));
    }

    @ApiOperation("删除维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:remove')")
    @Log(title = "维修单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsRepairBillService.deleteBsRepairBillByIds(ids));
    }

    // ==================== 维修单状态流转相关接口 ====================

    @ApiOperation("维修单取消操作")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:cancel')")
    @Log(title = "维修单取消", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/cancel")
    public AjaxResult cancel(@PathVariable Long id, @RequestParam String reason) {
        return toAjax(bsRepairBillService.cancelRepairBill(id, reason));
    }

    @ApiOperation("配件申请成功确认")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:confirm_part')")
    @Log(title = "配件申请确认", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/confirm-part-success")
    public AjaxResult confirmPartSuccess(@PathVariable Long id) {
        return toAjax(bsRepairBillService.confirmPartRequestSuccess(id));
    }

    @ApiOperation("维修单派工操作")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:dispatch')")
    @Log(title = "维修单派工", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/dispatch")
    public AjaxResult dispatch(@PathVariable Long id,
                              @RequestParam String dispatchType,
                              @RequestParam Long targetUserId,
                              @RequestParam String targetUserName) {
        return toAjax(bsRepairBillService.dispatchRepairBill(id, dispatchType, targetUserId, targetUserName));
    }

    @ApiOperation("客户派工审批完成确认")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:confirm_dispatch')")
    @Log(title = "派工审批确认", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/confirm-dispatch-approval")
    public AjaxResult confirmDispatchApproval(@PathVariable Long id) {
        return toAjax(bsRepairBillService.confirmCustomerDispatchApproval(id));
    }

    @ApiOperation("再维修单审核1 - 销售人员审批")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:audit1')")
    @Log(title = "维修单审核1", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/audit-stage1")
    public AjaxResult auditStage1(@PathVariable Long id,
                                 @RequestParam boolean approved,
                                 @RequestParam(required = false) String opinion) {
        return toAjax(bsRepairBillService.auditStage1(id, approved, opinion));
    }

    @ApiOperation("再维修单审核2 - 客服专员审核")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:audit2')")
    @Log(title = "维修单审核2", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/audit-stage2")
    public AjaxResult auditStage2(@PathVariable Long id,
                                 @RequestParam boolean approved,
                                 @RequestParam(required = false) String opinion,
                                 @RequestParam(required = false) Double repairAmount) {
        return toAjax(bsRepairBillService.auditStage2(id, approved, opinion, repairAmount));
    }

    @ApiOperation("再维修单审核3 - 生产助理审核")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:audit3')")
    @Log(title = "维修单审核3", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/audit-stage3")
    public AjaxResult auditStage3(@PathVariable Long id,
                                 @RequestParam boolean approved,
                                 @RequestParam(required = false) String opinion,
                                 @RequestParam(required = false) Long repairEngineerId,
                                 @RequestParam(required = false) String repairEngineerName) {
        return toAjax(bsRepairBillService.auditStage3(id, approved, opinion, repairEngineerId, repairEngineerName));
    }

    @ApiOperation("再维修单审核4 - 生产中心负责人审核")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:audit4')")
    @Log(title = "维修单审核4", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/audit-stage4")
    public AjaxResult auditStage4(@PathVariable Long id,
                                 @RequestParam boolean approved,
                                 @RequestParam(required = false) String opinion) {
        return toAjax(bsRepairBillService.auditStage4(id, approved, opinion));
    }

    @ApiOperation("维修完成")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:complete')")
    @Log(title = "维修完成", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/complete")
    public AjaxResult complete(@PathVariable Long id,
                              @RequestParam String solveMethod,
                              @RequestParam(required = false) String solveImg) {
        return toAjax(bsRepairBillService.completeRepair(id, solveMethod, solveImg));
    }

    @ApiOperation("客户验收")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:acceptance')")
    @Log(title = "客户验收", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/acceptance")
    public AjaxResult acceptance(@PathVariable Long id,
                                @RequestParam boolean accepted,
                                @RequestParam(required = false) Double checkRate,
                                @RequestParam(required = false) String checkDescription,
                                @RequestParam(required = false) String rejectionReason) {
        return toAjax(bsRepairBillService.customerAcceptance(id, accepted, checkRate, checkDescription, rejectionReason));
    }

    // ==================== 派工单数据接口 ====================

    @ApiOperation("生成派工单数据")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:dispatch_order')")
    @GetMapping("/dispatch-order/{id}")
    public AjaxResult generateDispatchOrderData(@PathVariable Long id) {
        return dispatchOrderDataService.generateDispatchOrderData(id);
    }

    @ApiOperation("验证维修单是否可生成派工单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:query')")
    @GetMapping("/validate-dispatch/{id}")
    public AjaxResult validateForDispatch(@PathVariable Long id) {
        return dispatchOrderDataService.validateRepairBillForDispatch(id);
    }

    @ApiOperation("根据维修单编号生成派工单数据")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:dispatch_order')")
    @GetMapping("/dispatch-order-by-code")
    public AjaxResult generateDispatchOrderDataByCode(@RequestParam String repairBillCode) {
        return dispatchOrderDataService.generateDispatchOrderDataByCode(repairBillCode);
    }

    // ==================== 维修单状态流转日志接口 ====================

    @ApiOperation("获取维修单状态流转日志列表")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:query')")
    @GetMapping("/{id}/status-logs")
    public AjaxResult getRepairBillStatusLogs(@PathVariable Long id) {
        List<BsRepairBillStatusLog> statusLogs = repairBillStatusLogService.selectBsRepairBillStatusLogByRepairBillId(id);
        return success(statusLogs);
    }

    /**
     * 补全代理商和客户名称
     *
     * @param bsRepairBill 维修单
     */
    private void fillAgentAndCustomerName(BsRepairBill bsRepairBill) {
        // 补全代理商名称
        if (bsRepairBill.getAgentId() != null) {
            BsAgent agent = bsAgentService.selectBsAgentById(bsRepairBill.getAgentId());
            if (agent != null) {
                bsRepairBill.setAgentName(agent.getName());
            }
        }

        // 补全客户名称
        if (bsRepairBill.getCustomerId() != null) {
            BsEndCustomer customer = bsEndCustomerService.selectBsEndCustomerById(bsRepairBill.getCustomerId());
            if (customer != null) {
                bsRepairBill.setCustomerName(customer.getName());
            }
        }
    }
}
