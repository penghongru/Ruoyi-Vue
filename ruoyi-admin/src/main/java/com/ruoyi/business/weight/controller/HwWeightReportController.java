package com.ruoyi.business.weight.controller;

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
import com.ruoyi.business.weight.domain.HwWeightReport;
import com.ruoyi.business.weight.service.IHwWeightReportService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 称重上报Controller
 *
 * @author hongru
 * @date 2024-09-05
 */
@Api(tags = "称重上报")
@RestController
@RequestMapping("/weight/weight_report")
public class HwWeightReportController extends BaseController {
    @Resource
    private IHwWeightReportService hwWeightReportService;

    @ApiOperation("获取当前称重信息")
    @GetMapping("/current")
    public AjaxResult getCurrentWeightInfo() {
        return AjaxResult.success(hwWeightReportService.getCurrentWeightInfo());
    }

    @ApiOperation("查询称重上报列表")
    @PreAuthorize("@ss.hasPermi('weight:weight_report:list')")
    @GetMapping("/list")
    public TableDataInfo list(HwWeightReport hwWeightReport) {
        startPage();
        List<HwWeightReport> list = hwWeightReportService.selectHwWeightReportList(hwWeightReport);
        return getDataTable(list);
    }

    @ApiOperation("导出称重上报列表")
    @PreAuthorize("@ss.hasPermi('weight:weight_report:export')")
    @Log(title = "称重上报", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HwWeightReport hwWeightReport) {
        List<HwWeightReport> list = hwWeightReportService.selectHwWeightReportList(hwWeightReport);
        ExcelUtil<HwWeightReport> util = new ExcelUtil<HwWeightReport>(HwWeightReport.class);
        util.exportExcel(response, list, "称重上报数据");
    }

    @ApiOperation("获取称重上报详细信息")
    @PreAuthorize("@ss.hasPermi('weight:weight_report:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(hwWeightReportService.selectHwWeightReportById(id));
    }

    @ApiOperation("新增称重上报")
    @PreAuthorize("@ss.hasPermi('weight:weight_report:add')")
    @Log(title = "称重上报", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HwWeightReport hwWeightReport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwWeightReport.setCreateBy(username);
        hwWeightReport.setCreateTime(nowDate);
        hwWeightReport.setUpdateBy(username);
        hwWeightReport.setUpdateTime(nowDate);
        return toAjax(hwWeightReportService.insertHwWeightReport(hwWeightReport));
    }

    @ApiOperation("批量新增称重上报")
    @PreAuthorize("@ss.hasPermi('weight:weight_report:add')")
    @Log(title = "称重上报", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<HwWeightReport> hwWeightReportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwWeightReportList).forEach(hwWeightReport -> {
            hwWeightReport.setCreateBy(username);
            hwWeightReport.setCreateTime(nowDate);
            hwWeightReport.setUpdateBy(username);
            hwWeightReport.setUpdateTime(nowDate);
        });
        return toAjax(hwWeightReportService.insertHwWeightReportBatch(hwWeightReportList));
    }

    @ApiOperation("修改称重上报")
    @PreAuthorize("@ss.hasPermi('weight:weight_report:edit')")
    @Log(title = "称重上报", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HwWeightReport hwWeightReport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwWeightReport.setUpdateBy(username);
        hwWeightReport.setUpdateTime(nowDate);
        return toAjax(hwWeightReportService.updateHwWeightReport(hwWeightReport));
    }

    @ApiOperation("批量修改称重上报")
    @PreAuthorize("@ss.hasPermi('weight:weight_report:edit')")
    @Log(title = "称重上报", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<HwWeightReport> hwWeightReportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwWeightReportList).forEach(hwWeightReport -> {
            hwWeightReport.setUpdateBy(username);
            hwWeightReport.setUpdateTime(nowDate);
        });
        return toAjax(hwWeightReportService.updateHwWeightReportBatch(hwWeightReportList));
    }

    @ApiOperation("删除称重上报")
    @PreAuthorize("@ss.hasPermi('weight:weight_report:remove')")
    @Log(title = "称重上报", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(hwWeightReportService.deleteHwWeightReportByIds(ids));
    }
}
