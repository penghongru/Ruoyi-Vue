package com.ruoyi.basic.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.basic.domain.PortWrapper;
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
import com.ruoyi.basic.domain.Port;
import com.ruoyi.basic.service.IPortService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 港口Controller
 * 
 * @author hongru
 * @date 2023-12-07
 */
@RestController
@RequestMapping("/basic/port")
public class PortController extends BaseController {
    @Resource
    private IPortService portService;

    /**
     * 查询港口列表
     */
    @PreAuthorize("@ss.hasPermi('basic:port:list')")
    @GetMapping("/list")
    public TableDataInfo list(Port port) {
        startPage();
        List<Port> list = portService.selectPortList(port);
        return getDataTableWrapper(list,v->portService.wrapper(v));
    }

    /**
     * 导出港口列表
     */
    @PreAuthorize("@ss.hasPermi('basic:port:export')")
    @Log(title = "港口", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Port port) {
        List<Port> list = portService.selectPortList(port);
        ExcelUtil<Port> util = new ExcelUtil<Port>(Port.class);
        util.exportExcel(response, list, "港口数据");
    }

    /**
     * 获取港口详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:port:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(portService.wrapper(portService.selectPortById(id)));
    }

    /**
     * 新增港口
     */
    @PreAuthorize("@ss.hasPermi('basic:port:add')")
    @Log(title = "港口", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PortWrapper port) {
        return AjaxResult.success(portService.insertPort(port));
    }

    /**
     * 修改港口
     */
    @PreAuthorize("@ss.hasPermi('basic:port:edit')")
    @Log(title = "港口", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PortWrapper port) {
        return AjaxResult.success(portService.updatePort(port));
    }

    /**
     * 删除港口
     */
    @PreAuthorize("@ss.hasPermi('basic:port:remove')")
    @Log(title = "港口", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(portService.deletePortByIds(ids));
    }
}
