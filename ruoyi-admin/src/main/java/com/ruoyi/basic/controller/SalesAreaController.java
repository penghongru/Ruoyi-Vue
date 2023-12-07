package com.ruoyi.basic.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.basic.domain.SalesArea;
import com.ruoyi.basic.service.ISalesAreaService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售区域Controller
 * 
 * @author hongru
 * @date 2023-12-07
 */
@RestController
@RequestMapping("/basic/sales_area")
public class SalesAreaController extends BaseController {
    @Resource
    private ISalesAreaService salesAreaService;

    /**
     * 查询销售区域列表
     */
    @PreAuthorize("@ss.hasPermi('basic:sales_area:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesArea salesArea) {
        startPage();
        List<SalesArea> list = salesAreaService.selectSalesAreaList(salesArea);
        return getDataTableWrapper(list,v -> salesAreaService.wrapper(v));
    }

    /**
     * 导出销售区域列表
     */
    @PreAuthorize("@ss.hasPermi('basic:sales_area:export')")
    @Log(title = "销售区域", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesArea salesArea) {
        List<SalesArea> list = salesAreaService.selectSalesAreaList(salesArea);
        ExcelUtil<SalesArea> util = new ExcelUtil<SalesArea>(SalesArea.class);
        util.exportExcel(response, list, "销售区域数据");
    }

    /**
     * 获取销售区域详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:sales_area:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(salesAreaService.wrapper(salesAreaService.selectSalesAreaById(id)));
    }

    /**
     * 新增销售区域
     */
    @PreAuthorize("@ss.hasPermi('basic:sales_area:add')")
    @Log(title = "销售区域", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesArea salesArea) {
        return AjaxResult.success(salesAreaService.insertSalesArea(salesArea));
    }

    /**
     * 修改销售区域
     */
    @PreAuthorize("@ss.hasPermi('basic:sales_area:edit')")
    @Log(title = "销售区域", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesArea salesArea) {
        return AjaxResult.success(salesAreaService.updateSalesArea(salesArea));
    }

    /**
     * 删除销售区域
     */
    @PreAuthorize("@ss.hasPermi('basic:sales_area:remove')")
    @Log(title = "销售区域", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(salesAreaService.deleteSalesAreaByIds(ids));
    }
}
