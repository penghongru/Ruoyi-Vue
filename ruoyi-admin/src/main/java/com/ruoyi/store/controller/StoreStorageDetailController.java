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
import com.ruoyi.store.domain.StoreStorageDetail;
import com.ruoyi.store.service.IStoreStorageDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库详情Controller
 *
 * @author hongru
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/store/storage_detail")
public class StoreStorageDetailController extends BaseController {
    @Resource
    private IStoreStorageDetailService storeStorageDetailService;

    /**
     * 查询入库详情列表
     */
    @PreAuthorize("@ss.hasPermi('store:storage_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(StoreStorageDetail storeStorageDetail) {
        startPage();
        List<StoreStorageDetail> list = storeStorageDetailService.selectStoreStorageDetailList(storeStorageDetail);
        return getDataTableWrapper(list, v -> storeStorageDetailService.wrapper(v));
    }

    /**
     * 导出入库详情列表
     */
    @PreAuthorize("@ss.hasPermi('store:storage_detail:export')")
    @Log(title = "入库详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StoreStorageDetail storeStorageDetail) {
        List<StoreStorageDetail> list = storeStorageDetailService.selectStoreStorageDetailList(storeStorageDetail);
        ExcelUtil<StoreStorageDetail> util = new ExcelUtil<StoreStorageDetail>(StoreStorageDetail.class);
        util.exportExcel(response, list, "入库详情数据");
    }

    /**
     * 获取入库详情详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:storage_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeStorageDetailService.wrapper(storeStorageDetailService.selectStoreStorageDetailById(id)));
    }

    /**
     * 新增入库详情
     */
    @PreAuthorize("@ss.hasPermi('store:storage_detail:add')")
    @Log(title = "入库详情", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StoreStorageDetail storeStorageDetail) {
        return AjaxResult.success(storeStorageDetailService.insertStoreStorageDetail(storeStorageDetail));
    }

    /**
     * 修改入库详情
     */
    @PreAuthorize("@ss.hasPermi('store:storage_detail:edit')")
    @Log(title = "入库详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StoreStorageDetail storeStorageDetail) {
        return AjaxResult.success(storeStorageDetailService.updateStoreStorageDetail(storeStorageDetail));
    }

    /**
     * 删除入库详情
     */
    @PreAuthorize("@ss.hasPermi('store:storage_detail:remove')")
    @Log(title = "入库详情", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeStorageDetailService.deleteStoreStorageDetailByIds(ids));
    }
}
