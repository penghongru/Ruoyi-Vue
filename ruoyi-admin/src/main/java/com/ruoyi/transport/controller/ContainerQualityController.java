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
import com.ruoyi.transport.domain.ContainerQuality;
import com.ruoyi.transport.service.IContainerQualityService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱质检Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "集装箱质检")
@RestController
@RequestMapping("/transport/container_quality")
public class ContainerQualityController extends BaseController {
    @Resource
    private IContainerQualityService containerQualityService;

    @ApiOperation("查询集装箱质检列表")
    @PreAuthorize("@ss.hasPermi('transport:container_quality:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContainerQuality containerQuality) {
        startPage();
        List<ContainerQuality> list = containerQualityService.selectContainerQualityList(containerQuality);
        return getDataTable(list);
    }

    @ApiOperation("导出集装箱质检列表")
    @PreAuthorize("@ss.hasPermi('transport:container_quality:export')")
    @Log(title = "集装箱质检", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContainerQuality containerQuality) {
        List<ContainerQuality> list = containerQualityService.selectContainerQualityList(containerQuality);
        ExcelUtil<ContainerQuality> util = new ExcelUtil<ContainerQuality>(ContainerQuality.class);
        util.exportExcel(response, list, "集装箱质检数据");
    }

    @ApiOperation("获取集装箱质检详细信息")
    @PreAuthorize("@ss.hasPermi('transport:container_quality:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(containerQualityService.selectContainerQualityById(id));
    }

    @ApiOperation("新增集装箱质检")
    @PreAuthorize("@ss.hasPermi('transport:container_quality:add')")
    @Log(title = "集装箱质检", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContainerQuality containerQuality) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerQuality.setCreateBy(username);
        containerQuality.setCreateTime(nowDate);
        containerQuality.setUpdateBy(username);
        containerQuality.setUpdateTime(nowDate);
        return toAjax(containerQualityService.insertContainerQuality(containerQuality));
    }

    @ApiOperation("批量新增集装箱质检")
    @PreAuthorize("@ss.hasPermi('transport:container_quality:add')")
    @Log(title = "集装箱质检", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ContainerQuality> containerQualityList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerQualityList).forEach(containerQuality -> {
            containerQuality.setCreateBy(username);
            containerQuality.setCreateTime(nowDate);
            containerQuality.setUpdateBy(username);
            containerQuality.setUpdateTime(nowDate);
        });
        return toAjax(containerQualityService.insertContainerQualityBatch(containerQualityList));
    }

    @ApiOperation("修改集装箱质检")
    @PreAuthorize("@ss.hasPermi('transport:container_quality:edit')")
    @Log(title = "集装箱质检", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContainerQuality containerQuality) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerQuality.setUpdateBy(username);
        containerQuality.setUpdateTime(nowDate);
        return toAjax(containerQualityService.updateContainerQuality(containerQuality));
    }

    @ApiOperation("批量修改集装箱质检")
    @PreAuthorize("@ss.hasPermi('transport:container_quality:edit')")
    @Log(title = "集装箱质检", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ContainerQuality> containerQualityList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerQualityList).forEach(containerQuality -> {
            containerQuality.setUpdateBy(username);
            containerQuality.setUpdateTime(nowDate);
        });
        return toAjax(containerQualityService.updateContainerQualityBatch(containerQualityList));
    }

    @ApiOperation("删除集装箱质检")
    @PreAuthorize("@ss.hasPermi('transport:container_quality:remove')")
    @Log(title = "集装箱质检", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(containerQualityService.deleteContainerQualityByIds(ids));
    }
}
