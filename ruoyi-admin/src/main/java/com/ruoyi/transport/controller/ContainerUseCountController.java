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
import com.ruoyi.transport.domain.ContainerUseCount;
import com.ruoyi.transport.service.IContainerUseCountService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱使用次数Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "集装箱使用次数")
@RestController
@RequestMapping("/transport/container_use_count")
public class ContainerUseCountController extends BaseController {
    @Resource
    private IContainerUseCountService containerUseCountService;

    @ApiOperation("查询集装箱使用次数列表")
    @PreAuthorize("@ss.hasPermi('transport:container_use_count:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContainerUseCount containerUseCount) {
        startPage();
        List<ContainerUseCount> list = containerUseCountService.selectContainerUseCountList(containerUseCount);
        return getDataTable(list);
    }

    @ApiOperation("导出集装箱使用次数列表")
    @PreAuthorize("@ss.hasPermi('transport:container_use_count:export')")
    @Log(title = "集装箱使用次数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContainerUseCount containerUseCount) {
        List<ContainerUseCount> list = containerUseCountService.selectContainerUseCountList(containerUseCount);
        ExcelUtil<ContainerUseCount> util = new ExcelUtil<ContainerUseCount>(ContainerUseCount.class);
        util.exportExcel(response, list, "集装箱使用次数数据");
    }

    @ApiOperation("获取集装箱使用次数详细信息")
    @PreAuthorize("@ss.hasPermi('transport:container_use_count:query')")
    @GetMapping(value = "/{containerCode}")
    public AjaxResult getInfo(@PathVariable("containerCode") String containerCode) {
        return success(containerUseCountService.selectContainerUseCountByContainerCode(containerCode));
    }

    @ApiOperation("新增集装箱使用次数")
    @PreAuthorize("@ss.hasPermi('transport:container_use_count:add')")
    @Log(title = "集装箱使用次数", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContainerUseCount containerUseCount) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerUseCount.setCreateBy(username);
        containerUseCount.setCreateTime(nowDate);
        containerUseCount.setUpdateBy(username);
        containerUseCount.setUpdateTime(nowDate);
        return toAjax(containerUseCountService.insertContainerUseCount(containerUseCount));
    }

    @ApiOperation("批量新增集装箱使用次数")
    @PreAuthorize("@ss.hasPermi('transport:container_use_count:add')")
    @Log(title = "集装箱使用次数", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ContainerUseCount> containerUseCountList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerUseCountList).forEach(containerUseCount -> {
            containerUseCount.setCreateBy(username);
            containerUseCount.setCreateTime(nowDate);
            containerUseCount.setUpdateBy(username);
            containerUseCount.setUpdateTime(nowDate);
        });
        return toAjax(containerUseCountService.insertContainerUseCountBatch(containerUseCountList));
    }

    @ApiOperation("修改集装箱使用次数")
    @PreAuthorize("@ss.hasPermi('transport:container_use_count:edit')")
    @Log(title = "集装箱使用次数", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContainerUseCount containerUseCount) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerUseCount.setUpdateBy(username);
        containerUseCount.setUpdateTime(nowDate);
        return toAjax(containerUseCountService.updateContainerUseCount(containerUseCount));
    }

    @ApiOperation("批量修改集装箱使用次数")
    @PreAuthorize("@ss.hasPermi('transport:container_use_count:edit')")
    @Log(title = "集装箱使用次数", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ContainerUseCount> containerUseCountList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerUseCountList).forEach(containerUseCount -> {
            containerUseCount.setUpdateBy(username);
            containerUseCount.setUpdateTime(nowDate);
        });
        return toAjax(containerUseCountService.updateContainerUseCountBatch(containerUseCountList));
    }

    @ApiOperation("删除集装箱使用次数")
    @PreAuthorize("@ss.hasPermi('transport:container_use_count:remove')")
    @Log(title = "集装箱使用次数", businessType = BusinessType.DELETE)
	@DeleteMapping("/{containerCodes}")
    public AjaxResult remove(@PathVariable String[] containerCodes) {
        return toAjax(containerUseCountService.deleteContainerUseCountByContainerCodes(containerCodes));
    }
}
