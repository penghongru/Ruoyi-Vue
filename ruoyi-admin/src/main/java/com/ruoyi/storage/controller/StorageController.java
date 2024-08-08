package com.ruoyi.storage.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.domain.OrderImport;
import com.ruoyi.storage.domain.Storage;
import com.ruoyi.storage.domain.StorageDetail;
import com.ruoyi.storage.domain.StorageImport;
import com.ruoyi.storage.domain.StorageProductImport;
import com.ruoyi.storage.service.IStorageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;

/**
 * 入库Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "入库")
@RestController
@RequestMapping("/storage/storage")
public class StorageController extends BaseController {
    @Resource
    private IStorageService storageService;

    @ApiOperation("查询入库列表")
    @PreAuthorize("@ss.hasPermi('storage:storage:list')")
    @GetMapping("/list")
    public TableDataInfo list(Storage storage) {
        startPage();
        List<Storage> list = storageService.selectStorageList(storage);
        return getDataTable(list);
    }

    @ApiOperation("导出入库列表")
    @PreAuthorize("@ss.hasPermi('storage:storage:export')")
    @Log(title = "入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Storage storage) {
        List<Storage> list = storageService.selectStorageList(storage);
        ExcelUtil<Storage> util = new ExcelUtil<Storage>(Storage.class);
        util.exportExcel(response, list, "入库数据");
    }

    @ApiOperation("导入入库单列表")
    @PostMapping("/import")
    public AjaxResult importProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<StorageImport> util = new ExcelUtil<>(StorageImport.class);
        List<StorageImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(storageService.insertStorageBatch(storageService.reactImportData(importList)));
    }

    @ApiOperation("导入入库单列表模版")
    @PostMapping("/import/template")
    public void importProductTemplate(HttpServletResponse response) {
        ExcelUtil<StorageImport> util = new ExcelUtil<StorageImport>(StorageImport.class);
        util.exportExcel(response, new ArrayList<>(), "入库单导入模版");
    }

    @ApiOperation("导入入库单产品列表")
    @PostMapping("/product/import")
    public AjaxResult importStorageProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<StorageProductImport> util = new ExcelUtil<>(StorageProductImport.class);
        List<StorageProductImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(storageService.reactProductImportData(importList));
    }

    @ApiOperation("导入入库单产品列表模版")
    @PostMapping("/product/import/template")
    public void importStorageProductTemplate(HttpServletResponse response) {
        ExcelUtil<StorageProductImport> util = new ExcelUtil<StorageProductImport>(StorageProductImport.class);
        util.exportExcel(response, new ArrayList<>(), "入库单导入模版");
    }

    @ApiOperation("获取入库详细信息")
    @PreAuthorize("@ss.hasPermi('storage:storage:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storageService.selectStorageById(id));
    }

    @ApiOperation("新增入库")
    @PreAuthorize("@ss.hasPermi('storage:storage:add')")
    @Log(title = "入库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Storage storage) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storage.setCreateBy(username);
        storage.setCreateTime(nowDate);
        storage.setUpdateBy(username);
        storage.setUpdateTime(nowDate);
        return toAjax(storageService.insertStorage(storage));
    }

    @ApiOperation("批量新增入库")
    @PreAuthorize("@ss.hasPermi('storage:storage:add')")
    @Log(title = "入库", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Storage> storageList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageList).forEach(storage -> {
            storage.setCreateBy(username);
            storage.setCreateTime(nowDate);
            storage.setUpdateBy(username);
            storage.setUpdateTime(nowDate);
        });
        return toAjax(storageService.insertStorageBatch(storageList));
    }

    @ApiOperation("修改入库")
    @PreAuthorize("@ss.hasPermi('storage:storage:edit')")
    @Log(title = "入库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Storage storage) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storage.setUpdateBy(username);
        storage.setUpdateTime(nowDate);
        return toAjax(storageService.updateStorage(storage));
    }

    @ApiOperation("批量修改入库")
    @PreAuthorize("@ss.hasPermi('storage:storage:edit')")
    @Log(title = "入库", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Storage> storageList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageList).forEach(storage -> {
            storage.setUpdateBy(username);
            storage.setUpdateTime(nowDate);
        });
        return toAjax(storageService.updateStorageBatch(storageList));
    }

    @ApiOperation("删除入库")
    @PreAuthorize("@ss.hasPermi('storage:storage:remove')")
    @Log(title = "入库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storageService.deleteStorageByIds(ids));
    }
}
