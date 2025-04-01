package com.ruoyi.stock.controller;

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
import com.ruoyi.stock.domain.InventoryStock;
import com.ruoyi.stock.domain.wrapper.InventoryStockWrapper;
import com.ruoyi.stock.service.IInventoryStockService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 现货库存Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "现货库存")
@RestController
@RequestMapping("/stock/inventory_stock")
public class InventoryStockController extends BaseController {
    @Resource
    private IInventoryStockService inventoryStockService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(inventoryStockService.checkCodeUnique(code));
    }

    @ApiOperation("查询现货库存列表")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:list')")
    @GetMapping("/list")
    public TableDataInfo list(InventoryStock inventoryStock) {
        startPage();
        List<InventoryStock> list = inventoryStockService.selectInventoryStockList(inventoryStock);
        return getDataTable(list);
    }

    @ApiOperation("根据产品名称查询库存")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:query')")
    @GetMapping("/product")
    public AjaxResult getByProductName(String productName) {
        InventoryStock query = new InventoryStock();
        query.setProductName(productName);
        List<InventoryStock> list = inventoryStockService.selectInventoryStockList(query);
        if (list != null && !list.isEmpty()) {
            return AjaxResult.success(list.get(0));
        }
        return AjaxResult.success(null);
    }

    @ApiOperation("根据产品名称和规格查询库存")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:query')")
    @GetMapping("/product/detail")
    public AjaxResult getByProductDetail(String productName, String specName) {
        InventoryStock query = new InventoryStock();
        query.setProductName(productName);
        query.setSpecName(specName);
        List<InventoryStock> list = inventoryStockService.selectInventoryStockList(query);
        if (list != null && !list.isEmpty()) {
            return AjaxResult.success(list.get(0));
        }
        return AjaxResult.success(null);
    }

    @ApiOperation("查询现货库存列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(InventoryStock inventoryStock) {
        startPage();
        List<InventoryStock> list = inventoryStockService.selectInventoryStockList(inventoryStock);
        return getDataTableWrapper(list, inventoryStockService::wrapper);
    }

    @ApiOperation("导出现货库存列表")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:export')")
    @Log(title = "现货库存", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, InventoryStock inventoryStock) {
        List<InventoryStock> list = inventoryStockService.selectInventoryStockList(inventoryStock);
        ExcelUtil<InventoryStock> util = new ExcelUtil<InventoryStock>(InventoryStock.class);
        util.exportExcel(response, list, "现货库存数据");
    }

    @ApiOperation("获取现货库存详细信息")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(inventoryStockService.selectInventoryStockById(id));
    }

    @ApiOperation("新增现货库存")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:add')")
    @Log(title = "现货库存", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody InventoryStockWrapper inventoryStock) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        inventoryStock.setCreateBy(username);
        inventoryStock.setCreateTime(nowDate);
        inventoryStock.setUpdateBy(username);
        inventoryStock.setUpdateTime(nowDate);
        return toAjax(inventoryStockService.insertInventoryStock(inventoryStock));
    }

    @ApiOperation("批量新增现货库存")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:add')")
    @Log(title = "现货库存", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<InventoryStockWrapper> inventoryStockList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(inventoryStockList).forEach(inventoryStock -> {
            inventoryStock.setCreateBy(username);
            inventoryStock.setCreateTime(nowDate);
            inventoryStock.setUpdateBy(username);
            inventoryStock.setUpdateTime(nowDate);
        });
        return toAjax(inventoryStockService.insertInventoryStockBatch(inventoryStockList));
    }

    @ApiOperation("修改现货库存")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:edit')")
    @Log(title = "现货库存", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody InventoryStockWrapper inventoryStock) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        inventoryStock.setUpdateBy(username);
        inventoryStock.setUpdateTime(nowDate);
        return toAjax(inventoryStockService.updateInventoryStock(inventoryStock));
    }

    @ApiOperation("修改现货库存,不包含子表")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:edit')")
    @Log(title = "现货库存", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody InventoryStockWrapper inventoryStock) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        inventoryStock.setUpdateBy(username);
        inventoryStock.setUpdateTime(nowDate);
        return toAjax(inventoryStockService.updateInventoryStockOrigin(inventoryStock));
    }

    @ApiOperation("批量修改现货库存")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:edit')")
    @Log(title = "现货库存", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<InventoryStockWrapper> inventoryStockList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(inventoryStockList).forEach(inventoryStock -> {
            inventoryStock.setUpdateBy(username);
            inventoryStock.setUpdateTime(nowDate);
        });
        return toAjax(inventoryStockService.updateInventoryStockBatch(inventoryStockList));
    }

    @ApiOperation("删除现货库存 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:remove')")
    @Log(title = "现货库存 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(inventoryStockService.deleteInventoryStockByIds(ids));
    }

    @ApiOperation("删除现货库存 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('stock:inventory_stock:remove')")
    @Log(title = "现货库存 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(inventoryStockService.deleteInventoryStockByIdsReal(ids));
    }
}
