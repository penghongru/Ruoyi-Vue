package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.ManageFee;
import com.ruoyi.business.service.IManageFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 管理费用Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "管理费用")
@RestController
@RequestMapping("/business/manage_fee")
public class ManageFeeController extends BaseController {
    @Resource
    private IManageFeeService manageFeeService;

    @ApiOperation("查询管理费用列表")
    @PreAuthorize("@ss.hasPermi('business:manage_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(ManageFee manageFee) {
        startPage();
        List<ManageFee> list = manageFeeService.selectManageFeeList(manageFee);
        return getDataTable(list);
    }

    @ApiOperation("导出管理费用列表")
    @PreAuthorize("@ss.hasPermi('business:manage_fee:export')")
    @Log(title = "管理费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ManageFee manageFee) {
        List<ManageFee> list = manageFeeService.selectManageFeeList(manageFee);
        ExcelUtil<ManageFee> util = new ExcelUtil<ManageFee>(ManageFee.class);
        util.exportExcel(response, list, "管理费用数据");
    }

    @ApiOperation("获取管理费用详细信息")
    @PreAuthorize("@ss.hasPermi('business:manage_fee:query')")
    @GetMapping(value = "/{manageFeeId}")
    public AjaxResult getInfo(@PathVariable("manageFeeId") Long manageFeeId) {
        return success(manageFeeService.selectManageFeeByManageFeeId(manageFeeId));
    }

    @ApiOperation("新增管理费用")
    @PreAuthorize("@ss.hasPermi('business:manage_fee:add')")
    @Log(title = "管理费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ManageFee manageFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        manageFee.setCreateBy(username);
        manageFee.setCreateTime(nowDate);
        manageFee.setUpdateBy(username);
        manageFee.setUpdateTime(nowDate);
        return toAjax(manageFeeService.insertManageFee(manageFee));
    }

    @ApiOperation("批量新增管理费用")
    @PreAuthorize("@ss.hasPermi('business:manage_fee:add')")
    @Log(title = "管理费用", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ManageFee> manageFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(manageFeeList).forEach(manageFee -> {
            manageFee.setCreateBy(username);
            manageFee.setCreateTime(nowDate);
            manageFee.setUpdateBy(username);
            manageFee.setUpdateTime(nowDate);
        });
        return toAjax(manageFeeService.insertManageFeeBatch(manageFeeList));
    }

    @ApiOperation("修改管理费用")
    @PreAuthorize("@ss.hasPermi('business:manage_fee:edit')")
    @Log(title = "管理费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ManageFee manageFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        manageFee.setUpdateBy(username);
        manageFee.setUpdateTime(nowDate);
        return toAjax(manageFeeService.updateManageFee(manageFee));
    }

    @ApiOperation("批量修改管理费用")
    @PreAuthorize("@ss.hasPermi('business:manage_fee:edit')")
    @Log(title = "管理费用", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ManageFee> manageFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(manageFeeList).forEach(manageFee -> {
            manageFee.setUpdateBy(username);
            manageFee.setUpdateTime(nowDate);
        });
        return toAjax(manageFeeService.updateManageFeeBatch(manageFeeList));
    }

    @ApiOperation("删除管理费用")
    @PreAuthorize("@ss.hasPermi('business:manage_fee:remove')")
    @Log(title = "管理费用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{manageFeeIds}")
    public AjaxResult remove(@PathVariable Long[] manageFeeIds) {
        return toAjax(manageFeeService.deleteManageFeeByManageFeeIds(manageFeeIds));
    }
}
