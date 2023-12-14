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
import com.ruoyi.transport.domain.ShipPackageFee;
import com.ruoyi.transport.service.IShipPackageFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱费用Controller
 * 
 * @author hongru
 * @date 2023-12-15
 */
@RestController
@RequestMapping("/transport/ship_package_fee")
public class ShipPackageFeeController extends BaseController {
    @Resource
    private IShipPackageFeeService shipPackageFeeService;

    /**
     * 查询集装箱费用列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipPackageFee shipPackageFee) {
        startPage();
        List<ShipPackageFee> list = shipPackageFeeService.selectShipPackageFeeList(shipPackageFee);
        return getDataTableWrapper(list,v-> shipPackageFeeService.wrapper(v));
    }

    /**
     * 导出集装箱费用列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_fee:export')")
    @Log(title = "集装箱费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipPackageFee shipPackageFee) {
        List<ShipPackageFee> list = shipPackageFeeService.selectShipPackageFeeList(shipPackageFee);
        ExcelUtil<ShipPackageFee> util = new ExcelUtil<ShipPackageFee>(ShipPackageFee.class);
        util.exportExcel(response, list, "集装箱费用数据");
    }

    /**
     * 获取集装箱费用详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipPackageFeeService.wrapper(shipPackageFeeService.selectShipPackageFeeById(id)));
    }

    /**
     * 新增集装箱费用
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_fee:add')")
    @Log(title = "集装箱费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipPackageFee shipPackageFee) {
        return AjaxResult.success(shipPackageFeeService.insertShipPackageFee(shipPackageFee));
    }

    /**
     * 修改集装箱费用
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_fee:edit')")
    @Log(title = "集装箱费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipPackageFee shipPackageFee) {
        return AjaxResult.success(shipPackageFeeService.updateShipPackageFee(shipPackageFee));
    }

    /**
     * 删除集装箱费用
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_package_fee:remove')")
    @Log(title = "集装箱费用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipPackageFeeService.deleteShipPackageFeeByIds(ids));
    }
}
