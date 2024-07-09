package com.ruoyi.doc.controller;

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
import com.ruoyi.doc.domain.Store;
import com.ruoyi.doc.service.IStoreService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 店铺Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "店铺")
@RestController
@RequestMapping("/doc/store")
public class StoreController extends BaseController {
    @Resource
    private IStoreService storeService;

    @ApiOperation("查询店铺列表")
    @PreAuthorize("@ss.hasPermi('doc:store:list')")
    @GetMapping("/list")
    public TableDataInfo list(Store store) {
        startPage();
        List<Store> list = storeService.selectStoreList(store);
        return getDataTable(list);
    }

    @ApiOperation("导出店铺列表")
    @PreAuthorize("@ss.hasPermi('doc:store:export')")
    @Log(title = "店铺", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Store store) {
        List<Store> list = storeService.selectStoreList(store);
        ExcelUtil<Store> util = new ExcelUtil<Store>(Store.class);
        util.exportExcel(response, list, "店铺数据");
    }

    @ApiOperation("获取店铺详细信息")
    @PreAuthorize("@ss.hasPermi('doc:store:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeService.selectStoreById(id));
    }

    @ApiOperation("新增店铺")
    @PreAuthorize("@ss.hasPermi('doc:store:add')")
    @Log(title = "店铺", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Store store) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        store.setCreateBy(username);
        store.setCreateTime(nowDate);
        store.setUpdateBy(username);
        store.setUpdateTime(nowDate);
        return toAjax(storeService.insertStore(store));
    }

    @ApiOperation("批量新增店铺")
    @PreAuthorize("@ss.hasPermi('doc:store:add')")
    @Log(title = "店铺", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Store> storeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storeList).forEach(store -> {
            store.setCreateBy(username);
            store.setCreateTime(nowDate);
            store.setUpdateBy(username);
            store.setUpdateTime(nowDate);
        });
        return toAjax(storeService.insertStoreBatch(storeList));
    }

    @ApiOperation("修改店铺")
    @PreAuthorize("@ss.hasPermi('doc:store:edit')")
    @Log(title = "店铺", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Store store) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        store.setUpdateBy(username);
        store.setUpdateTime(nowDate);
        return toAjax(storeService.updateStore(store));
    }

    @ApiOperation("批量修改店铺")
    @PreAuthorize("@ss.hasPermi('doc:store:edit')")
    @Log(title = "店铺", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Store> storeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storeList).forEach(store -> {
            store.setUpdateBy(username);
            store.setUpdateTime(nowDate);
        });
        return toAjax(storeService.updateStoreBatch(storeList));
    }

    @ApiOperation("删除店铺")
    @PreAuthorize("@ss.hasPermi('doc:store:remove')")
    @Log(title = "店铺", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeService.deleteStoreByIds(ids));
    }
}
