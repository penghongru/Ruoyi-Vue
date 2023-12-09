package com.ruoyi.store.controller;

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
import com.ruoyi.store.domain.StoreStorageInspection;
import com.ruoyi.store.service.IStoreStorageInspectionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库质检Controller
 *
 * @author hongru
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/store/storage_inspection")
public class StoreStorageInspectionController extends BaseController {
    @Resource
    private IStoreStorageInspectionService storeStorageInspectionService;

    /**
     * 查询入库质检列表
     */
    @PreAuthorize("@ss.hasPermi('store:storage_inspection:list')")
    @GetMapping("/list")
    public TableDataInfo list(StoreStorageInspection storeStorageInspection) {
        startPage();
        List<StoreStorageInspection> list = storeStorageInspectionService.selectStoreStorageInspectionList(storeStorageInspection);
        return getDataTableWrapper(list, v -> storeStorageInspectionService.wrapper(v));
    }

    /**
     * 导出入库质检列表
     */
    @PreAuthorize("@ss.hasPermi('store:storage_inspection:export')")
    @Log(title = "入库质检", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StoreStorageInspection storeStorageInspection) {
        List<StoreStorageInspection> list = storeStorageInspectionService.selectStoreStorageInspectionList(storeStorageInspection);
        ExcelUtil<StoreStorageInspection> util = new ExcelUtil<StoreStorageInspection>(StoreStorageInspection.class);
        util.exportExcel(response, list, "入库质检数据");
    }

    /**
     * 获取入库质检详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:storage_inspection:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeStorageInspectionService.wrapper(storeStorageInspectionService.selectStoreStorageInspectionById(id)));
    }

    /**
     * 新增入库质检
     */
    @PreAuthorize("@ss.hasPermi('store:storage_inspection:add')")
    @Log(title = "入库质检", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StoreStorageInspection storeStorageInspection) {
        return AjaxResult.success(storeStorageInspectionService.insertStoreStorageInspection(storeStorageInspection));
    }

    /**
     * 修改入库质检
     */
    @PreAuthorize("@ss.hasPermi('store:storage_inspection:edit')")
    @Log(title = "入库质检", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StoreStorageInspection storeStorageInspection) {
        return AjaxResult.success(storeStorageInspectionService.updateStoreStorageInspection(storeStorageInspection));
    }

    /**
     * 删除入库质检
     */
    @PreAuthorize("@ss.hasPermi('store:storage_inspection:remove')")
    @Log(title = "入库质检", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeStorageInspectionService.deleteStoreStorageInspectionByIds(ids));
    }
}
