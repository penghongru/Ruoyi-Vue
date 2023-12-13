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
import com.ruoyi.transport.domain.ShipPackageInspection;
import com.ruoyi.transport.service.IShipPackageInspectionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 装箱质检Controller
 *
 * @author hongru
 * @date 2023-12-13
 */
@RestController
@RequestMapping("/transport/ship_package_inspection")
public class ShipPackageInspectionController extends BaseController {
    @Resource
    private IShipPackageInspectionService shipPackageInspectionService;

    /**
     * 查询装箱质检列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_inspection:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipPackageInspection shipPackageInspection) {
        startPage();
        List<ShipPackageInspection> list = shipPackageInspectionService.selectShipPackageInspectionList(shipPackageInspection);
        return getDataTableWrapper(list, v -> shipPackageInspectionService.wrapper(v));
    }

    /**
     * 导出装箱质检列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_inspection:export')")
    @Log(title = "装箱质检", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipPackageInspection shipPackageInspection) {
        List<ShipPackageInspection> list = shipPackageInspectionService.selectShipPackageInspectionList(shipPackageInspection);
        ExcelUtil<ShipPackageInspection> util = new ExcelUtil<ShipPackageInspection>(ShipPackageInspection.class);
        util.exportExcel(response, list, "装箱质检数据");
    }

    /**
     * 获取装箱质检详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_inspection:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipPackageInspectionService.wrapper(shipPackageInspectionService.selectShipPackageInspectionById(id)));
    }

    /**
     * 新增装箱质检
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_inspection:add')")
    @Log(title = "装箱质检", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipPackageInspection shipPackageInspection) {
        return AjaxResult.success(shipPackageInspectionService.insertShipPackageInspection(shipPackageInspection));
    }

    /**
     * 修改装箱质检
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_inspection:edit')")
    @Log(title = "装箱质检", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipPackageInspection shipPackageInspection) {
        return AjaxResult.success(shipPackageInspectionService.updateShipPackageInspection(shipPackageInspection));
    }

    /**
     * 删除装箱质检
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_inspection:remove')")
    @Log(title = "装箱质检", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipPackageInspectionService.deleteShipPackageInspectionByIds(ids));
    }
}
