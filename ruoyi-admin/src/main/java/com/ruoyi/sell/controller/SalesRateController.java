package com.ruoyi.sell.controller;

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
import com.ruoyi.sell.domain.SalesRate;
import com.ruoyi.sell.service.ISalesRateService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售评分Controller
 * 
 * @author hongru
 * @date 2023-12-17
 */
@RestController
@RequestMapping("/sell/sales_order_rate")
public class SalesRateController extends BaseController {
    @Resource
    private ISalesRateService salesRateService;

    /**
     * 查询销售评分列表
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_rate:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesRate salesRate) {
        startPage();
        List<SalesRate> list = salesRateService.selectSalesRateList(salesRate);
        return getDataTableWrapper(list,v-> salesRateService.wrapper(v));
    }

    /**
     * 导出销售评分列表
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_rate:export')")
    @Log(title = "销售评分", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesRate salesRate) {
        List<SalesRate> list = salesRateService.selectSalesRateList(salesRate);
        ExcelUtil<SalesRate> util = new ExcelUtil<SalesRate>(SalesRate.class);
        util.exportExcel(response, list, "销售评分数据");
    }

    /**
     * 获取销售评分详细信息
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_rate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(salesRateService.wrapper(salesRateService.selectSalesRateById(id)));
    }

    /**
     * 新增销售评分
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_rate:add')")
    @Log(title = "销售评分", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesRate salesRate) {
        return AjaxResult.success(salesRateService.insertSalesRate(salesRate));
    }

    /**
     * 修改销售评分
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_rate:edit')")
    @Log(title = "销售评分", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesRate salesRate) {
        return AjaxResult.success(salesRateService.updateSalesRate(salesRate));
    }

    /**
     * 删除销售评分
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_rate:remove')")
    @Log(title = "销售评分", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(salesRateService.deleteSalesRateByIds(ids));
    }
}
