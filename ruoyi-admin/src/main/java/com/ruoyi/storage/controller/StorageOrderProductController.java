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
import com.ruoyi.storage.domain.StorageOrderProduct;
import com.ruoyi.storage.service.IStorageOrderProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库单商品Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "入库单商品")
@RestController
@RequestMapping("/storage/storage_order_product")
public class StorageOrderProductController extends BaseController {
    @Resource
    private IStorageOrderProductService storageOrderProductService;

    @ApiOperation("查询入库单商品列表")
    @PreAuthorize("@ss.hasPermi('storage:storage_order_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorageOrderProduct storageOrderProduct) {
        startPage();
        List<StorageOrderProduct> list = storageOrderProductService.selectStorageOrderProductList(storageOrderProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出入库单商品列表")
    @PreAuthorize("@ss.hasPermi('storage:storage_order_product:export')")
    @Log(title = "入库单商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorageOrderProduct storageOrderProduct) {
        List<StorageOrderProduct> list = storageOrderProductService.selectStorageOrderProductList(storageOrderProduct);
        ExcelUtil<StorageOrderProduct> util = new ExcelUtil<StorageOrderProduct>(StorageOrderProduct.class);
        util.exportExcel(response, list, "入库单商品数据");
    }

    @ApiOperation("获取入库单商品详细信息")
    @PreAuthorize("@ss.hasPermi('storage:storage_order_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storageOrderProductService.selectStorageOrderProductById(id));
    }

    @ApiOperation("新增入库单商品")
    @PreAuthorize("@ss.hasPermi('storage:storage_order_product:add')")
    @Log(title = "入库单商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorageOrderProduct storageOrderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageOrderProduct.setCreateBy(username);
        storageOrderProduct.setCreateTime(nowDate);
        storageOrderProduct.setUpdateBy(username);
        storageOrderProduct.setUpdateTime(nowDate);
        return toAjax(storageOrderProductService.insertStorageOrderProduct(storageOrderProduct));
    }

    @ApiOperation("批量新增入库单商品")
    @PreAuthorize("@ss.hasPermi('storage:storage_order_product:add')")
    @Log(title = "入库单商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorageOrderProduct> storageOrderProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageOrderProductList).forEach(storageOrderProduct -> {
            storageOrderProduct.setCreateBy(username);
            storageOrderProduct.setCreateTime(nowDate);
            storageOrderProduct.setUpdateBy(username);
            storageOrderProduct.setUpdateTime(nowDate);
        });
        return toAjax(storageOrderProductService.insertStorageOrderProductBatch(storageOrderProductList));
    }

    @ApiOperation("修改入库单商品")
    @PreAuthorize("@ss.hasPermi('storage:storage_order_product:edit')")
    @Log(title = "入库单商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorageOrderProduct storageOrderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageOrderProduct.setUpdateBy(username);
        storageOrderProduct.setUpdateTime(nowDate);
        return toAjax(storageOrderProductService.updateStorageOrderProduct(storageOrderProduct));
    }

    @ApiOperation("批量修改入库单商品")
    @PreAuthorize("@ss.hasPermi('storage:storage_order_product:edit')")
    @Log(title = "入库单商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorageOrderProduct> storageOrderProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageOrderProductList).forEach(storageOrderProduct -> {
            storageOrderProduct.setUpdateBy(username);
            storageOrderProduct.setUpdateTime(nowDate);
        });
        return toAjax(storageOrderProductService.updateStorageOrderProductBatch(storageOrderProductList));
    }

    @ApiOperation("删除入库单商品")
    @PreAuthorize("@ss.hasPermi('storage:storage_order_product:remove')")
    @Log(title = "入库单商品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storageOrderProductService.deleteStorageOrderProductByIds(ids));
    }
}
