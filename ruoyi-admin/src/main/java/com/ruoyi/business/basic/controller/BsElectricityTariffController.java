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
import com.ruoyi.business.basic.domain.BsElectricityTariff;
import com.ruoyi.business.basic.service.IBsElectricityTariffService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 电费配置Controller
 * 
 * @author hongru
 * @date 2025-04-24
 */
@Api(tags = "电费配置")
@RestController
@RequestMapping("/basic/electricity_tariff")
public class BsElectricityTariffController extends BaseController {
    @Resource
    private IBsElectricityTariffService bsElectricityTariffService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询电费配置列表")
    @PreAuthorize("@ss.hasPermi('basic:electricity_tariff:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsElectricityTariff bsElectricityTariff) {
        BelongUtil.belongSet(bsElectricityTariff,belongUtil.getBelong());
        startPage();
        List<BsElectricityTariff> list = bsElectricityTariffService.selectBsElectricityTariffList(bsElectricityTariff);
        return getDataTable(list);
    }

    @ApiOperation("导出电费配置列表")
    @PreAuthorize("@ss.hasPermi('basic:electricity_tariff:export')")
    @Log(title = "电费配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsElectricityTariff bsElectricityTariff) {
        List<BsElectricityTariff> list = bsElectricityTariffService.selectBsElectricityTariffList(bsElectricityTariff);
        ExcelUtil<BsElectricityTariff> util = new ExcelUtil<BsElectricityTariff>(BsElectricityTariff.class);
        util.exportExcel(response, list, "电费配置数据");
    }

    @ApiOperation("获取电费配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:electricity_tariff:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsElectricityTariffService.selectBsElectricityTariffById(id));
    }

    @ApiOperation("新增电费配置")
    @PreAuthorize("@ss.hasPermi('basic:electricity_tariff:add')")
    @Log(title = "电费配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsElectricityTariff bsElectricityTariff) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsElectricityTariff.setCreateBy(username);
        bsElectricityTariff.setCreateTime(nowDate);
        bsElectricityTariff.setUpdateBy(username);
        bsElectricityTariff.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsElectricityTariff,belongUtil.getBelong());
        return toAjax(bsElectricityTariffService.insertBsElectricityTariff(bsElectricityTariff));
    }

    @ApiOperation("批量新增电费配置")
    @PreAuthorize("@ss.hasPermi('basic:electricity_tariff:add')")
    @Log(title = "电费配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsElectricityTariff> bsElectricityTariffList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsElectricityTariffList).forEach(bsElectricityTariff -> {
            bsElectricityTariff.setCreateBy(username);
            bsElectricityTariff.setCreateTime(nowDate);
            bsElectricityTariff.setUpdateBy(username);
            bsElectricityTariff.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsElectricityTariff,belong);
        });
        return toAjax(bsElectricityTariffService.insertBsElectricityTariffBatch(bsElectricityTariffList));
    }

    @ApiOperation("修改电费配置")
    @PreAuthorize("@ss.hasPermi('basic:electricity_tariff:edit')")
    @Log(title = "电费配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsElectricityTariff bsElectricityTariff) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsElectricityTariff.setUpdateBy(username);
        bsElectricityTariff.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsElectricityTariff,belongUtil.getBelong());
        return toAjax(bsElectricityTariffService.updateBsElectricityTariff(bsElectricityTariff));
    }

    @ApiOperation("批量修改电费配置")
    @PreAuthorize("@ss.hasPermi('basic:electricity_tariff:edit')")
    @Log(title = "电费配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsElectricityTariff> bsElectricityTariffList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsElectricityTariffList).forEach(bsElectricityTariff -> {
            bsElectricityTariff.setUpdateBy(username);
            bsElectricityTariff.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsElectricityTariff,belong);
        });
        return toAjax(bsElectricityTariffService.updateBsElectricityTariffBatch(bsElectricityTariffList));
    }

    @ApiOperation("删除电费配置")
    @PreAuthorize("@ss.hasPermi('basic:electricity_tariff:remove')")
    @Log(title = "电费配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsElectricityTariffService.deleteBsElectricityTariffByIds(ids));
    }
}
