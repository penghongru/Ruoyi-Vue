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
import com.ruoyi.transport.domain.ContainerPound;
import com.ruoyi.transport.service.IContainerPoundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱称重Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "集装箱称重")
@RestController
@RequestMapping("/transport/container_pound")
public class ContainerPoundController extends BaseController {
    @Resource
    private IContainerPoundService containerPoundService;

    @ApiOperation("查询集装箱称重列表")
    @PreAuthorize("@ss.hasPermi('transport:container_pound:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContainerPound containerPound) {
        startPage();
        List<ContainerPound> list = containerPoundService.selectContainerPoundList(containerPound);
        return getDataTable(list);
    }

    @ApiOperation("导出集装箱称重列表")
    @PreAuthorize("@ss.hasPermi('transport:container_pound:export')")
    @Log(title = "集装箱称重", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContainerPound containerPound) {
        List<ContainerPound> list = containerPoundService.selectContainerPoundList(containerPound);
        ExcelUtil<ContainerPound> util = new ExcelUtil<ContainerPound>(ContainerPound.class);
        util.exportExcel(response, list, "集装箱称重数据");
    }

    @ApiOperation("获取集装箱称重详细信息")
    @PreAuthorize("@ss.hasPermi('transport:container_pound:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(containerPoundService.selectContainerPoundById(id));
    }

    @ApiOperation("新增集装箱称重")
    @PreAuthorize("@ss.hasPermi('transport:container_pound:add')")
    @Log(title = "集装箱称重", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContainerPound containerPound) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerPound.setCreateBy(username);
        containerPound.setCreateTime(nowDate);
        containerPound.setUpdateBy(username);
        containerPound.setUpdateTime(nowDate);
        return toAjax(containerPoundService.insertContainerPound(containerPound));
    }

    @ApiOperation("批量新增集装箱称重")
    @PreAuthorize("@ss.hasPermi('transport:container_pound:add')")
    @Log(title = "集装箱称重", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ContainerPound> containerPoundList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerPoundList).forEach(containerPound -> {
            containerPound.setCreateBy(username);
            containerPound.setCreateTime(nowDate);
            containerPound.setUpdateBy(username);
            containerPound.setUpdateTime(nowDate);
        });
        return toAjax(containerPoundService.insertContainerPoundBatch(containerPoundList));
    }

    @ApiOperation("修改集装箱称重")
    @PreAuthorize("@ss.hasPermi('transport:container_pound:edit')")
    @Log(title = "集装箱称重", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContainerPound containerPound) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerPound.setUpdateBy(username);
        containerPound.setUpdateTime(nowDate);
        return toAjax(containerPoundService.updateContainerPound(containerPound));
    }

    @ApiOperation("批量修改集装箱称重")
    @PreAuthorize("@ss.hasPermi('transport:container_pound:edit')")
    @Log(title = "集装箱称重", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ContainerPound> containerPoundList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerPoundList).forEach(containerPound -> {
            containerPound.setUpdateBy(username);
            containerPound.setUpdateTime(nowDate);
        });
        return toAjax(containerPoundService.updateContainerPoundBatch(containerPoundList));
    }

    @ApiOperation("删除集装箱称重")
    @PreAuthorize("@ss.hasPermi('transport:container_pound:remove')")
    @Log(title = "集装箱称重", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(containerPoundService.deleteContainerPoundByIds(ids));
    }
}
