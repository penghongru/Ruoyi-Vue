package com.ruoyi.business.statistic.controller;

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
import com.ruoyi.business.statistic.domain.BsStatisticSalesTrend;
import com.ruoyi.business.statistic.service.IBsStatisticSalesTrendService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售趋势统计报表Controller
 * 
 * @author hongru
 * @date 2025-02-19
 */
@Api(tags = "销售趋势统计报表")
@RestController
@RequestMapping("/business/statistic_sales_trend")
public class BsStatisticSalesTrendController extends BaseController {
    @Resource
    private IBsStatisticSalesTrendService bsStatisticSalesTrendService;

    @ApiOperation("查询销售趋势统计报表列表")
    @PreAuthorize("@ss.hasPermi('business:statistic_sales_trend:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsStatisticSalesTrend bsStatisticSalesTrend) {
        startPage();
        List<BsStatisticSalesTrend> list = bsStatisticSalesTrendService.selectBsStatisticSalesTrendList(bsStatisticSalesTrend);
        return getDataTable(list);
    }

    @ApiOperation("导出销售趋势统计报表列表")
    @PreAuthorize("@ss.hasPermi('business:statistic_sales_trend:export')")
    @Log(title = "销售趋势统计报表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsStatisticSalesTrend bsStatisticSalesTrend) {
        List<BsStatisticSalesTrend> list = bsStatisticSalesTrendService.selectBsStatisticSalesTrendList(bsStatisticSalesTrend);
        ExcelUtil<BsStatisticSalesTrend> util = new ExcelUtil<BsStatisticSalesTrend>(BsStatisticSalesTrend.class);
        util.exportExcel(response, list, "销售趋势统计报表数据");
    }

    @ApiOperation("获取销售趋势统计报表详细信息")
    @PreAuthorize("@ss.hasPermi('business:statistic_sales_trend:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsStatisticSalesTrendService.selectBsStatisticSalesTrendById(id));
    }

    @ApiOperation("新增销售趋势统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_sales_trend:add')")
    @Log(title = "销售趋势统计报表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsStatisticSalesTrend bsStatisticSalesTrend) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsStatisticSalesTrend.setCreateBy(username);
        bsStatisticSalesTrend.setCreateTime(nowDate);
        bsStatisticSalesTrend.setUpdateBy(username);
        bsStatisticSalesTrend.setUpdateTime(nowDate);
        return toAjax(bsStatisticSalesTrendService.insertBsStatisticSalesTrend(bsStatisticSalesTrend));
    }

    @ApiOperation("批量新增销售趋势统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_sales_trend:add')")
    @Log(title = "销售趋势统计报表", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsStatisticSalesTrend> bsStatisticSalesTrendList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsStatisticSalesTrendList).forEach(bsStatisticSalesTrend -> {
            bsStatisticSalesTrend.setCreateBy(username);
            bsStatisticSalesTrend.setCreateTime(nowDate);
            bsStatisticSalesTrend.setUpdateBy(username);
            bsStatisticSalesTrend.setUpdateTime(nowDate);
        });
        return toAjax(bsStatisticSalesTrendService.insertBsStatisticSalesTrendBatch(bsStatisticSalesTrendList));
    }

    @ApiOperation("修改销售趋势统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_sales_trend:edit')")
    @Log(title = "销售趋势统计报表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsStatisticSalesTrend bsStatisticSalesTrend) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsStatisticSalesTrend.setUpdateBy(username);
        bsStatisticSalesTrend.setUpdateTime(nowDate);
        return toAjax(bsStatisticSalesTrendService.updateBsStatisticSalesTrend(bsStatisticSalesTrend));
    }

    @ApiOperation("批量修改销售趋势统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_sales_trend:edit')")
    @Log(title = "销售趋势统计报表", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsStatisticSalesTrend> bsStatisticSalesTrendList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsStatisticSalesTrendList).forEach(bsStatisticSalesTrend -> {
            bsStatisticSalesTrend.setUpdateBy(username);
            bsStatisticSalesTrend.setUpdateTime(nowDate);
        });
        return toAjax(bsStatisticSalesTrendService.updateBsStatisticSalesTrendBatch(bsStatisticSalesTrendList));
    }

    @ApiOperation("删除销售趋势统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_sales_trend:remove')")
    @Log(title = "销售趋势统计报表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsStatisticSalesTrendService.deleteBsStatisticSalesTrendByIds(ids));
    }
}
