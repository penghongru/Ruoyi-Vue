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
import com.ruoyi.business.transport.domain.SeaTransport;
import com.ruoyi.business.transport.service.ISeaTransportService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 海运公司Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "海运公司")
@RestController
@RequestMapping("/business/sea_transport")
public class SeaTransportController extends BaseController {
    @Resource
    private ISeaTransportService seaTransportService;

    @ApiOperation("查询海运公司列表")
    @PreAuthorize("@ss.hasPermi('business:sea_transport:list')")
    @GetMapping("/list")
    public TableDataInfo list(SeaTransport seaTransport) {
        startPage();
        List<SeaTransport> list = seaTransportService.selectSeaTransportList(seaTransport);
        return getDataTable(list);
    }

    @ApiOperation("导出海运公司列表")
    @PreAuthorize("@ss.hasPermi('business:sea_transport:export')")
    @Log(title = "海运公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SeaTransport seaTransport) {
        List<SeaTransport> list = seaTransportService.selectSeaTransportList(seaTransport);
        ExcelUtil<SeaTransport> util = new ExcelUtil<SeaTransport>(SeaTransport.class);
        util.exportExcel(response, list, "海运公司数据");
    }

    @ApiOperation("获取海运公司详细信息")
    @PreAuthorize("@ss.hasPermi('business:sea_transport:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(seaTransportService.selectSeaTransportById(id));
    }

    @ApiOperation("新增海运公司")
    @PreAuthorize("@ss.hasPermi('business:sea_transport:add')")
    @Log(title = "海运公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SeaTransport seaTransport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        seaTransport.setCreateBy(username);
        seaTransport.setCreateTime(nowDate);
        seaTransport.setUpdateBy(username);
        seaTransport.setUpdateTime(nowDate);
        return toAjax(seaTransportService.insertSeaTransport(seaTransport));
    }

    @ApiOperation("批量新增海运公司")
    @PreAuthorize("@ss.hasPermi('business:sea_transport:add')")
    @Log(title = "海运公司", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SeaTransport> seaTransportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(seaTransportList).forEach(seaTransport -> {
            seaTransport.setCreateBy(username);
            seaTransport.setCreateTime(nowDate);
            seaTransport.setUpdateBy(username);
            seaTransport.setUpdateTime(nowDate);
        });
        return toAjax(seaTransportService.insertSeaTransportBatch(seaTransportList));
    }

    @ApiOperation("修改海运公司")
    @PreAuthorize("@ss.hasPermi('business:sea_transport:edit')")
    @Log(title = "海运公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SeaTransport seaTransport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        seaTransport.setUpdateBy(username);
        seaTransport.setUpdateTime(nowDate);
        return toAjax(seaTransportService.updateSeaTransport(seaTransport));
    }

    @ApiOperation("批量修改海运公司")
    @PreAuthorize("@ss.hasPermi('business:sea_transport:edit')")
    @Log(title = "海运公司", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SeaTransport> seaTransportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(seaTransportList).forEach(seaTransport -> {
            seaTransport.setUpdateBy(username);
            seaTransport.setUpdateTime(nowDate);
        });
        return toAjax(seaTransportService.updateSeaTransportBatch(seaTransportList));
    }

    @ApiOperation("删除海运公司")
    @PreAuthorize("@ss.hasPermi('business:sea_transport:remove')")
    @Log(title = "海运公司", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(seaTransportService.deleteSeaTransportByIds(ids));
    }
}
