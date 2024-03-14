package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.SaleArea;
import com.ruoyi.business.service.ISaleAreaService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售区域Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "销售区域")
@RestController
@RequestMapping("/business/sales_area")
public class SaleAreaController extends BaseController {
    @Resource
    private ISaleAreaService saleAreaService;

    @ApiOperation("查询销售区域列表")
    @PreAuthorize("@ss.hasPermi('business:sales_area:list')")
    @GetMapping("/list")
    public TableDataInfo list(SaleArea saleArea) {
        startPage();
        List<SaleArea> list = saleAreaService.selectSaleAreaList(saleArea);
        return getDataTable(list);
    }

    @ApiOperation("导出销售区域列表")
    @PreAuthorize("@ss.hasPermi('business:sales_area:export')")
    @Log(title = "销售区域", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SaleArea saleArea) {
        List<SaleArea> list = saleAreaService.selectSaleAreaList(saleArea);
        ExcelUtil<SaleArea> util = new ExcelUtil<SaleArea>(SaleArea.class);
        util.exportExcel(response, list, "销售区域数据");
    }

    @ApiOperation("获取销售区域详细信息")
    @PreAuthorize("@ss.hasPermi('business:sales_area:query')")
    @GetMapping(value = "/{saleAreaId}")
    public AjaxResult getInfo(@PathVariable("saleAreaId") Long saleAreaId) {
        return success(saleAreaService.selectSaleAreaBySaleAreaId(saleAreaId));
    }

    @ApiOperation("新增销售区域")
    @PreAuthorize("@ss.hasPermi('business:sales_area:add')")
    @Log(title = "销售区域", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SaleArea saleArea) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        saleArea.setCreateBy(username);
        saleArea.setCreateTime(nowDate);
        saleArea.setUpdateBy(username);
        saleArea.setUpdateTime(nowDate);
        return toAjax(saleAreaService.insertSaleArea(saleArea));
    }

    @ApiOperation("批量新增销售区域")
    @PreAuthorize("@ss.hasPermi('business:sales_area:add')")
    @Log(title = "销售区域", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SaleArea> saleAreaList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(saleAreaList).forEach(saleArea -> {
            saleArea.setCreateBy(username);
            saleArea.setCreateTime(nowDate);
            saleArea.setUpdateBy(username);
            saleArea.setUpdateTime(nowDate);
        });
        return toAjax(saleAreaService.insertSaleAreaBatch(saleAreaList));
    }

    @ApiOperation("修改销售区域")
    @PreAuthorize("@ss.hasPermi('business:sales_area:edit')")
    @Log(title = "销售区域", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SaleArea saleArea) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        saleArea.setUpdateBy(username);
        saleArea.setUpdateTime(nowDate);
        return toAjax(saleAreaService.updateSaleArea(saleArea));
    }

    @ApiOperation("批量修改销售区域")
    @PreAuthorize("@ss.hasPermi('business:sales_area:edit')")
    @Log(title = "销售区域", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SaleArea> saleAreaList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(saleAreaList).forEach(saleArea -> {
            saleArea.setUpdateBy(username);
            saleArea.setUpdateTime(nowDate);
        });
        return toAjax(saleAreaService.updateSaleAreaBatch(saleAreaList));
    }

    @ApiOperation("删除销售区域")
    @PreAuthorize("@ss.hasPermi('business:sales_area:remove')")
    @Log(title = "销售区域", businessType = BusinessType.DELETE)
	@DeleteMapping("/{saleAreaIds}")
    public AjaxResult remove(@PathVariable Long[] saleAreaIds) {
        return toAjax(saleAreaService.deleteSaleAreaBySaleAreaIds(saleAreaIds));
    }
}
