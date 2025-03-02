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
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "集装箱")
@RestController
@RequestMapping("/business/container")
public class ContainerController extends BaseController {
    @Resource
    private IContainerService containerService;

    @ApiOperation("查询集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:container:list')")
    @GetMapping("/list")
    public TableDataInfo list(Container container) {
        startPage();
        List<Container> list = containerService.selectContainerList(container);
        return getDataTable(list);
    }

    @ApiOperation("导出集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:container:export')")
    @Log(title = "集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Container container) {
        List<Container> list = containerService.selectContainerList(container);
        ExcelUtil<Container> util = new ExcelUtil<Container>(Container.class);
        util.exportExcel(response, list, "集装箱数据");
    }

    @ApiOperation("获取集装箱详细信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(containerService.selectContainerById(id));
    }

    @ApiOperation("新增集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:add')")
    @Log(title = "集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Container container) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        container.setCreateBy(username);
        container.setCreateTime(nowDate);
        container.setUpdateBy(username);
        container.setUpdateTime(nowDate);
        return toAjax(containerService.insertContainer(container));
    }

    @ApiOperation("批量新增集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:add')")
    @Log(title = "集装箱", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Container> containerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerList).forEach(container -> {
            container.setCreateBy(username);
            container.setCreateTime(nowDate);
            container.setUpdateBy(username);
            container.setUpdateTime(nowDate);
        });
        return toAjax(containerService.insertContainerBatch(containerList));
    }

    @ApiOperation("修改集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:edit')")
    @Log(title = "集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Container container) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        container.setUpdateBy(username);
        container.setUpdateTime(nowDate);
        return toAjax(containerService.updateContainer(container));
    }

    @ApiOperation("批量修改集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:edit')")
    @Log(title = "集装箱", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Container> containerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerList).forEach(container -> {
            container.setUpdateBy(username);
            container.setUpdateTime(nowDate);
        });
        return toAjax(containerService.updateContainerBatch(containerList));
    }

    @ApiOperation("删除集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:remove')")
    @Log(title = "集装箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(containerService.deleteContainerByIds(ids));
    }
}
