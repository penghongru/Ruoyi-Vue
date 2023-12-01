package com.ruoyi.relation.controller;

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
import com.ruoyi.relation.domain.SalesCustomer;
import com.ruoyi.relation.service.ISalesCustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售客户Controller
 * 
 * @author hongru
 * @date 2023-12-01
 */
@RestController
@RequestMapping("/relation/sales_customer")
public class SalesCustomerController extends BaseController {
    @Resource
    private ISalesCustomerService salesCustomerService;

    /**
     * 查询销售客户列表
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesCustomer salesCustomer) {
        startPage();
        List<SalesCustomer> list = salesCustomerService.selectSalesCustomerList(salesCustomer);
        return getDataTable(list);
    }

    /**
     * 导出销售客户列表
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer:export')")
    @Log(title = "销售客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesCustomer salesCustomer) {
        List<SalesCustomer> list = salesCustomerService.selectSalesCustomerList(salesCustomer);
        ExcelUtil<SalesCustomer> util = new ExcelUtil<SalesCustomer>(SalesCustomer.class);
        util.exportExcel(response, list, "销售客户数据");
    }

    /**
     * 获取销售客户详细信息
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(salesCustomerService.selectSalesCustomerById(id));
    }

    /**
     * 新增销售客户
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer:add')")
    @Log(title = "销售客户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesCustomer salesCustomer) {
        return toAjax(salesCustomerService.insertSalesCustomer(salesCustomer));
    }

    /**
     * 修改销售客户
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer:edit')")
    @Log(title = "销售客户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesCustomer salesCustomer) {
        return toAjax(salesCustomerService.updateSalesCustomer(salesCustomer));
    }

    /**
     * 删除销售客户
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer:remove')")
    @Log(title = "销售客户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(salesCustomerService.deleteSalesCustomerByIds(ids));
    }
}
