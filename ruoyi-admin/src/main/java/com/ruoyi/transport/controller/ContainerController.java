package com.ruoyi.transport.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱Controller
 *
 * @author hongru
 * @date 2023-12-21
 */
@RestController
@RequestMapping("/transport/package")
public class ContainerController extends BaseController {
    @Resource
    private IContainerService containerService;

    /**
     * 查询集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('transport:package:list')")
    @GetMapping("/list")
    public TableDataInfo list(Container container) {
        startPage();
        List<Container> list = containerService.selectContainerList(container);
        return getDataTableWrapper(list, v -> containerService.wrapper(v));
    }

    /**
     * 导出集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('transport:package:export')")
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
    @PreAuthorize("@ss.hasPermi('transport:package:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(containerService.wrapper(containerService.selectContainerById(id)));
    }

    /**
     * 新增集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:package:add')")
    @Log(title = "集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Container container) {
        return AjaxResult.success(containerService.insertContainer(container));
    }

    /**
     * 修改集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:package:edit')")
    @Log(title = "集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Container container) {
        return AjaxResult.success(containerService.updateContainer(container));
    }

    /**
     * 删除集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:package:remove')")
    @Log(title = "集装箱", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(containerService.deleteContainerByIds(ids));
    }
}
