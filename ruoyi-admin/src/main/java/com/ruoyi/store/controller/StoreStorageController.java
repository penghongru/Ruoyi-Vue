package com.ruoyi.store.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.store.domain.StoreStorage;
import com.ruoyi.store.service.IStoreStorageService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 入库Controller
 * 
 * @author hongru
 * @date 2023-12-19
 */
@RestController
@RequestMapping("/store/storage")
public class StoreStorageController extends BaseController {
    @Resource
    private IStoreStorageService storeStorageService;

    /**
     * 查询入库列表
     */
    @PreAuthorize("@ss.hasPermi('store:storage:list')")
    @GetMapping("/list")
    public TableDataInfo list(StoreStorage storeStorage) {
        startPage();
        List<StoreStorage> list = storeStorageService.selectStoreStorageList(storeStorage);
        return getDataTableWrapper(list, v -> storeStorageService.wrapper(v));
    }

    /**
     * 导出入库列表
     */
    @PreAuthorize("@ss.hasPermi('store:storage:export')")
    @Log(title = "入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StoreStorage storeStorage) {
        List<StoreStorage> list = storeStorageService.selectStoreStorageList(storeStorage);
        ExcelUtil<StoreStorage> util = new ExcelUtil<StoreStorage>(StoreStorage.class);
        util.exportExcel(response, list, "入库数据");
    }

    /**
     * 导入
     */
    @PreAuthorize("@ss.hasPermi('store:storage:add')")
    @Log(title = "导入", businessType = BusinessType.INSERT)
    @PostMapping("/import")
    public AjaxResult importInfo(@RequestBody List<Map<String,String>> importInfo) {
        return AjaxResult.success(storeStorageService.importStorage(importInfo));
    }

    /**
     * 获取入库详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:storage:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeStorageService.wrapper(storeStorageService.selectStoreStorageById(id)));
    }

    /**
     * 新增入库
     */
    @PreAuthorize("@ss.hasPermi('store:storage:add')")
    @Log(title = "入库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StoreStorage storeStorage) {
        return AjaxResult.success(storeStorageService.insertStoreStorage(storeStorage));
    }

    /**
     * 修改入库
     */
    @PreAuthorize("@ss.hasPermi('store:storage:edit')")
    @Log(title = "入库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StoreStorage storeStorage) {
        return AjaxResult.success(storeStorageService.updateStoreStorage(storeStorage));
    }

    /**
     * 删除入库
     */
    @PreAuthorize("@ss.hasPermi('store:storage:remove')")
    @Log(title = "入库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeStorageService.deleteStoreStorageByIds(ids));
    }
}
