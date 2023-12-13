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
import com.ruoyi.transport.domain.Ship;
import com.ruoyi.transport.service.IShipService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 商船Controller
 *
 * @author hongru
 * @date 2023-12-13
 */
@RestController
@RequestMapping("/transport/ship")
public class ShipController extends BaseController {
    @Resource
    private IShipService shipService;

    /**
     * 查询商船列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship:list')")
    @GetMapping("/list")
    public TableDataInfo list(Ship ship) {
        startPage();
        List<Ship> list = shipService.selectShipList(ship);
        return getDataTableWrapper(list, v -> shipService.wrapper(v));
    }

    /**
     * 导出商船列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship:export')")
    @Log(title = "商船", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Ship ship) {
        List<Ship> list = shipService.selectShipList(ship);
        ExcelUtil<Ship> util = new ExcelUtil<Ship>(Ship.class);
        util.exportExcel(response, list, "商船数据");
    }

    /**
     * 获取商船详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:ship:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipService.wrapper(shipService.selectShipById(id)));
    }

    /**
     * 新增商船
     */
    @PreAuthorize("@ss.hasPermi('transport:ship:add')")
    @Log(title = "商船", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Ship ship) {
        return AjaxResult.success(shipService.insertShip(ship));
    }

    /**
     * 修改商船
     */
    @PreAuthorize("@ss.hasPermi('transport:ship:edit')")
    @Log(title = "商船", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Ship ship) {
        return AjaxResult.success(shipService.updateShip(ship));
    }

    /**
     * 删除商船
     */
    @PreAuthorize("@ss.hasPermi('transport:ship:remove')")
    @Log(title = "商船", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipService.deleteShipByIds(ids));
    }
}
