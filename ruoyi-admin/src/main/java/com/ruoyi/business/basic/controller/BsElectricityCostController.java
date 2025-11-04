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
import com.ruoyi.business.basic.domain.BsElectricityCost;
import com.ruoyi.business.basic.service.IBsElectricityCostService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 电耗Controller
 * 
 * @author hongru
 * @date 2025-06-21
 */
@Api(tags = "电耗")
@RestController
@RequestMapping("/basic/electricity_cost")
public class BsElectricityCostController extends BaseController {
    @Resource
    private IBsElectricityCostService bsElectricityCostService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询电耗列表")
    @PreAuthorize("@ss.hasPermi('basic:electricity_cost:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsElectricityCost bsElectricityCost) {
        BelongUtil.belongSet(bsElectricityCost,belongUtil.getBelong());
        startPage();
        List<BsElectricityCost> list = bsElectricityCostService.selectBsElectricityCostList(bsElectricityCost);
        return getDataTable(list);
    }

    @ApiOperation("导出电耗列表")
    @PreAuthorize("@ss.hasPermi('basic:electricity_cost:export')")
    @Log(title = "电耗", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsElectricityCost bsElectricityCost) {
        List<BsElectricityCost> list = bsElectricityCostService.selectBsElectricityCostList(bsElectricityCost);
        ExcelUtil<BsElectricityCost> util = new ExcelUtil<BsElectricityCost>(BsElectricityCost.class);
        util.exportExcel(response, list, "电耗数据");
    }

    @ApiOperation("获取电耗详细信息")
    @PreAuthorize("@ss.hasPermi('basic:electricity_cost:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsElectricityCostService.selectBsElectricityCostById(id));
    }

    @ApiOperation("新增电耗")
    @PreAuthorize("@ss.hasPermi('basic:electricity_cost:add')")
    @Log(title = "电耗", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsElectricityCost bsElectricityCost) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        bsElectricityCost.setCreateBy(nickname);
        bsElectricityCost.setCreateTime(nowDate);
        bsElectricityCost.setUpdateBy(nickname);
        bsElectricityCost.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsElectricityCost,belongUtil.getBelong());
        return toAjax(bsElectricityCostService.insertBsElectricityCost(bsElectricityCost));
    }

    @ApiOperation("批量新增电耗")
    @PreAuthorize("@ss.hasPermi('basic:electricity_cost:add')")
    @Log(title = "电耗", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsElectricityCost> bsElectricityCostList) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsElectricityCostList).forEach(bsElectricityCost -> {
            bsElectricityCost.setCreateBy(nickname);
            bsElectricityCost.setCreateTime(nowDate);
            bsElectricityCost.setUpdateBy(nickname);
            bsElectricityCost.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsElectricityCost,belong);
        });
        return toAjax(bsElectricityCostService.insertBsElectricityCostBatch(bsElectricityCostList));
    }

    @ApiOperation("修改电耗")
    @PreAuthorize("@ss.hasPermi('basic:electricity_cost:edit')")
    @Log(title = "电耗", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsElectricityCost bsElectricityCost) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        bsElectricityCost.setUpdateBy(nickname);
        bsElectricityCost.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsElectricityCost,belongUtil.getBelong());
        return toAjax(bsElectricityCostService.updateBsElectricityCost(bsElectricityCost));
    }

    @ApiOperation("批量修改电耗")
    @PreAuthorize("@ss.hasPermi('basic:electricity_cost:edit')")
    @Log(title = "电耗", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsElectricityCost> bsElectricityCostList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsElectricityCostList).forEach(bsElectricityCost -> {
            bsElectricityCost.setUpdateBy(username);
            bsElectricityCost.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsElectricityCost,belong);
        });
        return toAjax(bsElectricityCostService.updateBsElectricityCostBatch(bsElectricityCostList));
    }

    @ApiOperation("删除电耗")
    @PreAuthorize("@ss.hasPermi('basic:electricity_cost:remove')")
    @Log(title = "电耗", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsElectricityCostService.deleteBsElectricityCostByIds(ids));
    }
}
