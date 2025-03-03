package com.ruoyi.storage.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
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
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.storage.domain.StorehouseProduct;
import com.ruoyi.storage.service.IStorehouseProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 库存管理Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "库存管理")
@RestController
@RequestMapping("/business/storehouse_product")
public class StorehouseProductController extends BaseController {
    @Resource
    private IStorehouseProductService storehouseProductService;

    @ApiOperation("查询库存管理列表")
    @PreAuthorize("@ss.hasPermi('business:storehouse_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorehouseProduct storehouseProduct) {
        startPage();
        List<StorehouseProduct> list = storehouseProductService.selectStorehouseProductList(storehouseProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出库存管理列表")
    @PreAuthorize("@ss.hasPermi('business:storehouse_product:export')")
    @Log(title = "库存管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorehouseProduct storehouseProduct) {
        List<StorehouseProduct> list = storehouseProductService.selectStorehouseProductList(storehouseProduct);
        ExcelUtil<StorehouseProduct> util = new ExcelUtil<StorehouseProduct>(StorehouseProduct.class);
        util.exportExcel(response, list, "库存管理数据");
    }

    @ApiOperation("获取库存管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:storehouse_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storehouseProductService.selectStorehouseProductById(id));
    }

    @ApiOperation("新增库存管理")
    @PreAuthorize("@ss.hasPermi('business:storehouse_product:add')")
    @Log(title = "库存管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorehouseProduct storehouseProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouseProduct.setCreateBy(username);
        storehouseProduct.setCreateTime(nowDate);
        storehouseProduct.setUpdateBy(username);
        storehouseProduct.setUpdateTime(nowDate);
        return toAjax(storehouseProductService.insertStorehouseProduct(storehouseProduct));
    }

    @ApiOperation("批量新增库存管理")
    @PreAuthorize("@ss.hasPermi('business:storehouse_product:add')")
    @Log(title = "库存管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorehouseProduct> storehouseProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseProductList).forEach(storehouseProduct -> {
            storehouseProduct.setCreateBy(username);
            storehouseProduct.setCreateTime(nowDate);
            storehouseProduct.setUpdateBy(username);
            storehouseProduct.setUpdateTime(nowDate);
        });
        return toAjax(storehouseProductService.insertStorehouseProductBatch(storehouseProductList));
    }

    @ApiOperation("修改库存管理")
    @PreAuthorize("@ss.hasPermi('business:storehouse_product:edit')")
    @Log(title = "库存管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorehouseProduct storehouseProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouseProduct.setUpdateBy(username);
        storehouseProduct.setUpdateTime(nowDate);
        return toAjax(storehouseProductService.updateStorehouseProduct(storehouseProduct));
    }

    @ApiOperation("批量修改库存管理")
    @PreAuthorize("@ss.hasPermi('business:storehouse_product:edit')")
    @Log(title = "库存管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorehouseProduct> storehouseProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseProductList).forEach(storehouseProduct -> {
            storehouseProduct.setUpdateBy(username);
            storehouseProduct.setUpdateTime(nowDate);
        });
        return toAjax(storehouseProductService.updateStorehouseProductBatch(storehouseProductList));
    }

    @ApiOperation("删除库存管理")
    @PreAuthorize("@ss.hasPermi('business:storehouse_product:remove')")
    @Log(title = "库存管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storehouseProductService.deleteStorehouseProductByIds(ids));
    }
}
