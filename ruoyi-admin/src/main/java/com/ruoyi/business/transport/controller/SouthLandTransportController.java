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
import com.ruoyi.business.transport.domain.SouthLandTransport;
import com.ruoyi.business.transport.service.ISouthLandTransportService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 南方物流公司Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "南方物流公司")
@RestController
@RequestMapping("/business/south_land_transport")
public class SouthLandTransportController extends BaseController {
    @Resource
    private ISouthLandTransportService southLandTransportService;

    @ApiOperation("查询南方物流公司列表")
    @PreAuthorize("@ss.hasPermi('business:south_land_transport:list')")
    @GetMapping("/list")
    public TableDataInfo list(SouthLandTransport southLandTransport) {
        startPage();
        List<SouthLandTransport> list = southLandTransportService.selectSouthLandTransportList(southLandTransport);
        return getDataTable(list);
    }

    @ApiOperation("导出南方物流公司列表")
    @PreAuthorize("@ss.hasPermi('business:south_land_transport:export')")
    @Log(title = "南方物流公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SouthLandTransport southLandTransport) {
        List<SouthLandTransport> list = southLandTransportService.selectSouthLandTransportList(southLandTransport);
        ExcelUtil<SouthLandTransport> util = new ExcelUtil<SouthLandTransport>(SouthLandTransport.class);
        util.exportExcel(response, list, "南方物流公司数据");
    }

    @ApiOperation("获取南方物流公司详细信息")
    @PreAuthorize("@ss.hasPermi('business:south_land_transport:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(southLandTransportService.selectSouthLandTransportById(id));
    }

    @ApiOperation("新增南方物流公司")
    @PreAuthorize("@ss.hasPermi('business:south_land_transport:add')")
    @Log(title = "南方物流公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SouthLandTransport southLandTransport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        southLandTransport.setCreateBy(username);
        southLandTransport.setCreateTime(nowDate);
        southLandTransport.setUpdateBy(username);
        southLandTransport.setUpdateTime(nowDate);
        return toAjax(southLandTransportService.insertSouthLandTransport(southLandTransport));
    }

    @ApiOperation("批量新增南方物流公司")
    @PreAuthorize("@ss.hasPermi('business:south_land_transport:add')")
    @Log(title = "南方物流公司", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SouthLandTransport> southLandTransportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(southLandTransportList).forEach(southLandTransport -> {
            southLandTransport.setCreateBy(username);
            southLandTransport.setCreateTime(nowDate);
            southLandTransport.setUpdateBy(username);
            southLandTransport.setUpdateTime(nowDate);
        });
        return toAjax(southLandTransportService.insertSouthLandTransportBatch(southLandTransportList));
    }

    @ApiOperation("修改南方物流公司")
    @PreAuthorize("@ss.hasPermi('business:south_land_transport:edit')")
    @Log(title = "南方物流公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SouthLandTransport southLandTransport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        southLandTransport.setUpdateBy(username);
        southLandTransport.setUpdateTime(nowDate);
        return toAjax(southLandTransportService.updateSouthLandTransport(southLandTransport));
    }

    @ApiOperation("批量修改南方物流公司")
    @PreAuthorize("@ss.hasPermi('business:south_land_transport:edit')")
    @Log(title = "南方物流公司", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SouthLandTransport> southLandTransportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(southLandTransportList).forEach(southLandTransport -> {
            southLandTransport.setUpdateBy(username);
            southLandTransport.setUpdateTime(nowDate);
        });
        return toAjax(southLandTransportService.updateSouthLandTransportBatch(southLandTransportList));
    }

    @ApiOperation("删除南方物流公司")
    @PreAuthorize("@ss.hasPermi('business:south_land_transport:remove')")
    @Log(title = "南方物流公司", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(southLandTransportService.deleteSouthLandTransportByIds(ids));
    }
}
