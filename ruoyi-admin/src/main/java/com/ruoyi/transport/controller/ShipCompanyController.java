package com.ruoyi.transport.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.transport.domain.ShipCompanyWrapper;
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
import com.ruoyi.transport.domain.ShipCompany;
import com.ruoyi.transport.service.IShipCompanyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 船务公司Controller
 *
 * @author hongru
 * @date 2023-12-07
 */
@RestController
@RequestMapping("/transport/ship_company")
public class ShipCompanyController extends BaseController {
    @Resource
    private IShipCompanyService shipCompanyService;

    /**
     * 查询船务公司列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_company:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipCompany shipCompany) {
        startPage();
        List<ShipCompany> list = shipCompanyService.selectShipCompanyList(shipCompany);
        return getDataTableWrapper(list, v -> shipCompanyService.wrapper(v));
    }

    /**
     * 导出船务公司列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_company:export')")
    @Log(title = "船务公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipCompany shipCompany) {
        List<ShipCompany> list = shipCompanyService.selectShipCompanyList(shipCompany);
        ExcelUtil<ShipCompany> util = new ExcelUtil<ShipCompany>(ShipCompany.class);
        util.exportExcel(response, list, "船务公司数据");
    }

    /**
     * 获取船务公司详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_company:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipCompanyService.wrapper(shipCompanyService.selectShipCompanyById(id)));
    }

    /**
     * 新增船务公司
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_company:add')")
    @Log(title = "船务公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipCompanyWrapper shipCompany) {
        return AjaxResult.success(shipCompanyService.insertShipCompany(shipCompany));
    }

    /**
     * 修改船务公司
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_company:edit')")
    @Log(title = "船务公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipCompanyWrapper shipCompany) {
        return AjaxResult.success(shipCompanyService.updateShipCompany(shipCompany));
    }

    /**
     * 删除船务公司
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_company:remove')")
    @Log(title = "船务公司", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipCompanyService.deleteShipCompanyByIds(ids));
    }
}
