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
import com.ruoyi.business.approval.domain.BsApproval;
import com.ruoyi.business.approval.service.IBsApprovalService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审批配置Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "审批配置")
@RestController
@RequestMapping("/business/approval")
public class BsApprovalController extends BaseController {
    @Resource
    private IBsApprovalService bsApprovalService;

    @ApiOperation("查询审批配置列表")
    @PreAuthorize("@ss.hasPermi('business:approval:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsApproval bsApproval) {
        startPage();
        List<BsApproval> list = bsApprovalService.selectBsApprovalList(bsApproval);
        return getDataTable(list);
    }

    @ApiOperation("导出审批配置列表")
    @PreAuthorize("@ss.hasPermi('business:approval:export')")
    @Log(title = "审批配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsApproval bsApproval) {
        List<BsApproval> list = bsApprovalService.selectBsApprovalList(bsApproval);
        ExcelUtil<BsApproval> util = new ExcelUtil<BsApproval>(BsApproval.class);
        util.exportExcel(response, list, "审批配置数据");
    }

    @ApiOperation("获取审批配置详细信息")
    @PreAuthorize("@ss.hasPermi('business:approval:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsApprovalService.selectBsApprovalById(id));
    }

    @ApiOperation("新增审批配置")
    @PreAuthorize("@ss.hasPermi('business:approval:add')")
    @Log(title = "审批配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsApproval bsApproval) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsApproval.setCreateBy(username);
        bsApproval.setCreateTime(nowDate);
        bsApproval.setUpdateBy(username);
        bsApproval.setUpdateTime(nowDate);
        // 审批编号由Service层自动生成，前端传入的code值将被忽略
        return toAjax(bsApprovalService.insertBsApproval(bsApproval));
    }

    @ApiOperation("批量新增审批配置")
    @PreAuthorize("@ss.hasPermi('business:approval:add')")
    @Log(title = "审批配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsApproval> bsApprovalList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsApprovalList).forEach(bsApproval -> {
            bsApproval.setCreateBy(username);
            bsApproval.setCreateTime(nowDate);
            bsApproval.setUpdateBy(username);
            bsApproval.setUpdateTime(nowDate);
        });
        return toAjax(bsApprovalService.insertBsApprovalBatch(bsApprovalList));
    }

    @ApiOperation("修改审批配置")
    @PreAuthorize("@ss.hasPermi('business:approval:edit')")
    @Log(title = "审批配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsApproval bsApproval) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsApproval.setUpdateBy(username);
        bsApproval.setUpdateTime(nowDate);
        return toAjax(bsApprovalService.updateBsApproval(bsApproval));
    }

    @ApiOperation("批量修改审批配置")
    @PreAuthorize("@ss.hasPermi('business:approval:edit')")
    @Log(title = "审批配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsApproval> bsApprovalList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsApprovalList).forEach(bsApproval -> {
            bsApproval.setUpdateBy(username);
            bsApproval.setUpdateTime(nowDate);
        });
        return toAjax(bsApprovalService.updateBsApprovalBatch(bsApprovalList));
    }

    @ApiOperation("删除审批配置")
    @PreAuthorize("@ss.hasPermi('business:approval:remove')")
    @Log(title = "审批配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsApprovalService.deleteBsApprovalByIds(ids));
    }

    @ApiOperation("更新审批配置状态")
    @PreAuthorize("@ss.hasPermi('business:approval:edit')")
    @Log(title = "审批配置", businessType = BusinessType.UPDATE)
    @PutMapping("/status/{id}/{status}")
    public AjaxResult updateStatus(@PathVariable Long id, @PathVariable String status) {
        return toAjax(bsApprovalService.updateBsApprovalStatus(id, status));
    }
}
