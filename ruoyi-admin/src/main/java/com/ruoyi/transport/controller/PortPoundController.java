package com.ruoyi.transport.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.transport.domain.PortPoundWrapper;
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
import com.ruoyi.transport.domain.PortPound;
import com.ruoyi.transport.service.IPortPoundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 港口过磅Controller
 * 
 * @author hongru
 * @date 2023-12-13
 */
@RestController
@RequestMapping("/transport/port_pound")
public class PortPoundController extends BaseController {
    @Resource
    private IPortPoundService portPoundService;

    /**
     * 查询港口过磅列表
     */
    @PreAuthorize("@ss.hasPermi('transport:port_pound:list')")
    @GetMapping("/list")
    public TableDataInfo list(PortPound portPound) {
        startPage();
        List<PortPound> list = portPoundService.selectPortPoundList(portPound);
        return getDataTableWrapper(list,v -> portPoundService.wrapper(v));
    }

    /**
     * 导出港口过磅列表
     */
    @PreAuthorize("@ss.hasPermi('transport:port_pound:export')")
    @Log(title = "港口过磅", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PortPound portPound) {
        List<PortPound> list = portPoundService.selectPortPoundList(portPound);
        ExcelUtil<PortPound> util = new ExcelUtil<PortPound>(PortPound.class);
        util.exportExcel(response, list, "港口过磅数据");
    }

    /**
     * 获取港口过磅详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:port_pound:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(portPoundService.wrapper(portPoundService.selectPortPoundById(id)));
    }

    /**
     * 新增港口过磅
     */
    @PreAuthorize("@ss.hasPermi('transport:port_pound:add')")
    @Log(title = "港口过磅", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PortPoundWrapper portPound) {
        return AjaxResult.success(portPoundService.insertPortPound(portPound));
    }

    /**
     * 修改港口过磅
     */
    @PreAuthorize("@ss.hasPermi('transport:port_pound:edit')")
    @Log(title = "港口过磅", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PortPoundWrapper portPound) {
        return AjaxResult.success(portPoundService.updatePortPound(portPound));
    }

    /**
     * 删除港口过磅
     */
    @PreAuthorize("@ss.hasPermi('transport:port_pound:remove')")
    @Log(title = "港口过磅", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(portPoundService.deletePortPoundByIds(ids));
    }
}
