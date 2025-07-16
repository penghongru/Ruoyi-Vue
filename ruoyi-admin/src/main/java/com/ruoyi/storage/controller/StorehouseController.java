package com.ruoyi.storage.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.storage.domain.Storehouse;
import com.ruoyi.storage.domain.StorehouseStock;
import com.ruoyi.storage.domain.StorehouseStockUpdate;
import com.ruoyi.storage.service.IStorehouseService;
import com.ruoyi.business.service.IndexService;
import com.ruoyi.business.domain.StockQuery;
import com.ruoyi.business.domain.StockResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 仓库Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "仓库")
@RestController
@RequestMapping("/storage/storehouse")
public class StorehouseController extends BaseController {
    @Resource
    private IStorehouseService storehouseService;

    @Resource
    private IndexService indexService;

    @ApiOperation("查询仓库列表")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:list')")
    @GetMapping("/list")
    public TableDataInfo list(Storehouse storehouse) {
        startPage();
        List<Storehouse> list = storehouseService.selectStorehouseList(storehouse);
        return getDataTable(list);
    }

    @ApiOperation("导出仓库列表")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:export')")
    @Log(title = "仓库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Storehouse storehouse) {
        List<Storehouse> list = storehouseService.selectStorehouseList(storehouse);
        ExcelUtil<Storehouse> util = new ExcelUtil<Storehouse>(Storehouse.class);
        util.exportExcel(response, list, "仓库数据");
    }

    @ApiOperation("导出仓库库存")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:export')")
    @Log(title = "仓库", businessType = BusinessType.EXPORT)
    @PostMapping("/export/storehouse/{storehouseId}")
    public void exportStorehouse(HttpServletResponse response, @PathVariable("storehouseId") Long storehouseId) {
        // 使用与库存明细弹窗相同的查询逻辑，确保导出的数据是合并后的结果
        List<StorehouseStock> stocks = storehouseService.selectStorehouseStockList(storehouseId, null);
        ExcelUtil<StorehouseStock> util = new ExcelUtil<>(StorehouseStock.class);
        util.exportExcel(response, stocks, "库存数据");
    }

    @ApiOperation("获取仓库详细信息")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storehouseService.selectStorehouseById(id));
    }

    @ApiOperation("获取仓库基本信息")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:query')")
    @GetMapping(value = "/{id}/basic")
    public AjaxResult getBasicInfo(@PathVariable("id") Long id) {
        return success(storehouseService.selectStorehouseBasicInfoById(id));
    }

    @ApiOperation("分页查询仓库库存列表")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:query')")
    @GetMapping(value = "/{id}/stock")
    public TableDataInfo getStorehouseStockList(@PathVariable("id") Long id, String sku) {
        startPage();
        List<StorehouseStock> list = storehouseService.selectStorehouseStockList(id, sku);
        return getDataTable(list);
    }

    @ApiOperation("分页查询仓库表单库存列表")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:query')")
    @GetMapping(value = "/{id}/form-stock")
    public TableDataInfo getStorehouseFormStockList(@PathVariable("id") Long id, String sku) {
        startPage();
        List<StorehouseStock> list = storehouseService.selectStorehouseFormStockList(id, sku);
        return getDataTable(list);
    }

    @ApiOperation("新增仓库")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:add')")
    @Log(title = "仓库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Storehouse storehouse) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouse.setCreateBy(username);
        storehouse.setCreateTime(nowDate);
        storehouse.setUpdateBy(username);
        storehouse.setUpdateTime(nowDate);
        int result = storehouseService.insertStorehouse(storehouse);
        if (result > 0) {
            return AjaxResult.success("新增成功", storehouse);
        } else {
            return AjaxResult.error("新增失败");
        }
    }

    @ApiOperation("批量新增仓库")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:add')")
    @Log(title = "仓库", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Storehouse> storehouseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseList).forEach(storehouse -> {
            storehouse.setCreateBy(username);
            storehouse.setCreateTime(nowDate);
            storehouse.setUpdateBy(username);
            storehouse.setUpdateTime(nowDate);
        });
        return toAjax(storehouseService.insertStorehouseBatch(storehouseList));
    }

    @ApiOperation("修改仓库")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:edit')")
    @Log(title = "仓库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Storehouse storehouse) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouse.setUpdateBy(username);
        storehouse.setUpdateTime(nowDate);
        return toAjax(storehouseService.updateStorehouse(storehouse));
    }

    @ApiOperation("批量修改仓库")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:edit')")
    @Log(title = "仓库", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Storehouse> storehouseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseList).forEach(storehouse -> {
            storehouse.setUpdateBy(username);
            storehouse.setUpdateTime(nowDate);
        });
        return toAjax(storehouseService.updateStorehouseBatch(storehouseList));
    }

    @ApiOperation("删除仓库")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:remove')")
    @Log(title = "仓库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storehouseService.deleteStorehouseByIds(ids));
    }

    @ApiOperation("智能更新仓库库存")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:edit')")
    @PostMapping(value = "/{id}/smart-update-stock")
    public AjaxResult smartUpdateStorehouseStock(@PathVariable("id") Long id, @RequestBody StorehouseStockUpdate updateData) {
        updateData.setStorehouseId(id);
        return toAjax(storehouseService.smartUpdateStorehouseStock(
                id,
                updateData.getAddList(),
                updateData.getUpdateList(),
                updateData.getDeleteIds()
        ));
    }

    @ApiOperation("调试：验证产品库存计算")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:query')")
    @GetMapping(value = "/debug/stock/{productNo}")
    public AjaxResult debugProductStock(@PathVariable("productNo") String productNo) {
        // 获取所有仓库的库存数据进行对比
        java.util.Map<String, Object> result = new java.util.HashMap<>();

        // 使用首页的查询逻辑（实时计算）
        StockQuery stockQuery = new StockQuery();
        stockQuery.setProductNo(productNo);
        stockQuery.setPageNum(1);
        stockQuery.setPageSize(10);

        try {
            StockResult stockResult = indexService.pageProductStock(stockQuery);
            result.put("homePageStock", stockResult.getRows());
        } catch (Exception e) {
            result.put("homePageStock", "查询失败: " + e.getMessage());
        }

        // 使用仓库的查询逻辑（修改后的逻辑）
        try {
            java.util.List<com.ruoyi.storage.domain.StorehouseStock> warehouseStock =
                    storehouseService.selectStorehouseStockList(1L, productNo); // 假设仓库ID为1
            result.put("warehouseStock", warehouseStock);
        } catch (Exception e) {
            result.put("warehouseStock", "查询失败: " + e.getMessage());
        }

        result.put("productNo", productNo);
        result.put("debugTime", new java.util.Date());

        return success(result);
    }
}
