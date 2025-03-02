package com.ruoyi.business.transport.controller;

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
import com.ruoyi.business.transport.domain.NorthLandTransport;
import com.ruoyi.business.transport.service.INorthLandTransportService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 北方运输车队Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "北方运输车队")
@RestController
@RequestMapping("/business/north_land_transport")
public class NorthLandTransportController extends BaseController {
    @Resource
    private INorthLandTransportService northLandTransportService;

    @ApiOperation("查询北方运输车队列表")
    @PreAuthorize("@ss.hasPermi('business:north_land_transport:list')")
    @GetMapping("/list")
    public TableDataInfo list(NorthLandTransport northLandTransport) {
        startPage();
        List<NorthLandTransport> list = northLandTransportService.selectNorthLandTransportList(northLandTransport);
        return getDataTable(list);
    }

    @ApiOperation("导出北方运输车队列表")
    @PreAuthorize("@ss.hasPermi('business:north_land_transport:export')")
    @Log(title = "北方运输车队", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NorthLandTransport northLandTransport) {
        List<NorthLandTransport> list = northLandTransportService.selectNorthLandTransportList(northLandTransport);
        ExcelUtil<NorthLandTransport> util = new ExcelUtil<NorthLandTransport>(NorthLandTransport.class);
        util.exportExcel(response, list, "北方运输车队数据");
    }

    @ApiOperation("获取北方运输车队详细信息")
    @PreAuthorize("@ss.hasPermi('business:north_land_transport:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(northLandTransportService.selectNorthLandTransportById(id));
    }

    @ApiOperation("新增北方运输车队")
    @PreAuthorize("@ss.hasPermi('business:north_land_transport:add')")
    @Log(title = "北方运输车队", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody NorthLandTransport northLandTransport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        northLandTransport.setCreateBy(username);
        northLandTransport.setCreateTime(nowDate);
        northLandTransport.setUpdateBy(username);
        northLandTransport.setUpdateTime(nowDate);
        return toAjax(northLandTransportService.insertNorthLandTransport(northLandTransport));
    }

    @ApiOperation("批量新增北方运输车队")
    @PreAuthorize("@ss.hasPermi('business:north_land_transport:add')")
    @Log(title = "北方运输车队", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<NorthLandTransport> northLandTransportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(northLandTransportList).forEach(northLandTransport -> {
            northLandTransport.setCreateBy(username);
            northLandTransport.setCreateTime(nowDate);
            northLandTransport.setUpdateBy(username);
            northLandTransport.setUpdateTime(nowDate);
        });
        return toAjax(northLandTransportService.insertNorthLandTransportBatch(northLandTransportList));
    }

    @ApiOperation("修改北方运输车队")
    @PreAuthorize("@ss.hasPermi('business:north_land_transport:edit')")
    @Log(title = "北方运输车队", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NorthLandTransport northLandTransport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        northLandTransport.setUpdateBy(username);
        northLandTransport.setUpdateTime(nowDate);
        return toAjax(northLandTransportService.updateNorthLandTransport(northLandTransport));
    }

    @ApiOperation("批量修改北方运输车队")
    @PreAuthorize("@ss.hasPermi('business:north_land_transport:edit')")
    @Log(title = "北方运输车队", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<NorthLandTransport> northLandTransportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(northLandTransportList).forEach(northLandTransport -> {
            northLandTransport.setUpdateBy(username);
            northLandTransport.setUpdateTime(nowDate);
        });
        return toAjax(northLandTransportService.updateNorthLandTransportBatch(northLandTransportList));
    }

    @ApiOperation("删除北方运输车队")
    @PreAuthorize("@ss.hasPermi('business:north_land_transport:remove')")
    @Log(title = "北方运输车队", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(northLandTransportService.deleteNorthLandTransportByIds(ids));
    }
}
