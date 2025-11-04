package com.ruoyi.business.basic.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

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
import com.ruoyi.business.basic.domain.BsWaterCost;
import com.ruoyi.business.basic.service.IBsWaterCostService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 水耗Controller
 * 
 * @author hongru
 * @date 2025-06-21
 */
@Api(tags = "水耗")
@RestController
@RequestMapping("/basic/water_cost")
public class BsWaterCostController extends BaseController {
    @Resource
    private IBsWaterCostService bsWaterCostService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询水耗列表")
    @PreAuthorize("@ss.hasPermi('basic:water_cost:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsWaterCost bsWaterCost) {
        BelongUtil.belongSet(bsWaterCost,belongUtil.getBelong());
        startPage();
        List<BsWaterCost> list = bsWaterCostService.selectBsWaterCostList(bsWaterCost);
        return getDataTable(list);
    }

    @ApiOperation("导出水耗列表")
    @PreAuthorize("@ss.hasPermi('basic:water_cost:export')")
    @Log(title = "水耗", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsWaterCost bsWaterCost) {
        List<BsWaterCost> list = bsWaterCostService.selectBsWaterCostList(bsWaterCost);
        ExcelUtil<BsWaterCost> util = new ExcelUtil<BsWaterCost>(BsWaterCost.class);
        util.exportExcel(response, list, "水耗数据");
    }

    @ApiOperation("获取水耗详细信息")
    @PreAuthorize("@ss.hasPermi('basic:water_cost:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsWaterCostService.selectBsWaterCostById(id));
    }

    @ApiOperation("新增水耗")
    @PreAuthorize("@ss.hasPermi('basic:water_cost:add')")
    @Log(title = "水耗", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsWaterCost bsWaterCost) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        bsWaterCost.setCreateBy(nickname);
        bsWaterCost.setCreateTime(nowDate);
        bsWaterCost.setUpdateBy(nickname);
        bsWaterCost.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsWaterCost,belongUtil.getBelong());
        return toAjax(bsWaterCostService.insertBsWaterCost(bsWaterCost));
    }

    @ApiOperation("批量新增水耗")
    @PreAuthorize("@ss.hasPermi('basic:water_cost:add')")
    @Log(title = "水耗", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsWaterCost> bsWaterCostList) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsWaterCostList).forEach(bsWaterCost -> {
            bsWaterCost.setCreateBy(nickname);
            bsWaterCost.setCreateTime(nowDate);
            bsWaterCost.setUpdateBy(nickname);
            bsWaterCost.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsWaterCost,belong);
        });
        return toAjax(bsWaterCostService.insertBsWaterCostBatch(bsWaterCostList));
    }

    @ApiOperation("修改水耗")
    @PreAuthorize("@ss.hasPermi('basic:water_cost:edit')")
    @Log(title = "水耗", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsWaterCost bsWaterCost) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        bsWaterCost.setUpdateBy(nickname);
        bsWaterCost.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsWaterCost,belongUtil.getBelong());
        return toAjax(bsWaterCostService.updateBsWaterCost(bsWaterCost));
    }

    @ApiOperation("批量修改水耗")
    @PreAuthorize("@ss.hasPermi('basic:water_cost:edit')")
    @Log(title = "水耗", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsWaterCost> bsWaterCostList) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsWaterCostList).forEach(bsWaterCost -> {
            bsWaterCost.setUpdateBy(nickname);
            bsWaterCost.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsWaterCost,belong);
        });
        return toAjax(bsWaterCostService.updateBsWaterCostBatch(bsWaterCostList));
    }

    @ApiOperation("删除水耗")
    @PreAuthorize("@ss.hasPermi('basic:water_cost:remove')")
    @Log(title = "水耗", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsWaterCostService.deleteBsWaterCostByIds(ids));
    }
}
