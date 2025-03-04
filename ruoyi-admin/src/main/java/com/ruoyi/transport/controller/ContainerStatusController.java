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
import com.ruoyi.transport.domain.ContainerStatus;
import com.ruoyi.transport.service.IContainerStatusService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱状态Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "集装箱状态")
@RestController
@RequestMapping("/transport/container_status")
public class ContainerStatusController extends BaseController {
    @Resource
    private IContainerStatusService containerStatusService;

    @ApiOperation("查询集装箱状态列表")
    @PreAuthorize("@ss.hasPermi('transport:container_status:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContainerStatus containerStatus) {
        startPage();
        List<ContainerStatus> list = containerStatusService.selectContainerStatusList(containerStatus);
        return getDataTable(list);
    }

    @ApiOperation("导出集装箱状态列表")
    @PreAuthorize("@ss.hasPermi('transport:container_status:export')")
    @Log(title = "集装箱状态", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContainerStatus containerStatus) {
        List<ContainerStatus> list = containerStatusService.selectContainerStatusList(containerStatus);
        ExcelUtil<ContainerStatus> util = new ExcelUtil<ContainerStatus>(ContainerStatus.class);
        util.exportExcel(response, list, "集装箱状态数据");
    }

    @ApiOperation("获取集装箱状态详细信息")
    @PreAuthorize("@ss.hasPermi('transport:container_status:query')")
    @GetMapping(value = "/{containerCode}")
    public AjaxResult getInfo(@PathVariable("containerCode") String containerCode) {
        return success(containerStatusService.selectContainerStatusByContainerCode(containerCode));
    }

    @ApiOperation("新增集装箱状态")
    @PreAuthorize("@ss.hasPermi('transport:container_status:add')")
    @Log(title = "集装箱状态", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContainerStatus containerStatus) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerStatus.setCreateBy(username);
        containerStatus.setCreateTime(nowDate);
        containerStatus.setUpdateBy(username);
        containerStatus.setUpdateTime(nowDate);
        return toAjax(containerStatusService.insertContainerStatus(containerStatus));
    }

    @ApiOperation("批量新增集装箱状态")
    @PreAuthorize("@ss.hasPermi('transport:container_status:add')")
    @Log(title = "集装箱状态", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ContainerStatus> containerStatusList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerStatusList).forEach(containerStatus -> {
            containerStatus.setCreateBy(username);
            containerStatus.setCreateTime(nowDate);
            containerStatus.setUpdateBy(username);
            containerStatus.setUpdateTime(nowDate);
        });
        return toAjax(containerStatusService.insertContainerStatusBatch(containerStatusList));
    }

    @ApiOperation("修改集装箱状态")
    @PreAuthorize("@ss.hasPermi('transport:container_status:edit')")
    @Log(title = "集装箱状态", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContainerStatus containerStatus) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerStatus.setUpdateBy(username);
        containerStatus.setUpdateTime(nowDate);
        return toAjax(containerStatusService.updateContainerStatus(containerStatus));
    }

    @ApiOperation("批量修改集装箱状态")
    @PreAuthorize("@ss.hasPermi('transport:container_status:edit')")
    @Log(title = "集装箱状态", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ContainerStatus> containerStatusList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerStatusList).forEach(containerStatus -> {
            containerStatus.setUpdateBy(username);
            containerStatus.setUpdateTime(nowDate);
        });
        return toAjax(containerStatusService.updateContainerStatusBatch(containerStatusList));
    }

    @ApiOperation("删除集装箱状态")
    @PreAuthorize("@ss.hasPermi('transport:container_status:remove')")
    @Log(title = "集装箱状态", businessType = BusinessType.DELETE)
	@DeleteMapping("/{containerCodes}")
    public AjaxResult remove(@PathVariable String[] containerCodes) {
        return toAjax(containerStatusService.deleteContainerStatusByContainerCodes(containerCodes));
    }
}
