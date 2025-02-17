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
import com.ruoyi.business.approval.domain.BsApprovalOrderProcess;
import com.ruoyi.business.approval.service.IBsApprovalOrderProcessService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审批单流程Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "审批单流程")
@RestController
@RequestMapping("/business/approval_order_process")
public class BsApprovalOrderProcessController extends BaseController {
    @Resource
    private IBsApprovalOrderProcessService bsApprovalOrderProcessService;

    @ApiOperation("查询审批单流程列表")
    @PreAuthorize("@ss.hasPermi('business:approval_order_process:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsApprovalOrderProcess bsApprovalOrderProcess) {
        startPage();
        List<BsApprovalOrderProcess> list = bsApprovalOrderProcessService.selectBsApprovalOrderProcessList(bsApprovalOrderProcess);
        return getDataTable(list);
    }

    @ApiOperation("导出审批单流程列表")
    @PreAuthorize("@ss.hasPermi('business:approval_order_process:export')")
    @Log(title = "审批单流程", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsApprovalOrderProcess bsApprovalOrderProcess) {
        List<BsApprovalOrderProcess> list = bsApprovalOrderProcessService.selectBsApprovalOrderProcessList(bsApprovalOrderProcess);
        ExcelUtil<BsApprovalOrderProcess> util = new ExcelUtil<BsApprovalOrderProcess>(BsApprovalOrderProcess.class);
        util.exportExcel(response, list, "审批单流程数据");
    }

    @ApiOperation("获取审批单流程详细信息")
    @PreAuthorize("@ss.hasPermi('business:approval_order_process:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsApprovalOrderProcessService.selectBsApprovalOrderProcessById(id));
    }

    @ApiOperation("新增审批单流程")
    @PreAuthorize("@ss.hasPermi('business:approval_order_process:add')")
    @Log(title = "审批单流程", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsApprovalOrderProcess bsApprovalOrderProcess) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsApprovalOrderProcess.setCreateBy(username);
        bsApprovalOrderProcess.setCreateTime(nowDate);
        bsApprovalOrderProcess.setUpdateBy(username);
        bsApprovalOrderProcess.setUpdateTime(nowDate);
        return toAjax(bsApprovalOrderProcessService.insertBsApprovalOrderProcess(bsApprovalOrderProcess));
    }

    @ApiOperation("批量新增审批单流程")
    @PreAuthorize("@ss.hasPermi('business:approval_order_process:add')")
    @Log(title = "审批单流程", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsApprovalOrderProcess> bsApprovalOrderProcessList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsApprovalOrderProcessList).forEach(bsApprovalOrderProcess -> {
            bsApprovalOrderProcess.setCreateBy(username);
            bsApprovalOrderProcess.setCreateTime(nowDate);
            bsApprovalOrderProcess.setUpdateBy(username);
            bsApprovalOrderProcess.setUpdateTime(nowDate);
        });
        return toAjax(bsApprovalOrderProcessService.insertBsApprovalOrderProcessBatch(bsApprovalOrderProcessList));
    }

    @ApiOperation("修改审批单流程")
    @PreAuthorize("@ss.hasPermi('business:approval_order_process:edit')")
    @Log(title = "审批单流程", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsApprovalOrderProcess bsApprovalOrderProcess) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsApprovalOrderProcess.setUpdateBy(username);
        bsApprovalOrderProcess.setUpdateTime(nowDate);
        return toAjax(bsApprovalOrderProcessService.updateBsApprovalOrderProcess(bsApprovalOrderProcess));
    }

    @ApiOperation("批量修改审批单流程")
    @PreAuthorize("@ss.hasPermi('business:approval_order_process:edit')")
    @Log(title = "审批单流程", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsApprovalOrderProcess> bsApprovalOrderProcessList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsApprovalOrderProcessList).forEach(bsApprovalOrderProcess -> {
            bsApprovalOrderProcess.setUpdateBy(username);
            bsApprovalOrderProcess.setUpdateTime(nowDate);
        });
        return toAjax(bsApprovalOrderProcessService.updateBsApprovalOrderProcessBatch(bsApprovalOrderProcessList));
    }

    @ApiOperation("删除审批单流程")
    @PreAuthorize("@ss.hasPermi('business:approval_order_process:remove')")
    @Log(title = "审批单流程", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsApprovalOrderProcessService.deleteBsApprovalOrderProcessByIds(ids));
    }
}
