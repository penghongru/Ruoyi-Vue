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
import com.ruoyi.transport.domain.ShipPackage;
import com.ruoyi.transport.service.IShipPackageService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱Controller
 * 
 * @author hongru
 * @date 2023-12-13
 */
@RestController
@RequestMapping("/transport/ship_package")
public class ShipPackageController extends BaseController {
    @Resource
    private IShipPackageService shipPackageService;

    /**
     * 查询集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipPackage shipPackage) {
        startPage();
        List<ShipPackage> list = shipPackageService.selectShipPackageList(shipPackage);
        return getDataTableWrapper(list,v -> shipPackageService.wrapper(v));
    }

    /**
     * 导出集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package:export')")
    @Log(title = "集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipPackage shipPackage) {
        List<ShipPackage> list = shipPackageService.selectShipPackageList(shipPackage);
        ExcelUtil<ShipPackage> util = new ExcelUtil<ShipPackage>(ShipPackage.class);
        util.exportExcel(response, list, "集装箱数据");
    }

    /**
     * 获取集装箱详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipPackageService.wrapper(shipPackageService.selectShipPackageById(id)));
    }

    /**
     * 新增集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package:add')")
    @Log(title = "集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipPackage shipPackage) {
        return AjaxResult.success(shipPackageService.insertShipPackage(shipPackage));
    }

    /**
     * 修改集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package:edit')")
    @Log(title = "集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipPackage shipPackage) {
        return AjaxResult.success(shipPackageService.updateShipPackage(shipPackage));
    }

    /**
     * 删除集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package:remove')")
    @Log(title = "集装箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipPackageService.deleteShipPackageByIds(ids));
    }
}
