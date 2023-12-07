package com.ruoyi.transport.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.transport.domain.PortRelatedUnitWrapper;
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
import com.ruoyi.transport.domain.PortRelatedUnit;
import com.ruoyi.transport.service.IPortRelatedUnitService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 港口相关单位Controller
 * 
 * @author hongru
 * @date 2023-12-07
 */
@RestController
@RequestMapping("/transport/port_related_unit")
public class PortRelatedUnitController extends BaseController {
    @Resource
    private IPortRelatedUnitService portRelatedUnitService;

    /**
     * 查询港口相关单位列表
     */
    @PreAuthorize("@ss.hasPermi('transport:port_related_unit:list')")
    @GetMapping("/list")
    public TableDataInfo list(PortRelatedUnit portRelatedUnit) {
        startPage();
        List<PortRelatedUnit> list = portRelatedUnitService.selectPortRelatedUnitList(portRelatedUnit);
        return getDataTableWrapper(list,v -> portRelatedUnitService.wrapper(v));
    }

    /**
     * 导出港口相关单位列表
     */
    @PreAuthorize("@ss.hasPermi('transport:port_related_unit:export')")
    @Log(title = "港口相关单位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PortRelatedUnit portRelatedUnit) {
        List<PortRelatedUnit> list = portRelatedUnitService.selectPortRelatedUnitList(portRelatedUnit);
        ExcelUtil<PortRelatedUnit> util = new ExcelUtil<PortRelatedUnit>(PortRelatedUnit.class);
        util.exportExcel(response, list, "港口相关单位数据");
    }

    /**
     * 获取港口相关单位详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:port_related_unit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(portRelatedUnitService.wrapper(portRelatedUnitService.selectPortRelatedUnitById(id)));
    }

    /**
     * 新增港口相关单位
     */
    @PreAuthorize("@ss.hasPermi('transport:port_related_unit:add')")
    @Log(title = "港口相关单位", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PortRelatedUnitWrapper portRelatedUnit) {
        return AjaxResult.success(portRelatedUnitService.insertPortRelatedUnit(portRelatedUnit));
    }

    /**
     * 修改港口相关单位
     */
    @PreAuthorize("@ss.hasPermi('transport:port_related_unit:edit')")
    @Log(title = "港口相关单位", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PortRelatedUnitWrapper portRelatedUnit) {
        return AjaxResult.success(portRelatedUnitService.updatePortRelatedUnit(portRelatedUnit));
    }

    /**
     * 删除港口相关单位
     */
    @PreAuthorize("@ss.hasPermi('transport:port_related_unit:remove')")
    @Log(title = "港口相关单位", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(portRelatedUnitService.deletePortRelatedUnitByIds(ids));
    }
}
