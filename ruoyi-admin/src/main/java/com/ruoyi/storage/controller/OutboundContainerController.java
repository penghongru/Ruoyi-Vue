package com.ruoyi.storage.controller;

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
import com.ruoyi.storage.domain.OutboundContainer;
import com.ruoyi.storage.service.IOutboundContainerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库集装箱Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "出库集装箱")
@RestController
@RequestMapping("/business/outbound_container")
public class OutboundContainerController extends BaseController {
    @Resource
    private IOutboundContainerService outboundContainerService;

    @ApiOperation("查询出库集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:outbound_container:list')")
    @GetMapping("/list")
    public TableDataInfo list(OutboundContainer outboundContainer) {
        startPage();
        List<OutboundContainer> list = outboundContainerService.selectOutboundContainerList(outboundContainer);
        return getDataTable(list);
    }

    @ApiOperation("导出出库集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:outbound_container:export')")
    @Log(title = "出库集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OutboundContainer outboundContainer) {
        List<OutboundContainer> list = outboundContainerService.selectOutboundContainerList(outboundContainer);
        ExcelUtil<OutboundContainer> util = new ExcelUtil<OutboundContainer>(OutboundContainer.class);
        util.exportExcel(response, list, "出库集装箱数据");
    }

    @ApiOperation("获取出库集装箱详细信息")
    @PreAuthorize("@ss.hasPermi('business:outbound_container:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(outboundContainerService.selectOutboundContainerById(id));
    }

    @ApiOperation("新增出库集装箱")
    @PreAuthorize("@ss.hasPermi('business:outbound_container:add')")
    @Log(title = "出库集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OutboundContainer outboundContainer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundContainer.setCreateBy(username);
        outboundContainer.setCreateTime(nowDate);
        outboundContainer.setUpdateBy(username);
        outboundContainer.setUpdateTime(nowDate);
        return toAjax(outboundContainerService.insertOutboundContainer(outboundContainer));
    }

    @ApiOperation("批量新增出库集装箱")
    @PreAuthorize("@ss.hasPermi('business:outbound_container:add')")
    @Log(title = "出库集装箱", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OutboundContainer> outboundContainerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundContainerList).forEach(outboundContainer -> {
            outboundContainer.setCreateBy(username);
            outboundContainer.setCreateTime(nowDate);
            outboundContainer.setUpdateBy(username);
            outboundContainer.setUpdateTime(nowDate);
        });
        return toAjax(outboundContainerService.insertOutboundContainerBatch(outboundContainerList));
    }

    @ApiOperation("修改出库集装箱")
    @PreAuthorize("@ss.hasPermi('business:outbound_container:edit')")
    @Log(title = "出库集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OutboundContainer outboundContainer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundContainer.setUpdateBy(username);
        outboundContainer.setUpdateTime(nowDate);
        return toAjax(outboundContainerService.updateOutboundContainer(outboundContainer));
    }

    @ApiOperation("批量修改出库集装箱")
    @PreAuthorize("@ss.hasPermi('business:outbound_container:edit')")
    @Log(title = "出库集装箱", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OutboundContainer> outboundContainerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundContainerList).forEach(outboundContainer -> {
            outboundContainer.setUpdateBy(username);
            outboundContainer.setUpdateTime(nowDate);
        });
        return toAjax(outboundContainerService.updateOutboundContainerBatch(outboundContainerList));
    }

    @ApiOperation("删除出库集装箱")
    @PreAuthorize("@ss.hasPermi('business:outbound_container:remove')")
    @Log(title = "出库集装箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(outboundContainerService.deleteOutboundContainerByIds(ids));
    }
}
