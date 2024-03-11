package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.Container;
import com.ruoyi.business.service.IContainerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱Controller
 * 
 * @author hongru
 * @date 2024-03-12
 */
@RestController
@RequestMapping("/business/container")
public class ContainerController extends BaseController {
    @Resource
    private IContainerService containerService;

    /**
     * 查询集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('business:container:list')")
    @GetMapping("/list")
    public TableDataInfo list(Container container) {
        startPage();
        List<Container> list = containerService.selectContainerList(container);
        return getDataTable(list);
    }

    /**
     * 导出集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('business:container:export')")
    @Log(title = "集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Container container) {
        List<Container> list = containerService.selectContainerList(container);
        ExcelUtil<Container> util = new ExcelUtil<Container>(Container.class);
        util.exportExcel(response, list, "集装箱数据");
    }

    /**
     * 获取集装箱详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/{containerId}")
    public AjaxResult getInfo(@PathVariable("containerId") Long containerId) {
        return success(containerService.selectContainerByContainerId(containerId));
    }

    /**
     * 新增集装箱
     */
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

    /**
     * 批量新增集装箱
     */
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

    /**
     * 修改集装箱
     */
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

    /**
     * 批量修改集装箱
     */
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

    /**
     * 删除集装箱
     */
    @PreAuthorize("@ss.hasPermi('business:container:remove')")
    @Log(title = "集装箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{containerIds}")
    public AjaxResult remove(@PathVariable Long[] containerIds) {
        return toAjax(containerService.deleteContainerByContainerIds(containerIds));
    }
}
