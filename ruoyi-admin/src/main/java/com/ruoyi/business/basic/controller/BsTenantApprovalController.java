package com.ruoyi.business.basic.controller;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import javax.annotation.Resource;

import com.ruoyi.common.core.domain.entity.SysUser;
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
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.business.basic.domain.BsTenantApproval;
import com.ruoyi.business.basic.domain.BsTenantApprovalStep;
import com.ruoyi.business.basic.service.IBsTenantApprovalService;
import com.ruoyi.utils.BelongUtil;

/**
 * 租户审批配置Controller
 * 
 * @author hongru
 * @date 2025-01-14
 */
@Api(tags = "租户审批配置")
@RestController
@RequestMapping("/basic/tenant_approval")
public class BsTenantApprovalController extends BaseController {
    @Resource
    private IBsTenantApprovalService bsTenantApprovalService;
    
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询租户审批配置列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsTenantApproval bsTenantApproval) {
        // 设置租户筛选条件
        BelongUtil.belongSet(bsTenantApproval, belongUtil.getBelong());
        startPage();
        List<BsTenantApproval> list = bsTenantApprovalService.selectBsTenantApprovalList(bsTenantApproval);
        return getDataTable(list);
    }

    @ApiOperation("导出租户审批配置列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:export')")
    @Log(title = "租户审批配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsTenantApproval bsTenantApproval) {
        // 设置租户筛选条件
        BelongUtil.belongSet(bsTenantApproval, belongUtil.getBelong());
        List<BsTenantApproval> list = bsTenantApprovalService.selectBsTenantApprovalList(bsTenantApproval);
        ExcelUtil<BsTenantApproval> util = new ExcelUtil<BsTenantApproval>(BsTenantApproval.class);
        util.exportExcel(response, list, "租户审批配置数据");
    }

    @ApiOperation("获取租户审批配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsTenantApprovalService.selectBsTenantApprovalById(id));
    }

    @ApiOperation("新增租户审批配置")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:add')")
    @Log(title = "租户审批配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsTenantApproval bsTenantApproval) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsTenantApproval.setCreateBy(username);
        bsTenantApproval.setCreateTime(nowDate);
        bsTenantApproval.setUpdateBy(username);
        bsTenantApproval.setUpdateTime(nowDate);
        // 设置租户信息
        BelongUtil.belongSet(bsTenantApproval, belongUtil.getBelong());
        // 审批编号由Service层自动生成，前端传入的code值将被忽略
        return toAjax(bsTenantApprovalService.insertBsTenantApproval(bsTenantApproval));
    }

    @ApiOperation("修改租户审批配置")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:edit')")
    @Log(title = "租户审批配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsTenantApproval bsTenantApproval) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsTenantApproval.setUpdateBy(username);
        bsTenantApproval.setUpdateTime(nowDate);

        // 处理步骤信息
        if (bsTenantApproval.getBsTenantApprovalStepList() != null) {
            for (BsTenantApprovalStep step : bsTenantApproval.getBsTenantApprovalStepList()) {
                // 确保步骤的基本信息正确设置
                step.setUpdateBy(username);
                step.setUpdateTime(nowDate);
                if (step.getDelFlag() == null) {
                    step.setDelFlag("0");
                }
            }
        }

        // 设置租户信息
        BelongUtil.belongSet(bsTenantApproval, belongUtil.getBelong());
        return toAjax(bsTenantApprovalService.updateBsTenantApproval(bsTenantApproval));
    }

    @ApiOperation("删除租户审批配置")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:remove')")
    @Log(title = "租户审批配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsTenantApprovalService.deleteBsTenantApprovalByIds(ids));
    }

    @ApiOperation("更新租户审批配置状态")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:edit')")
    @Log(title = "租户审批配置", businessType = BusinessType.UPDATE)
    @PutMapping("/status/{id}/{status}")
    public AjaxResult updateStatus(@PathVariable Long id, @PathVariable String status) {
        return toAjax(bsTenantApprovalService.updateBsTenantApprovalStatus(id, status));
    }

    @ApiOperation("根据租户信息查询审批配置列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:query')")
    @GetMapping("/tenant/{customerId}/{agentId}")
    public AjaxResult getByTenant(@PathVariable Long customerId, @PathVariable Long agentId) {
        List<BsTenantApproval> list = bsTenantApprovalService.selectBsTenantApprovalByTenant(customerId, agentId);
        return success(list);
    }

    @ApiOperation("批量导出租户审批配置（JSON格式）")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:json_export')")
    @Log(title = "租户审批配置", businessType = BusinessType.EXPORT)
    @PostMapping("/json/export")
    public AjaxResult jsonExport(@RequestBody Long[] ids) {
        try {
            String jsonData = bsTenantApprovalService.exportBsTenantApprovalToJson(ids);
            return success(jsonData);
        } catch (Exception e) {
            return error("导出失败：" + e.getMessage());
        }
    }

    @ApiOperation("批量导入租户审批配置（JSON格式）")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:json_import')")
    @Log(title = "租户审批配置", businessType = BusinessType.IMPORT)
    @PostMapping("/json/import")
    public AjaxResult jsonImport(@RequestParam("jsonData") String jsonData,
                                @RequestParam("customerId") Long customerId,
                                @RequestParam("customerName") String customerName,
                                @RequestParam("agentId") Long agentId,
                                @RequestParam("agentName") String agentName) {
        try {
            int successCount = bsTenantApprovalService.importBsTenantApprovalFromJson(jsonData, customerId, customerName, agentId, agentName);
            return success("导入成功，共导入 " + successCount + " 条记录");
        } catch (Exception e) {
            return error("导入失败：" + e.getMessage());
        }
    }

    @ApiOperation("生成租户审批配置编号")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:query')")
    @GetMapping("/generateCode")
    public AjaxResult generateCode() {
        String code = bsTenantApprovalService.generateCode();
        return success(code);
    }

    @ApiOperation("获取租户用户列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval:list')")
    @GetMapping("/tenantUsers")
    public AjaxResult getTenantUsers() {
        try {
            List<SysUser> userList = bsTenantApprovalService.getTenantUserList();
            return success(userList);
        } catch (Exception e) {
            return error("获取租户用户列表失败：" + e.getMessage());
        }
    }
}
