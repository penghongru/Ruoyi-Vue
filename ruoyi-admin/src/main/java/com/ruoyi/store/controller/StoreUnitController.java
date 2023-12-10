package com.ruoyi.store.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.store.domain.StoreUnitWrapper;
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
import com.ruoyi.store.domain.StoreUnit;
import com.ruoyi.store.service.IStoreUnitService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 仓储单位Controller
 * 
 * @author hongru
 * @date 2023-12-07
 */
@RestController
@RequestMapping("/store/store_unit")
public class StoreUnitController extends BaseController {
    @Resource
    private IStoreUnitService storeUnitService;

    /**
     * 查询仓储单位列表
     */
    @PreAuthorize("@ss.hasPermi('store:store_unit:list')")
    @GetMapping("/list")
    public TableDataInfo list(StoreUnit storeUnit) {
        startPage();
        List<StoreUnit> list = storeUnitService.selectStoreUnitList(storeUnit);
        return getDataTableWrapper(list,v -> storeUnitService.wrapper(v));
    }

    /**
     * 导出仓储单位列表
     */
    @PreAuthorize("@ss.hasPermi('store:store_unit:export')")
    @Log(title = "仓储单位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StoreUnit storeUnit) {
        List<StoreUnit> list = storeUnitService.selectStoreUnitList(storeUnit);
        ExcelUtil<StoreUnit> util = new ExcelUtil<StoreUnit>(StoreUnit.class);
        util.exportExcel(response, list, "仓储单位数据");
    }

    /**
     * 获取仓储单位详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:store_unit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeUnitService.wrapper(storeUnitService.selectStoreUnitById(id)));
    }

    /**
     * 获取仓储单位详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:store_unit:query')")
    @GetMapping(value = "/stock/{id}")
    public AjaxResult getStock(@PathVariable("id") Long id) {
        return success(storeUnitService.stock(id));
    }

    /**
     * 新增仓储单位
     */
    @PreAuthorize("@ss.hasPermi('store:store_unit:add')")
    @Log(title = "仓储单位", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StoreUnitWrapper storeUnit) {
        return AjaxResult.success(storeUnitService.insertStoreUnit(storeUnit));
    }

    /**
     * 修改仓储单位
     */
    @PreAuthorize("@ss.hasPermi('store:store_unit:edit')")
    @Log(title = "仓储单位", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StoreUnitWrapper storeUnit) {
        return AjaxResult.success(storeUnitService.updateStoreUnit(storeUnit));
    }

    /**
     * 删除仓储单位
     */
    @PreAuthorize("@ss.hasPermi('store:store_unit:remove')")
    @Log(title = "仓储单位", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeUnitService.deleteStoreUnitByIds(ids));
    }
}
