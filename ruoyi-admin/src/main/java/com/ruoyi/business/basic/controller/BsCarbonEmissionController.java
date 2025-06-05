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
import com.ruoyi.business.basic.domain.BsCarbonEmission;
import com.ruoyi.business.basic.service.IBsCarbonEmissionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 碳排放配置Controller
 * 
 * @author hongru
 * @date 2025-04-23
 */
@Api(tags = "碳排放配置")
@RestController
@RequestMapping("/basic/carbon_emission")
public class BsCarbonEmissionController extends BaseController {
    @Resource
    private IBsCarbonEmissionService bsCarbonEmissionService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询碳排放配置列表")
    @PreAuthorize("@ss.hasPermi('basic:carbon_emission:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsCarbonEmission bsCarbonEmission) {
        BelongUtil.belongSet(bsCarbonEmission, belongUtil.getBelong());
        startPage();
        List<BsCarbonEmission> list = bsCarbonEmissionService.selectBsCarbonEmissionList(bsCarbonEmission);
        return getDataTable(list);
    }

    @ApiOperation("导出碳排放配置列表")
    @PreAuthorize("@ss.hasPermi('basic:carbon_emission:export')")
    @Log(title = "碳排放配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsCarbonEmission bsCarbonEmission) {
        List<BsCarbonEmission> list = bsCarbonEmissionService.selectBsCarbonEmissionList(bsCarbonEmission);
        ExcelUtil<BsCarbonEmission> util = new ExcelUtil<BsCarbonEmission>(BsCarbonEmission.class);
        util.exportExcel(response, list, "碳排放配置数据");
    }

    @ApiOperation("获取碳排放配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:carbon_emission:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsCarbonEmissionService.selectBsCarbonEmissionById(id));
    }

    @ApiOperation("新增碳排放配置")
    @PreAuthorize("@ss.hasPermi('basic:carbon_emission:add')")
    @Log(title = "碳排放配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsCarbonEmission bsCarbonEmission) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsCarbonEmission.setCreateBy(username);
        bsCarbonEmission.setCreateTime(nowDate);
        bsCarbonEmission.setUpdateBy(username);
        bsCarbonEmission.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsCarbonEmission, belongUtil.getBelong());
        return toAjax(bsCarbonEmissionService.insertBsCarbonEmission(bsCarbonEmission));
    }

    @ApiOperation("批量新增碳排放配置")
    @PreAuthorize("@ss.hasPermi('basic:carbon_emission:add')")
    @Log(title = "碳排放配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsCarbonEmission> bsCarbonEmissionList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsCarbonEmissionList).forEach(bsCarbonEmission -> {
            bsCarbonEmission.setCreateBy(username);
            bsCarbonEmission.setCreateTime(nowDate);
            bsCarbonEmission.setUpdateBy(username);
            bsCarbonEmission.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsCarbonEmission, belong);
        });
        return toAjax(bsCarbonEmissionService.insertBsCarbonEmissionBatch(bsCarbonEmissionList));
    }

    @ApiOperation("修改碳排放配置")
    @PreAuthorize("@ss.hasPermi('basic:carbon_emission:edit')")
    @Log(title = "碳排放配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsCarbonEmission bsCarbonEmission) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsCarbonEmission.setUpdateBy(username);
        bsCarbonEmission.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsCarbonEmission, belongUtil.getBelong());
        return toAjax(bsCarbonEmissionService.updateBsCarbonEmission(bsCarbonEmission));
    }

    @ApiOperation("批量修改碳排放配置")
    @PreAuthorize("@ss.hasPermi('basic:carbon_emission:edit')")
    @Log(title = "碳排放配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsCarbonEmission> bsCarbonEmissionList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsCarbonEmissionList).forEach(bsCarbonEmission -> {
            bsCarbonEmission.setUpdateBy(username);
            bsCarbonEmission.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsCarbonEmission, belong);
        });
        return toAjax(bsCarbonEmissionService.updateBsCarbonEmissionBatch(bsCarbonEmissionList));
    }

    @ApiOperation("删除碳排放配置")
    @PreAuthorize("@ss.hasPermi('basic:carbon_emission:remove')")
    @Log(title = "碳排放配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsCarbonEmissionService.deleteBsCarbonEmissionByIds(ids));
    }
}
