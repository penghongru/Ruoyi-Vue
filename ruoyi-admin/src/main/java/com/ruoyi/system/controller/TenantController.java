package com.ruoyi.system.controller;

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
import com.ruoyi.system.domain.Tenant;
import com.ruoyi.system.service.ITenantService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 租户信息Controller
 * 
 * @author hongru
 * @date 2024-08-19
 */
@Api(tags = "租户信息")
@RestController
@RequestMapping("/system/tenant")
public class TenantController extends BaseController {
    @Resource
    private ITenantService tenantService;

    @ApiOperation("查询租户信息列表")
    @PreAuthorize("@ss.hasPermi('system:tenant:list')")
    @GetMapping("/list")
    public TableDataInfo list(Tenant tenant) {
        startPage();
        List<Tenant> list = tenantService.selectTenantList(tenant);
        return getDataTable(list);
    }

    @ApiOperation("导出租户信息列表")
    @PreAuthorize("@ss.hasPermi('system:tenant:export')")
    @Log(title = "租户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Tenant tenant) {
        List<Tenant> list = tenantService.selectTenantList(tenant);
        ExcelUtil<Tenant> util = new ExcelUtil<Tenant>(Tenant.class);
        util.exportExcel(response, list, "租户信息数据");
    }

    @ApiOperation("获取租户信息详细信息")
    @PreAuthorize("@ss.hasPermi('system:tenant:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(tenantService.selectTenantById(id));
    }

    @ApiOperation("新增租户信息")
    @PreAuthorize("@ss.hasPermi('system:tenant:add')")
    @Log(title = "租户信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Tenant tenant) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        tenant.setCreateBy(username);
        tenant.setCreateTime(nowDate);
        tenant.setUpdateBy(username);
        tenant.setUpdateTime(nowDate);
        return toAjax(tenantService.insertTenant(tenant));
    }

    @ApiOperation("批量新增租户信息")
    @PreAuthorize("@ss.hasPermi('system:tenant:add')")
    @Log(title = "租户信息", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Tenant> tenantList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(tenantList).forEach(tenant -> {
            tenant.setCreateBy(username);
            tenant.setCreateTime(nowDate);
            tenant.setUpdateBy(username);
            tenant.setUpdateTime(nowDate);
        });
        return toAjax(tenantService.insertTenantBatch(tenantList));
    }

    @ApiOperation("修改租户信息")
    @PreAuthorize("@ss.hasPermi('system:tenant:edit')")
    @Log(title = "租户信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Tenant tenant) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        tenant.setUpdateBy(username);
        tenant.setUpdateTime(nowDate);
        return toAjax(tenantService.updateTenant(tenant));
    }

    @ApiOperation("批量修改租户信息")
    @PreAuthorize("@ss.hasPermi('system:tenant:edit')")
    @Log(title = "租户信息", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Tenant> tenantList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(tenantList).forEach(tenant -> {
            tenant.setUpdateBy(username);
            tenant.setUpdateTime(nowDate);
        });
        return toAjax(tenantService.updateTenantBatch(tenantList));
    }

    @ApiOperation("删除租户信息")
    @PreAuthorize("@ss.hasPermi('system:tenant:remove')")
    @Log(title = "租户信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(tenantService.deleteTenantByIds(ids));
    }
}
