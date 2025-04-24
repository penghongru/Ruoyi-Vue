package com.ruoyi.business.basic.controller;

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
import com.ruoyi.business.basic.domain.BsIndexConfiguration;
import com.ruoyi.business.basic.service.IBsIndexConfigurationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 首页组态配置Controller
 * 
 * @author hongru
 * @date 2025-04-24
 */
@Api(tags = "首页组态配置")
@RestController
@RequestMapping("/basic/index_configuration")
public class BsIndexConfigurationController extends BaseController {
    @Resource
    private IBsIndexConfigurationService bsIndexConfigurationService;

    @ApiOperation("查询首页组态配置列表")
    @PreAuthorize("@ss.hasPermi('basic:index_configuration:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsIndexConfiguration bsIndexConfiguration) {
        startPage();
        List<BsIndexConfiguration> list = bsIndexConfigurationService.selectBsIndexConfigurationList(bsIndexConfiguration);
        return getDataTable(list);
    }

    @ApiOperation("导出首页组态配置列表")
    @PreAuthorize("@ss.hasPermi('basic:index_configuration:export')")
    @Log(title = "首页组态配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsIndexConfiguration bsIndexConfiguration) {
        List<BsIndexConfiguration> list = bsIndexConfigurationService.selectBsIndexConfigurationList(bsIndexConfiguration);
        ExcelUtil<BsIndexConfiguration> util = new ExcelUtil<BsIndexConfiguration>(BsIndexConfiguration.class);
        util.exportExcel(response, list, "首页组态配置数据");
    }

    @ApiOperation("获取首页组态配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:index_configuration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsIndexConfigurationService.selectBsIndexConfigurationById(id));
    }

    @ApiOperation("新增首页组态配置")
    @PreAuthorize("@ss.hasPermi('basic:index_configuration:add')")
    @Log(title = "首页组态配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsIndexConfiguration bsIndexConfiguration) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsIndexConfiguration.setCreateBy(username);
        bsIndexConfiguration.setCreateTime(nowDate);
        bsIndexConfiguration.setUpdateBy(username);
        bsIndexConfiguration.setUpdateTime(nowDate);
        return toAjax(bsIndexConfigurationService.insertBsIndexConfiguration(bsIndexConfiguration));
    }

    @ApiOperation("批量新增首页组态配置")
    @PreAuthorize("@ss.hasPermi('basic:index_configuration:add')")
    @Log(title = "首页组态配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsIndexConfiguration> bsIndexConfigurationList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsIndexConfigurationList).forEach(bsIndexConfiguration -> {
            bsIndexConfiguration.setCreateBy(username);
            bsIndexConfiguration.setCreateTime(nowDate);
            bsIndexConfiguration.setUpdateBy(username);
            bsIndexConfiguration.setUpdateTime(nowDate);
        });
        return toAjax(bsIndexConfigurationService.insertBsIndexConfigurationBatch(bsIndexConfigurationList));
    }

    @ApiOperation("修改首页组态配置")
    @PreAuthorize("@ss.hasPermi('basic:index_configuration:edit')")
    @Log(title = "首页组态配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsIndexConfiguration bsIndexConfiguration) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsIndexConfiguration.setUpdateBy(username);
        bsIndexConfiguration.setUpdateTime(nowDate);
        return toAjax(bsIndexConfigurationService.updateBsIndexConfiguration(bsIndexConfiguration));
    }

    @ApiOperation("批量修改首页组态配置")
    @PreAuthorize("@ss.hasPermi('basic:index_configuration:edit')")
    @Log(title = "首页组态配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsIndexConfiguration> bsIndexConfigurationList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsIndexConfigurationList).forEach(bsIndexConfiguration -> {
            bsIndexConfiguration.setUpdateBy(username);
            bsIndexConfiguration.setUpdateTime(nowDate);
        });
        return toAjax(bsIndexConfigurationService.updateBsIndexConfigurationBatch(bsIndexConfigurationList));
    }

    @ApiOperation("删除首页组态配置")
    @PreAuthorize("@ss.hasPermi('basic:index_configuration:remove')")
    @Log(title = "首页组态配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsIndexConfigurationService.deleteBsIndexConfigurationByIds(ids));
    }
}
