package com.ruoyi.basic.controller;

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
import com.ruoyi.basic.domain.ShippingCompany;
import com.ruoyi.basic.service.IShippingCompanyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 船务公司Controller
 * 
 * @author hongru
 * @date 2023-12-01
 */
@RestController
@RequestMapping("/basic/shipping_company")
public class ShippingCompanyController extends BaseController {
    @Resource
    private IShippingCompanyService shippingCompanyService;

    /**
     * 查询船务公司列表
     */
    @PreAuthorize("@ss.hasPermi('basic:shipping_company:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShippingCompany shippingCompany) {
        startPage();
        List<ShippingCompany> list = shippingCompanyService.selectShippingCompanyList(shippingCompany);
        return getDataTable(list);
    }

    /**
     * 导出船务公司列表
     */
    @PreAuthorize("@ss.hasPermi('basic:shipping_company:export')")
    @Log(title = "船务公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShippingCompany shippingCompany) {
        List<ShippingCompany> list = shippingCompanyService.selectShippingCompanyList(shippingCompany);
        ExcelUtil<ShippingCompany> util = new ExcelUtil<ShippingCompany>(ShippingCompany.class);
        util.exportExcel(response, list, "船务公司数据");
    }

    /**
     * 获取船务公司详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:shipping_company:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shippingCompanyService.selectShippingCompanyById(id));
    }

    /**
     * 新增船务公司
     */
    @PreAuthorize("@ss.hasPermi('basic:shipping_company:add')")
    @Log(title = "船务公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShippingCompany shippingCompany) {
        return toAjax(shippingCompanyService.insertShippingCompany(shippingCompany));
    }

    /**
     * 修改船务公司
     */
    @PreAuthorize("@ss.hasPermi('basic:shipping_company:edit')")
    @Log(title = "船务公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShippingCompany shippingCompany) {
        return toAjax(shippingCompanyService.updateShippingCompany(shippingCompany));
    }

    /**
     * 删除船务公司
     */
    @PreAuthorize("@ss.hasPermi('basic:shipping_company:remove')")
    @Log(title = "船务公司", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shippingCompanyService.deleteShippingCompanyByIds(ids));
    }
}
