package com.ruoyi.transport.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.transport.domain.FleetWrapper;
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
import com.ruoyi.transport.domain.Fleet;
import com.ruoyi.transport.service.IFleetService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 车队Controller
 * 
 * @author hongru
 * @date 2023-12-07
 */
@RestController
@RequestMapping("/transport/fleet")
public class FleetController extends BaseController {
    @Resource
    private IFleetService fleetService;

    /**
     * 查询车队列表
     */
    @PreAuthorize("@ss.hasPermi('transport:fleet:list')")
    @GetMapping("/list")
    public TableDataInfo list(Fleet fleet) {
        startPage();
        List<Fleet> list = fleetService.selectFleetList(fleet);
        return getDataTableWrapper(list, v -> fleetService.wrapper(v));
    }

    /**
     * 导出车队列表
     */
    @PreAuthorize("@ss.hasPermi('transport:fleet:export')")
    @Log(title = "车队", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Fleet fleet) {
        List<Fleet> list = fleetService.selectFleetList(fleet);
        ExcelUtil<Fleet> util = new ExcelUtil<Fleet>(Fleet.class);
        util.exportExcel(response, list, "车队数据");
    }

    /**
     * 获取车队详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:fleet:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(fleetService.wrapper(fleetService.selectFleetById(id)));
    }

    /**
     * 新增车队
     */
    @PreAuthorize("@ss.hasPermi('transport:fleet:add')")
    @Log(title = "车队", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FleetWrapper fleet) {
        return AjaxResult.success(fleetService.insertFleet(fleet));
    }

    /**
     * 修改车队
     */
    @PreAuthorize("@ss.hasPermi('transport:fleet:edit')")
    @Log(title = "车队", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FleetWrapper fleet) {
        return AjaxResult.success(fleetService.updateFleet(fleet));
    }

    /**
     * 删除车队
     */
    @PreAuthorize("@ss.hasPermi('transport:fleet:remove')")
    @Log(title = "车队", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(fleetService.deleteFleetByIds(ids));
    }
}
