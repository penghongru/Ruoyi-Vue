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
import com.ruoyi.transport.domain.ShipUnload;
import com.ruoyi.transport.service.IShipUnloadService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 卸船Controller
 * 
 * @author hongru
 * @date 2023-12-13
 */
@RestController
@RequestMapping("/transport/ship_unload")
public class ShipUnloadController extends BaseController {
    @Resource
    private IShipUnloadService shipUnloadService;

    /**
     * 查询卸船列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_unload:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipUnload shipUnload) {
        startPage();
        List<ShipUnload> list = shipUnloadService.selectShipUnloadList(shipUnload);
        return getDataTableWrapper(list,v->shipUnloadService.wrapper(v));
    }

    /**
     * 导出卸船列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_unload:export')")
    @Log(title = "卸船", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipUnload shipUnload) {
        List<ShipUnload> list = shipUnloadService.selectShipUnloadList(shipUnload);
        ExcelUtil<ShipUnload> util = new ExcelUtil<ShipUnload>(ShipUnload.class);
        util.exportExcel(response, list, "卸船数据");
    }

    /**
     * 获取卸船详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_unload:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipUnloadService.wrapper(shipUnloadService.selectShipUnloadById(id)));
    }

    /**
     * 新增卸船
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_unload:add')")
    @Log(title = "卸船", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipUnload shipUnload) {
        return AjaxResult.success(shipUnloadService.insertShipUnload(shipUnload));
    }

    /**
     * 修改卸船
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_unload:edit')")
    @Log(title = "卸船", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipUnload shipUnload) {
        return AjaxResult.success(shipUnloadService.updateShipUnload(shipUnload));
    }

    /**
     * 删除卸船
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_unload:remove')")
    @Log(title = "卸船", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipUnloadService.deleteShipUnloadByIds(ids));
    }
}
