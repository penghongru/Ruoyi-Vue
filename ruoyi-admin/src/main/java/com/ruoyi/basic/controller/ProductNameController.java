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
import com.ruoyi.basic.domain.ProductName;
import com.ruoyi.basic.service.IProductNameService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 品名Controller
 * 
 * @author hongru
 * @date 2023-11-30
 */
@RestController
@RequestMapping("/basic/product_name")
public class ProductNameController extends BaseController {
    @Resource
    private IProductNameService productNameService;

    /**
     * 查询品名列表
     */
    @PreAuthorize("@ss.hasPermi('basic:product_name:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductName productName) {
        startPage();
        List<ProductName> list = productNameService.selectProductNameList(productName);
        return getDataTable(list);
    }

    /**
     * 导出品名列表
     */
    @PreAuthorize("@ss.hasPermi('basic:product_name:export')")
    @Log(title = "品名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductName productName) {
        List<ProductName> list = productNameService.selectProductNameList(productName);
        ExcelUtil<ProductName> util = new ExcelUtil<ProductName>(ProductName.class);
        util.exportExcel(response, list, "品名数据");
    }

    /**
     * 获取品名详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:product_name:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productNameService.selectProductNameById(id));
    }

    /**
     * 新增品名
     */
    @PreAuthorize("@ss.hasPermi('basic:product_name:add')")
    @Log(title = "品名", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductName productName) {
        return toAjax(productNameService.insertProductName(productName));
    }

    /**
     * 修改品名
     */
    @PreAuthorize("@ss.hasPermi('basic:product_name:edit')")
    @Log(title = "品名", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductName productName) {
        return toAjax(productNameService.updateProductName(productName));
    }

    /**
     * 删除品名
     */
    @PreAuthorize("@ss.hasPermi('basic:product_name:remove')")
    @Log(title = "品名", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productNameService.deleteProductNameByIds(ids));
    }
}
