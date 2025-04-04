package com.ruoyi.business.project.controller;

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
import com.ruoyi.business.project.domain.BsCustomerConfiguration;
import com.ruoyi.business.project.service.IBsCustomerConfigurationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 组态管理Controller
 * 
 * @author hongru
 * @date 2025-04-04
 */
@Api(tags = "组态管理")
@RestController
@RequestMapping("/project/customer_configuration")
public class BsCustomerConfigurationController extends BaseController {
    @Resource
    private IBsCustomerConfigurationService bsCustomerConfigurationService;

    @ApiOperation("查询组态管理列表")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsCustomerConfiguration bsCustomerConfiguration) {
        startPage();
        List<BsCustomerConfiguration> list = bsCustomerConfigurationService.selectBsCustomerConfigurationList(bsCustomerConfiguration);
        return getDataTable(list);
    }

    @ApiOperation("导出组态管理列表")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:export')")
    @Log(title = "组态管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsCustomerConfiguration bsCustomerConfiguration) {
        List<BsCustomerConfiguration> list = bsCustomerConfigurationService.selectBsCustomerConfigurationList(bsCustomerConfiguration);
        ExcelUtil<BsCustomerConfiguration> util = new ExcelUtil<BsCustomerConfiguration>(BsCustomerConfiguration.class);
        util.exportExcel(response, list, "组态管理数据");
    }

    @ApiOperation("获取组态管理详细信息")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsCustomerConfigurationService.selectBsCustomerConfigurationById(id));
    }

    @ApiOperation("新增组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:add')")
    @Log(title = "组态管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsCustomerConfiguration bsCustomerConfiguration) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsCustomerConfiguration.setCreateBy(username);
        bsCustomerConfiguration.setCreateTime(nowDate);
        bsCustomerConfiguration.setUpdateBy(username);
        bsCustomerConfiguration.setUpdateTime(nowDate);
        return toAjax(bsCustomerConfigurationService.insertBsCustomerConfiguration(bsCustomerConfiguration));
    }

    @ApiOperation("批量新增组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:add')")
    @Log(title = "组态管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsCustomerConfiguration> bsCustomerConfigurationList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsCustomerConfigurationList).forEach(bsCustomerConfiguration -> {
            bsCustomerConfiguration.setCreateBy(username);
            bsCustomerConfiguration.setCreateTime(nowDate);
            bsCustomerConfiguration.setUpdateBy(username);
            bsCustomerConfiguration.setUpdateTime(nowDate);
        });
        return toAjax(bsCustomerConfigurationService.insertBsCustomerConfigurationBatch(bsCustomerConfigurationList));
    }

    @ApiOperation("修改组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:edit')")
    @Log(title = "组态管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsCustomerConfiguration bsCustomerConfiguration) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsCustomerConfiguration.setUpdateBy(username);
        bsCustomerConfiguration.setUpdateTime(nowDate);
        return toAjax(bsCustomerConfigurationService.updateBsCustomerConfiguration(bsCustomerConfiguration));
    }

    @ApiOperation("批量修改组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:edit')")
    @Log(title = "组态管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsCustomerConfiguration> bsCustomerConfigurationList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsCustomerConfigurationList).forEach(bsCustomerConfiguration -> {
            bsCustomerConfiguration.setUpdateBy(username);
            bsCustomerConfiguration.setUpdateTime(nowDate);
        });
        return toAjax(bsCustomerConfigurationService.updateBsCustomerConfigurationBatch(bsCustomerConfigurationList));
    }

    @ApiOperation("删除组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:remove')")
    @Log(title = "组态管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsCustomerConfigurationService.deleteBsCustomerConfigurationByIds(ids));
    }
}
