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
import com.ruoyi.store.domain.StoreOutboundDetail;
import com.ruoyi.store.service.IStoreOutboundDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库详情Controller
 *
 * @author hongru
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/store/outbound_detail")
public class StoreOutboundDetailController extends BaseController {
    @Resource
    private IStoreOutboundDetailService storeOutboundDetailService;

    /**
     * 查询出库详情列表
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(StoreOutboundDetail storeOutboundDetail) {
        startPage();
        List<StoreOutboundDetail> list = storeOutboundDetailService.selectStoreOutboundDetailList(storeOutboundDetail);
        return getDataTableWrapper(list, v -> storeOutboundDetailService.wrapper(v));
    }

    /**
     * 导出出库详情列表
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_detail:export')")
    @Log(title = "出库详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StoreOutboundDetail storeOutboundDetail) {
        List<StoreOutboundDetail> list = storeOutboundDetailService.selectStoreOutboundDetailList(storeOutboundDetail);
        ExcelUtil<StoreOutboundDetail> util = new ExcelUtil<StoreOutboundDetail>(StoreOutboundDetail.class);
        util.exportExcel(response, list, "出库详情数据");
    }

    /**
     * 获取出库详情详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeOutboundDetailService.wrapper(storeOutboundDetailService.selectStoreOutboundDetailById(id)));
    }

    /**
     * 新增出库详情
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_detail:add')")
    @Log(title = "出库详情", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StoreOutboundDetail storeOutboundDetail) {
        return AjaxResult.success(storeOutboundDetailService.insertStoreOutboundDetail(storeOutboundDetail));
    }

    /**
     * 修改出库详情
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_detail:edit')")
    @Log(title = "出库详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StoreOutboundDetail storeOutboundDetail) {
        return AjaxResult.success(storeOutboundDetailService.updateStoreOutboundDetail(storeOutboundDetail));
    }

    /**
     * 删除出库详情
     */
    @PreAuthorize("@ss.hasPermi('store:outbound_detail:remove')")
    @Log(title = "出库详情", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeOutboundDetailService.deleteStoreOutboundDetailByIds(ids));
    }
}
