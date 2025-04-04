package com.ruoyi.business.approval.controller;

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
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.approval.domain.BsApprovalOrder;
import com.ruoyi.business.approval.service.IBsApprovalOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审批单Controller
 * 
 * @author hongru
 * @date 2025-04-04
 */
@Api(tags = "审批单")
@RestController
@RequestMapping("/business/approval_order")
public class BsApprovalOrderController extends BaseController {
    @Resource
    private IBsApprovalOrderService bsApprovalOrderService;

    @ApiOperation("审批驳回")
    @PostMapping("/reject/{approvalOrderId}")
    public AjaxResult reject(@PathVariable("approvalOrderId") Long approvalOrderId) {
        return AjaxResult.success(bsApprovalOrderService.reject(approvalOrderId));
    }

    @ApiOperation("审批通过")
    @PostMapping("/agree/{approvalOrderId}")
    public AjaxResult agree(@PathVariable("approvalOrderId") Long approvalOrderId) {
        return AjaxResult.success(bsApprovalOrderService.agree(approvalOrderId));
    }

    @ApiOperation("查询审批单列表")
    @PreAuthorize("@ss.hasPermi('business:approval_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsApprovalOrder bsApprovalOrder) {
        startPage();
        List<BsApprovalOrder> list = bsApprovalOrderService.selectBsApprovalOrderList(bsApprovalOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出审批单列表")
    @PreAuthorize("@ss.hasPermi('business:approval_order:export')")
    @Log(title = "审批单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsApprovalOrder bsApprovalOrder) {
        List<BsApprovalOrder> list = bsApprovalOrderService.selectBsApprovalOrderList(bsApprovalOrder);
        ExcelUtil<BsApprovalOrder> util = new ExcelUtil<BsApprovalOrder>(BsApprovalOrder.class);
        util.exportExcel(response, list, "审批单数据");
    }

    @ApiOperation("获取审批单详细信息")
    @PreAuthorize("@ss.hasPermi('business:approval_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsApprovalOrderService.selectBsApprovalOrderById(id));
    }

    @ApiOperation("新增审批单-(审批单流程数据后端自动控制,前端无需处理)")
    @PreAuthorize("@ss.hasPermi('business:approval_order:add')")
    @Log(title = "审批单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsApprovalOrder bsApprovalOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsApprovalOrder.setCreateBy(username);
        bsApprovalOrder.setCreateTime(nowDate);
        bsApprovalOrder.setUpdateBy(username);
        bsApprovalOrder.setUpdateTime(nowDate);
        return toAjax(bsApprovalOrderService.insertBsApprovalOrder(bsApprovalOrder));
    }

    @ApiOperation("批量新增审批单-(审批单流程数据后端自动控制,前端无需处理)")
    @PreAuthorize("@ss.hasPermi('business:approval_order:add')")
    @Log(title = "审批单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsApprovalOrder> bsApprovalOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsApprovalOrderList).forEach(bsApprovalOrder -> {
            bsApprovalOrder.setCreateBy(username);
            bsApprovalOrder.setCreateTime(nowDate);
            bsApprovalOrder.setUpdateBy(username);
            bsApprovalOrder.setUpdateTime(nowDate);
        });
        return toAjax(bsApprovalOrderService.insertBsApprovalOrderBatch(bsApprovalOrderList));
    }

    @ApiOperation("修改审批单-(审批单流程数据后端自动控制,前端无需处理)")
    @PreAuthorize("@ss.hasPermi('business:approval_order:edit')")
    @Log(title = "审批单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsApprovalOrder bsApprovalOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsApprovalOrder.setUpdateBy(username);
        bsApprovalOrder.setUpdateTime(nowDate);
        return toAjax(bsApprovalOrderService.updateBsApprovalOrder(bsApprovalOrder));
    }

    @ApiOperation("批量修改审批单-(审批单流程数据后端自动控制,前端无需处理)")
    @PreAuthorize("@ss.hasPermi('business:approval_order:edit')")
    @Log(title = "审批单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsApprovalOrder> bsApprovalOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsApprovalOrderList).forEach(bsApprovalOrder -> {
            bsApprovalOrder.setUpdateBy(username);
            bsApprovalOrder.setUpdateTime(nowDate);
        });
        return toAjax(bsApprovalOrderService.updateBsApprovalOrderBatch(bsApprovalOrderList));
    }

    @ApiOperation("删除审批单")
    @PreAuthorize("@ss.hasPermi('business:approval_order:remove')")
    @Log(title = "审批单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsApprovalOrderService.deleteBsApprovalOrderByIds(ids));
    }
}
