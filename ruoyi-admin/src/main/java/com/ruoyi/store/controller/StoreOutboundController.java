package com.ruoyi.store.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.store.domain.RelOutboundStorageWrapper;
import com.ruoyi.store.domain.StoreOutboundWrapper;
import com.ruoyi.store.domain.StoreStorageWrapper;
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
import com.ruoyi.store.domain.StoreOutbound;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库Controller
 * 
 * @author hongru
 * @date 2023-12-19
 */
@RestController
@RequestMapping("/store/outbound")
public class StoreOutboundController extends BaseController {
    @Resource
    private IStoreOutboundService storeOutboundService;


    /**
     * 跟据商品库存返回对应的入库单
     */
    @PreAuthorize("@ss.hasPermi('store:outbound:list')")
    @PostMapping("/storage/{type}")
    public AjaxResult list(@RequestBody StoreOutboundWrapper storeOutbound,@PathVariable("type") String type) {
        List<RelOutboundStorageWrapper> result = storeOutboundService.selectStorageOrder(storeOutbound, type);
        return AjaxResult.success(result);
    }


    /**
     * 查询出库列表
     */
    @PreAuthorize("@ss.hasPermi('store:outbound:list')")
    @GetMapping("/list")
    public TableDataInfo list(StoreOutbound storeOutbound) {
        startPage();
        List<StoreOutbound> list = storeOutboundService.selectStoreOutboundList(storeOutbound);
        return getDataTableWrapper(list, v -> storeOutboundService.wrapper(v));
    }

    /**
     * 导出出库列表
     */
    @PreAuthorize("@ss.hasPermi('store:outbound:export')")
    @Log(title = "出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StoreOutbound storeOutbound) {
        List<StoreOutbound> list = storeOutboundService.selectStoreOutboundList(storeOutbound);
        ExcelUtil<StoreOutbound> util = new ExcelUtil<StoreOutbound>(StoreOutbound.class);
        util.exportExcel(response, list, "出库数据");
    }

    /**
     * 获取出库详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:outbound:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeOutboundService.wrapper(storeOutboundService.selectStoreOutboundById(id)));
    }

    /**
     * 新增出库
     */
    @PreAuthorize("@ss.hasPermi('store:outbound:add')")
    @Log(title = "出库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StoreOutboundWrapper storeOutbound) {
        return AjaxResult.success(storeOutboundService.insertStoreOutbound(storeOutbound));
    }

    /**
     * 修改出库
     */
    @PreAuthorize("@ss.hasPermi('store:outbound:edit')")
    @Log(title = "出库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StoreOutboundWrapper storeOutbound) {
        return AjaxResult.success(storeOutboundService.updateStoreOutbound(storeOutbound));
    }

    /**
     * 删除出库
     */
    @PreAuthorize("@ss.hasPermi('store:outbound:remove')")
    @Log(title = "出库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeOutboundService.deleteStoreOutboundByIds(ids));
    }
}
