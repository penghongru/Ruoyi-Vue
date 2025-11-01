package com.ruoyi.business.after.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.domain.BsPartRequestBillDetail;
import com.ruoyi.business.after.service.IBsPartRequestBillService;
import com.ruoyi.business.after.service.IBsPartRequestBillDetailService;
import com.ruoyi.business.after.service.IBsPartRequestBillStatusService;
import com.ruoyi.business.after.service.IPartRequestOrderDataService;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 配件申请Controller
 * 
 * @author hongru
 * @date 2025-04-15
 */
@Api(tags = "配件申请")
@RestController
@RequestMapping("/after/part_request_bill")
public class BsPartRequestBillController extends BaseController {
    @Resource
    private IBsPartRequestBillService bsPartRequestBillService;

    @Resource
    private IBsPartRequestBillDetailService bsPartRequestBillDetailService;

    @Resource
    private IBsPartRequestBillStatusService partRequestBillStatusService;

    @Resource
    private IPartRequestOrderDataService partRequestOrderDataService;

    @Resource
    private BelongUtil belongUtil;

    @Resource
    private IBsAgentService bsAgentService;

    @Resource
    private IBsEndCustomerService bsEndCustomerService;

    @ApiOperation("查询配件申请列表")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsPartRequestBill bsPartRequestBill) {
        // 非管理员用户只能查看归属当前用户的设备的配件申请
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsPartRequestBill, belongUtil.getBelong());
        }
        startPage();
        List<BsPartRequestBill> list = bsPartRequestBillService.selectBsPartRequestBillList(bsPartRequestBill);
        return getDataTable(list);
    }

    @ApiOperation("导出配件申请列表")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:export')")
    @Log(title = "配件申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsPartRequestBill bsPartRequestBill) {
        // 非管理员用户只能导出归属当前用户的设备的配件申请
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsPartRequestBill, belongUtil.getBelong());
        }
        List<BsPartRequestBill> list = bsPartRequestBillService.selectBsPartRequestBillList(bsPartRequestBill);
        ExcelUtil<BsPartRequestBill> util = new ExcelUtil<BsPartRequestBill>(BsPartRequestBill.class);
        util.exportExcel(response, list, "配件申请数据");
    }

    @ApiOperation("获取配件申请详细信息")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        BsPartRequestBill partRequestBill = bsPartRequestBillService.selectBsPartRequestBillById(id);
        if (partRequestBill != null) {
            // 查询配件明细列表
            List<BsPartRequestBillDetail> detailList = bsPartRequestBillDetailService.selectByPartRequestBillId(id);
            partRequestBill.setDetailList(detailList);
        }
        return success(partRequestBill);
    }

    @ApiOperation("新增配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:add')")
    @Log(title = "配件申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsPartRequestBill bsPartRequestBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsPartRequestBill.setCreateBy(username);
        bsPartRequestBill.setCreateTime(nowDate);
        bsPartRequestBill.setUpdateBy(username);
        bsPartRequestBill.setUpdateTime(nowDate);

        // 对于非admin用户，自动填充终端客户/渠道伙伴信息
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsPartRequestBill, belongUtil.getBelong());
        }

        // 补全代理商和客户名称
        fillAgentAndCustomerName(bsPartRequestBill);

        // 处理配件明细:自动填充创建人、创建时间、删除标志、计算总价
        if (bsPartRequestBill.getDetailList() != null && !bsPartRequestBill.getDetailList().isEmpty()) {
            bsPartRequestBill.getDetailList().forEach(detail -> {
                detail.setCreateBy(username);
                detail.setCreateTime(nowDate);
                detail.setUpdateBy(username);
                detail.setUpdateTime(nowDate);
                detail.setDelFlag("0"); // 设置删除标志为0(正常)
                // 自动计算总价: BigDecimal.multiply(BigDecimal)
                if (detail.getQuantity() != null && detail.getUnitPrice() != null) {
                    detail.setTotalPrice(detail.getUnitPrice().multiply(new BigDecimal(detail.getQuantity())));
                }
            });
        }

        int rows = bsPartRequestBillService.insertBsPartRequestBill(bsPartRequestBill);
        if (rows > 0) {
            // 返回新增记录的ID
            return AjaxResult.success(bsPartRequestBill);
        }
        return AjaxResult.error("新增配件申请失败");
    }

    @ApiOperation("批量新增配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:add')")
    @Log(title = "配件申请", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsPartRequestBill> bsPartRequestBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsPartRequestBillList).forEach(bsPartRequestBill -> {
            bsPartRequestBill.setCreateBy(username);
            bsPartRequestBill.setCreateTime(nowDate);
            bsPartRequestBill.setUpdateBy(username);
            bsPartRequestBill.setUpdateTime(nowDate);

            // 对于非admin用户，自动填充终端客户/渠道伙伴信息
            if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
                BelongUtil.belongSet(bsPartRequestBill, belongUtil.getBelong());
            }

            // 补全代理商和客户名称
            fillAgentAndCustomerName(bsPartRequestBill);
        });
        return toAjax(bsPartRequestBillService.insertBsPartRequestBillBatch(bsPartRequestBillList));
    }

    @ApiOperation("修改配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:edit')")
    @Log(title = "配件申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsPartRequestBill bsPartRequestBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsPartRequestBill.setUpdateBy(username);
        bsPartRequestBill.setUpdateTime(nowDate);

        // 对于非admin用户，自动填充终端客户/渠道伙伴信息
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsPartRequestBill, belongUtil.getBelong());
        }

        // 补全代理商和客户名称
        fillAgentAndCustomerName(bsPartRequestBill);

        // 处理配件明细:自动填充创建人、创建时间、删除标志、计算总价
        if (bsPartRequestBill.getDetailList() != null && !bsPartRequestBill.getDetailList().isEmpty()) {
            bsPartRequestBill.getDetailList().forEach(detail -> {
                detail.setCreateBy(username);
                detail.setCreateTime(nowDate);
                detail.setUpdateBy(username);
                detail.setUpdateTime(nowDate);
                detail.setDelFlag("0"); // 设置删除标志为0(正常)
                // 自动计算总价: BigDecimal.multiply(BigDecimal)
                if (detail.getQuantity() != null && detail.getUnitPrice() != null) {
                    detail.setTotalPrice(detail.getUnitPrice().multiply(new BigDecimal(detail.getQuantity())));
                }
            });
        }

        return toAjax(bsPartRequestBillService.updateBsPartRequestBill(bsPartRequestBill));
    }

    @ApiOperation("批量修改配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:edit')")
    @Log(title = "配件申请", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsPartRequestBill> bsPartRequestBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsPartRequestBillList).forEach(bsPartRequestBill -> {
            bsPartRequestBill.setUpdateBy(username);
            bsPartRequestBill.setUpdateTime(nowDate);

            // 对于非admin用户，自动填充终端客户/渠道伙伴信息
            if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
                BelongUtil.belongSet(bsPartRequestBill, belongUtil.getBelong());
            }

            // 补全代理商和客户名称
            fillAgentAndCustomerName(bsPartRequestBill);
        });
        return toAjax(bsPartRequestBillService.updateBsPartRequestBillBatch(bsPartRequestBillList));
    }

    @ApiOperation("删除配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:remove')")
    @Log(title = "配件申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsPartRequestBillService.deleteBsPartRequestBillByIds(ids));
    }

    // ==================== 配件申请单审批流程接口 ====================

    @ApiOperation("销售审核")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:sales_review')")
    @Log(title = "配件申请销售审核", businessType = BusinessType.UPDATE)
    @PostMapping("/sales-review")
    public AjaxResult salesReview(@RequestParam Long partRequestBillId,
                                 @RequestParam boolean approved,
                                 @RequestParam(required = false) String opinion,
                                 @RequestParam(required = false) String faultDescription,
                                 @RequestParam(required = false) String faultImages) {
        return partRequestBillStatusService.salesReview(partRequestBillId, approved, opinion, faultDescription, faultImages);
    }

    @ApiOperation("客服审核")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:service_review')")
    @Log(title = "配件申请客服审核", businessType = BusinessType.UPDATE)
    @PostMapping("/service-review")
    public AjaxResult serviceReview(@RequestParam Long partRequestBillId,
                                   @RequestParam boolean approved,
                                   @RequestParam(required = false) String opinion,
                                   @RequestBody(required = false) List<BsPartRequestBillDetail> partDetails) {
        return partRequestBillStatusService.serviceReview(partRequestBillId, approved, opinion, partDetails);
    }

    @ApiOperation("财务审核")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:finance_review')")
    @Log(title = "配件申请财务审核", businessType = BusinessType.UPDATE)
    @PostMapping("/finance-review")
    public AjaxResult financeReview(@RequestParam Long partRequestBillId,
                                   @RequestParam boolean approved,
                                   @RequestParam(required = false) String opinion) {
        return partRequestBillStatusService.financeReview(partRequestBillId, approved, opinion);
    }

    @ApiOperation("配件出库")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:warehouse_out')")
    @Log(title = "配件申请出库", businessType = BusinessType.UPDATE)
    @PostMapping("/warehouse-out")
    public AjaxResult warehouseOut(@RequestParam Long partRequestBillId,
                                  @RequestParam(required = false) String opinion) {
        return partRequestBillStatusService.warehouseOut(partRequestBillId, opinion);
    }

    @ApiOperation("驳回申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:reject')")
    @Log(title = "配件申请驳回", businessType = BusinessType.UPDATE)
    @PostMapping("/reject")
    public AjaxResult rejectApplication(@RequestParam Long partRequestBillId,
                                       @RequestParam String currentStage,
                                       @RequestParam(required = false) String opinion) {
        return partRequestBillStatusService.rejectApplication(partRequestBillId, currentStage, opinion);
    }

    @ApiOperation("获取配件申请单详情（包含明细和流转日志）")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:query')")
    @GetMapping("/detail/{partRequestBillId}")
    public AjaxResult getPartRequestBillDetail(@PathVariable Long partRequestBillId) {
        return partRequestBillStatusService.getPartRequestBillDetail(partRequestBillId);
    }

    @ApiOperation("获取配件申请单流转日志")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:query')")
    @GetMapping("/status-logs/{partRequestBillId}")
    public AjaxResult getStatusLogs(@PathVariable Long partRequestBillId) {
        return success(partRequestBillStatusService.getStatusLogs(partRequestBillId));
    }

    @ApiOperation("检查是否需要财务审核")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:query')")
    @GetMapping("/need-finance-review")
    public AjaxResult needFinanceReview(@RequestParam java.math.BigDecimal totalAmount) {
        return success(partRequestBillStatusService.needFinanceReview(totalAmount));
    }

    // ==================== 配件申请单数据接口 ====================

    @ApiOperation("生成配件申请单数据")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:query')")
    @GetMapping("/part-request-order/{id}")
    public AjaxResult generatePartRequestOrderData(@PathVariable("id") Long id) {
        return partRequestOrderDataService.generatePartRequestOrderData(id);
    }

    @ApiOperation("根据编号生成配件申请单数据")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:query')")
    @GetMapping("/part-request-order-by-code")
    public AjaxResult generatePartRequestOrderDataByCode(@RequestParam String code) {
        return partRequestOrderDataService.generatePartRequestOrderDataByCode(code);
    }

    @ApiOperation("验证配件申请单是否可生成配件申请单")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:query')")
    @GetMapping("/validate-part-request-order/{id}")
    public AjaxResult validatePartRequestOrder(@PathVariable("id") Long id) {
        return partRequestOrderDataService.validatePartRequestOrder(id);
    }

    /**
     * 补全代理商和客户名称
     *
     * @param bsPartRequestBill 配件申请单
     */
    private void fillAgentAndCustomerName(BsPartRequestBill bsPartRequestBill) {
        // 补全代理商名称
        if (bsPartRequestBill.getAgentId() != null) {
            BsAgent agent = bsAgentService.selectBsAgentById(bsPartRequestBill.getAgentId());
            if (agent != null) {
                bsPartRequestBill.setAgentName(agent.getName());
            }
        }

        // 补全客户名称
        if (bsPartRequestBill.getCustomerId() != null) {
            BsEndCustomer customer = bsEndCustomerService.selectBsEndCustomerById(bsPartRequestBill.getCustomerId());
            if (customer != null) {
                bsPartRequestBill.setCustomerName(customer.getName());
            }
        }
    }
}
