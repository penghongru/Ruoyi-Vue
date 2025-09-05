package com.ruoyi.business.basic.controller;

import java.util.List;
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
import com.ruoyi.business.basic.domain.BsModuleApprovalConfig;
import com.ruoyi.business.basic.service.IBsModuleApprovalConfigService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import javax.annotation.Resource;

/**
 * 基础数据模块审批配置Controller
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Api(tags = "基础数据模块审批配置")
@RestController
@RequestMapping("/basic/module_approval_config")
public class BsModuleApprovalConfigController extends BaseController
{
    @Resource
    private IBsModuleApprovalConfigService bsModuleApprovalConfigService;

    /**
     * 查询基础数据模块审批配置列表
     */
    @ApiOperation("查询基础数据模块审批配置列表")
    @PreAuthorize("@ss.hasPermi('basic:module_approval_config:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsModuleApprovalConfig bsModuleApprovalConfig)
    {
        startPage();
        List<BsModuleApprovalConfig> list = bsModuleApprovalConfigService.selectBsModuleApprovalConfigList(bsModuleApprovalConfig);
        return getDataTable(list);
    }

    /**
     * 导出基础数据模块审批配置列表
     */
    @ApiOperation("导出基础数据模块审批配置列表")
    @PreAuthorize("@ss.hasPermi('basic:module_approval_config:export')")
    @Log(title = "基础数据模块审批配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsModuleApprovalConfig bsModuleApprovalConfig)
    {
        List<BsModuleApprovalConfig> list = bsModuleApprovalConfigService.selectBsModuleApprovalConfigList(bsModuleApprovalConfig);
        ExcelUtil<BsModuleApprovalConfig> util = new ExcelUtil<BsModuleApprovalConfig>(BsModuleApprovalConfig.class);
        util.exportExcel(response, list, "基础数据模块审批配置数据");
    }

    /**
     * 获取基础数据模块审批配置详细信息
     */
    @ApiOperation("获取基础数据模块审批配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:module_approval_config:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bsModuleApprovalConfigService.selectBsModuleApprovalConfigById(id));
    }

    /**
     * 新增基础数据模块审批配置
     */
    @ApiOperation("新增基础数据模块审批配置")
    @PreAuthorize("@ss.hasPermi('basic:module_approval_config:add')")
    @Log(title = "基础数据模块审批配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsModuleApprovalConfig bsModuleApprovalConfig)
    {
        return toAjax(bsModuleApprovalConfigService.insertBsModuleApprovalConfig(bsModuleApprovalConfig));
    }

    /**
     * 修改基础数据模块审批配置
     */
    @ApiOperation("修改基础数据模块审批配置")
    @PreAuthorize("@ss.hasPermi('basic:module_approval_config:edit')")
    @Log(title = "基础数据模块审批配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsModuleApprovalConfig bsModuleApprovalConfig)
    {
        return toAjax(bsModuleApprovalConfigService.updateBsModuleApprovalConfig(bsModuleApprovalConfig));
    }

    /**
     * 删除基础数据模块审批配置
     */
    @ApiOperation("删除基础数据模块审批配置")
    @PreAuthorize("@ss.hasPermi('basic:module_approval_config:remove')")
    @Log(title = "基础数据模块审批配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bsModuleApprovalConfigService.deleteBsModuleApprovalConfigByIds(ids));
    }

    /**
     * 获取当前租户的所有模块配置
     */
    @ApiOperation("获取当前租户的所有模块配置")
    @PreAuthorize("@ss.hasPermi('basic:module_approval_config:list')")
    @GetMapping("/current")
    public AjaxResult getCurrentTenantConfigs()
    {
        List<BsModuleApprovalConfig> configs = bsModuleApprovalConfigService.getCurrentTenantConfigs();
        return success(configs);
    }

    /**
     * 批量保存或更新配置
     */
    @ApiOperation("批量保存或更新配置")
    @PreAuthorize("@ss.hasPermi('basic:module_approval_config:edit')")
    @Log(title = "基础数据模块审批配置", businessType = BusinessType.UPDATE)
    @PostMapping("/batch")
    public AjaxResult batchSave(@RequestBody List<BsModuleApprovalConfig> configs)
    {
        return toAjax(bsModuleApprovalConfigService.batchSaveOrUpdateConfigs(configs));
    }

    /**
     * 根据模块类型获取审批配置ID
     */
    @ApiOperation("根据模块类型获取审批配置ID")
    @GetMapping("/approval/{moduleType}")
    public AjaxResult getApprovalIdByModule(@PathVariable String moduleType)
    {
        // 这里可以根据当前用户的租户信息查询
        // 暂时返回null，实际使用时需要获取当前用户的租户信息
        Long approvalId = bsModuleApprovalConfigService.getApprovalIdByTenantAndModule(null, null, moduleType);
        return success(approvalId);
    }
}
