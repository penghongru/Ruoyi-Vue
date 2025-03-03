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
import com.ruoyi.storage.domain.StorageProduct;
import com.ruoyi.storage.service.IStorageProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库商品Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "入库商品")
@RestController
@RequestMapping("/business/storage_product")
public class StorageProductController extends BaseController {
    @Resource
    private IStorageProductService storageProductService;

    @ApiOperation("查询入库商品列表")
    @PreAuthorize("@ss.hasPermi('business:storage_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorageProduct storageProduct) {
        startPage();
        List<StorageProduct> list = storageProductService.selectStorageProductList(storageProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出入库商品列表")
    @PreAuthorize("@ss.hasPermi('business:storage_product:export')")
    @Log(title = "入库商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorageProduct storageProduct) {
        List<StorageProduct> list = storageProductService.selectStorageProductList(storageProduct);
        ExcelUtil<StorageProduct> util = new ExcelUtil<StorageProduct>(StorageProduct.class);
        util.exportExcel(response, list, "入库商品数据");
    }

    @ApiOperation("获取入库商品详细信息")
    @PreAuthorize("@ss.hasPermi('business:storage_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storageProductService.selectStorageProductById(id));
    }

    @ApiOperation("新增入库商品")
    @PreAuthorize("@ss.hasPermi('business:storage_product:add')")
    @Log(title = "入库商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorageProduct storageProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageProduct.setCreateBy(username);
        storageProduct.setCreateTime(nowDate);
        storageProduct.setUpdateBy(username);
        storageProduct.setUpdateTime(nowDate);
        return toAjax(storageProductService.insertStorageProduct(storageProduct));
    }

    @ApiOperation("批量新增入库商品")
    @PreAuthorize("@ss.hasPermi('business:storage_product:add')")
    @Log(title = "入库商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorageProduct> storageProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageProductList).forEach(storageProduct -> {
            storageProduct.setCreateBy(username);
            storageProduct.setCreateTime(nowDate);
            storageProduct.setUpdateBy(username);
            storageProduct.setUpdateTime(nowDate);
        });
        return toAjax(storageProductService.insertStorageProductBatch(storageProductList));
    }

    @ApiOperation("修改入库商品")
    @PreAuthorize("@ss.hasPermi('business:storage_product:edit')")
    @Log(title = "入库商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorageProduct storageProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageProduct.setUpdateBy(username);
        storageProduct.setUpdateTime(nowDate);
        return toAjax(storageProductService.updateStorageProduct(storageProduct));
    }

    @ApiOperation("批量修改入库商品")
    @PreAuthorize("@ss.hasPermi('business:storage_product:edit')")
    @Log(title = "入库商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorageProduct> storageProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageProductList).forEach(storageProduct -> {
            storageProduct.setUpdateBy(username);
            storageProduct.setUpdateTime(nowDate);
        });
        return toAjax(storageProductService.updateStorageProductBatch(storageProductList));
    }

    @ApiOperation("删除入库商品")
    @PreAuthorize("@ss.hasPermi('business:storage_product:remove')")
    @Log(title = "入库商品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storageProductService.deleteStorageProductByIds(ids));
    }
}
