package com.ruoyi.transport.controller;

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
import com.ruoyi.transport.domain.NorthLogistics;
import com.ruoyi.transport.service.INorthLogisticsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 北方物流公司Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "北方物流公司")
@RestController
@RequestMapping("/transport/north_logistics")
public class NorthLogisticsController extends BaseController {
    @Resource
    private INorthLogisticsService northLogisticsService;

    @ApiOperation("查询北方物流公司列表")
    @PreAuthorize("@ss.hasPermi('transport:north_logistics:list')")
    @GetMapping("/list")
    public TableDataInfo list(NorthLogistics northLogistics) {
        startPage();
        List<NorthLogistics> list = northLogisticsService.selectNorthLogisticsList(northLogistics);
        return getDataTable(list);
    }

    @ApiOperation("导出北方物流公司列表")
    @PreAuthorize("@ss.hasPermi('transport:north_logistics:export')")
    @Log(title = "北方物流公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NorthLogistics northLogistics) {
        List<NorthLogistics> list = northLogisticsService.selectNorthLogisticsList(northLogistics);
        ExcelUtil<NorthLogistics> util = new ExcelUtil<NorthLogistics>(NorthLogistics.class);
        util.exportExcel(response, list, "北方物流公司数据");
    }

    @ApiOperation("获取北方物流公司详细信息")
    @PreAuthorize("@ss.hasPermi('transport:north_logistics:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(northLogisticsService.selectNorthLogisticsById(id));
    }

    @ApiOperation("新增北方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:north_logistics:add')")
    @Log(title = "北方物流公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody NorthLogistics northLogistics) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        northLogistics.setCreateBy(username);
        northLogistics.setCreateTime(nowDate);
        northLogistics.setUpdateBy(username);
        northLogistics.setUpdateTime(nowDate);
        return toAjax(northLogisticsService.insertNorthLogistics(northLogistics));
    }

    @ApiOperation("批量新增北方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:north_logistics:add')")
    @Log(title = "北方物流公司", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<NorthLogistics> northLogisticsList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(northLogisticsList).forEach(northLogistics -> {
            northLogistics.setCreateBy(username);
            northLogistics.setCreateTime(nowDate);
            northLogistics.setUpdateBy(username);
            northLogistics.setUpdateTime(nowDate);
        });
        return toAjax(northLogisticsService.insertNorthLogisticsBatch(northLogisticsList));
    }

    @ApiOperation("修改北方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:north_logistics:edit')")
    @Log(title = "北方物流公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NorthLogistics northLogistics) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        northLogistics.setUpdateBy(username);
        northLogistics.setUpdateTime(nowDate);
        return toAjax(northLogisticsService.updateNorthLogistics(northLogistics));
    }

    @ApiOperation("批量修改北方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:north_logistics:edit')")
    @Log(title = "北方物流公司", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<NorthLogistics> northLogisticsList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(northLogisticsList).forEach(northLogistics -> {
            northLogistics.setUpdateBy(username);
            northLogistics.setUpdateTime(nowDate);
        });
        return toAjax(northLogisticsService.updateNorthLogisticsBatch(northLogisticsList));
    }

    @ApiOperation("删除北方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:north_logistics:remove')")
    @Log(title = "北方物流公司", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(northLogisticsService.deleteNorthLogisticsByIds(ids));
    }
}
