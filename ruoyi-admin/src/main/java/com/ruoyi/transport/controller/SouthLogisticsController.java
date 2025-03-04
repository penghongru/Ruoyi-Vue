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
import com.ruoyi.transport.domain.SouthLogistics;
import com.ruoyi.transport.service.ISouthLogisticsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 南方物流公司Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "南方物流公司")
@RestController
@RequestMapping("/transport/south_logistics")
public class SouthLogisticsController extends BaseController {
    @Resource
    private ISouthLogisticsService southLogisticsService;

    @ApiOperation("查询南方物流公司列表")
    @PreAuthorize("@ss.hasPermi('transport:south_logistics:list')")
    @GetMapping("/list")
    public TableDataInfo list(SouthLogistics southLogistics) {
        startPage();
        List<SouthLogistics> list = southLogisticsService.selectSouthLogisticsList(southLogistics);
        return getDataTable(list);
    }

    @ApiOperation("导出南方物流公司列表")
    @PreAuthorize("@ss.hasPermi('transport:south_logistics:export')")
    @Log(title = "南方物流公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SouthLogistics southLogistics) {
        List<SouthLogistics> list = southLogisticsService.selectSouthLogisticsList(southLogistics);
        ExcelUtil<SouthLogistics> util = new ExcelUtil<SouthLogistics>(SouthLogistics.class);
        util.exportExcel(response, list, "南方物流公司数据");
    }

    @ApiOperation("获取南方物流公司详细信息")
    @PreAuthorize("@ss.hasPermi('transport:south_logistics:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(southLogisticsService.selectSouthLogisticsById(id));
    }

    @ApiOperation("新增南方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:south_logistics:add')")
    @Log(title = "南方物流公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SouthLogistics southLogistics) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        southLogistics.setCreateBy(username);
        southLogistics.setCreateTime(nowDate);
        southLogistics.setUpdateBy(username);
        southLogistics.setUpdateTime(nowDate);
        return toAjax(southLogisticsService.insertSouthLogistics(southLogistics));
    }

    @ApiOperation("批量新增南方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:south_logistics:add')")
    @Log(title = "南方物流公司", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SouthLogistics> southLogisticsList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(southLogisticsList).forEach(southLogistics -> {
            southLogistics.setCreateBy(username);
            southLogistics.setCreateTime(nowDate);
            southLogistics.setUpdateBy(username);
            southLogistics.setUpdateTime(nowDate);
        });
        return toAjax(southLogisticsService.insertSouthLogisticsBatch(southLogisticsList));
    }

    @ApiOperation("修改南方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:south_logistics:edit')")
    @Log(title = "南方物流公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SouthLogistics southLogistics) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        southLogistics.setUpdateBy(username);
        southLogistics.setUpdateTime(nowDate);
        return toAjax(southLogisticsService.updateSouthLogistics(southLogistics));
    }

    @ApiOperation("批量修改南方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:south_logistics:edit')")
    @Log(title = "南方物流公司", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SouthLogistics> southLogisticsList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(southLogisticsList).forEach(southLogistics -> {
            southLogistics.setUpdateBy(username);
            southLogistics.setUpdateTime(nowDate);
        });
        return toAjax(southLogisticsService.updateSouthLogisticsBatch(southLogisticsList));
    }

    @ApiOperation("删除南方物流公司")
    @PreAuthorize("@ss.hasPermi('transport:south_logistics:remove')")
    @Log(title = "南方物流公司", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(southLogisticsService.deleteSouthLogisticsByIds(ids));
    }
}
