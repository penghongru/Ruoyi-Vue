package com.ruoyi.business.basic.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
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
import com.ruoyi.business.basic.domain.BsMaterialConfig;
import com.ruoyi.business.basic.service.IBsMaterialConfigService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 物料配置Controller
 * 
 * @author hongru
 * @date 2025-04-24
 */
@Api(tags = "物料配置")
@RestController
@RequestMapping("/basic/material_config")
public class BsMaterialConfigController extends BaseController {
    @Resource
    private IBsMaterialConfigService bsMaterialConfigService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询物料配置列表")
    @PreAuthorize("@ss.hasPermi('basic:material_config:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsMaterialConfig bsMaterialConfig) {
        BelongUtil.belongSet(bsMaterialConfig, belongUtil.getBelong());
        startPage();
        List<BsMaterialConfig> list = bsMaterialConfigService.selectBsMaterialConfigList(bsMaterialConfig);
        return getDataTable(list);
    }

    @ApiOperation("导出物料配置列表")
    @PreAuthorize("@ss.hasPermi('basic:material_config:export')")
    @Log(title = "物料配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsMaterialConfig bsMaterialConfig) {
        List<BsMaterialConfig> list = bsMaterialConfigService.selectBsMaterialConfigList(bsMaterialConfig);
        ExcelUtil<BsMaterialConfig> util = new ExcelUtil<BsMaterialConfig>(BsMaterialConfig.class);
        util.exportExcel(response, list, "物料配置数据");
    }

    @ApiOperation("获取物料配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:material_config:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsMaterialConfigService.selectBsMaterialConfigById(id));
    }

    @ApiOperation("新增物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:add')")
    @Log(title = "物料配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsMaterialConfig bsMaterialConfig) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaterialConfig.setCreateBy(username);
        bsMaterialConfig.setCreateTime(nowDate);
        bsMaterialConfig.setUpdateBy(username);
        bsMaterialConfig.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsMaterialConfig, belongUtil.getBelong());
        return toAjax(bsMaterialConfigService.insertBsMaterialConfig(bsMaterialConfig));
    }

    @ApiOperation("批量新增物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:add')")
    @Log(title = "物料配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsMaterialConfig> bsMaterialConfigList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsMaterialConfigList).forEach(bsMaterialConfig -> {
            bsMaterialConfig.setCreateBy(username);
            bsMaterialConfig.setCreateTime(nowDate);
            bsMaterialConfig.setUpdateBy(username);
            bsMaterialConfig.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsMaterialConfig, belong);
        });
        return toAjax(bsMaterialConfigService.insertBsMaterialConfigBatch(bsMaterialConfigList));
    }

    @ApiOperation("修改物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:edit')")
    @Log(title = "物料配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsMaterialConfig bsMaterialConfig) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaterialConfig.setUpdateBy(username);
        bsMaterialConfig.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsMaterialConfig, belongUtil.getBelong());
        return toAjax(bsMaterialConfigService.updateBsMaterialConfig(bsMaterialConfig));
    }

    @ApiOperation("批量修改物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:edit')")
    @Log(title = "物料配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsMaterialConfig> bsMaterialConfigList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsMaterialConfigList).forEach(bsMaterialConfig -> {
            bsMaterialConfig.setUpdateBy(username);
            bsMaterialConfig.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsMaterialConfig, belong);
        });
        return toAjax(bsMaterialConfigService.updateBsMaterialConfigBatch(bsMaterialConfigList));
    }

    @ApiOperation("删除物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:remove')")
    @Log(title = "物料配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsMaterialConfigService.deleteBsMaterialConfigByIds(ids));
    }
}
