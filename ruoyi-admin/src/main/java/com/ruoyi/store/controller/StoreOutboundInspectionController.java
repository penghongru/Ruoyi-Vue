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
import com.ruoyi.store.domain.StoreOutboundInspection;
import com.ruoyi.store.service.IStoreOutboundInspectionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库质检Controller
 *
 * @author hongru
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/store/outbound_inspection")
public class StoreOutboundInspectionController extends BaseController {
    @Resource
    private IStoreOutboundInspectionService storeOutboundInspectionService;

    /**
     * 查询出库质检列表
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_inspection:list')")
    @GetMapping("/list")
    public TableDataInfo list(StoreOutboundInspection storeOutboundInspection) {
        startPage();
        List<StoreOutboundInspection> list = storeOutboundInspectionService.selectStoreOutboundInspectionList(storeOutboundInspection);
        return getDataTableWrapper(list, v -> storeOutboundInspectionService.wrapper(v));
    }

    /**
     * 导出出库质检列表
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_inspection:export')")
    @Log(title = "出库质检", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StoreOutboundInspection storeOutboundInspection) {
        List<StoreOutboundInspection> list = storeOutboundInspectionService.selectStoreOutboundInspectionList(storeOutboundInspection);
        ExcelUtil<StoreOutboundInspection> util = new ExcelUtil<StoreOutboundInspection>(StoreOutboundInspection.class);
        util.exportExcel(response, list, "出库质检数据");
    }

    /**
     * 获取出库质检详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_inspection:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeOutboundInspectionService.wrapper(storeOutboundInspectionService.selectStoreOutboundInspectionById(id)));
    }

    /**
     * 新增出库质检
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_inspection:add')")
    @Log(title = "出库质检", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StoreOutboundInspection storeOutboundInspection) {
        return AjaxResult.success(storeOutboundInspectionService.insertStoreOutboundInspection(storeOutboundInspection));
    }

    /**
     * 修改出库质检
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_inspection:edit')")
    @Log(title = "出库质检", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StoreOutboundInspection storeOutboundInspection) {
        return AjaxResult.success(storeOutboundInspectionService.updateStoreOutboundInspection(storeOutboundInspection));
    }

    /**
     * 删除出库质检
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_inspection:remove')")
    @Log(title = "出库质检", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeOutboundInspectionService.deleteStoreOutboundInspectionByIds(ids));
    }
}
