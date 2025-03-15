package com.ruoyi.production.controller;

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
import com.ruoyi.production.domain.ProductionOrder;
import com.ruoyi.production.domain.wrapper.ProductionOrderWrapper;
import com.ruoyi.production.service.IProductionOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产单Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "生产单")
@RestController
@RequestMapping("/production/production_order")
public class ProductionOrderController extends BaseController {
    @Resource
    private IProductionOrderService productionOrderService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('production:production_order:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(productionOrderService.checkCodeUnique(code));
    }

    @ApiOperation("查询生产单列表")
    @PreAuthorize("@ss.hasPermi('production:production_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionOrder productionOrder) {
        startPage();
        List<ProductionOrder> list = productionOrderService.selectProductionOrderList(productionOrder);
        return getDataTable(list);
    }

    @ApiOperation("查询生产单列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('production:production_order:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ProductionOrder productionOrder) {
        startPage();
        List<ProductionOrder> list = productionOrderService.selectProductionOrderList(productionOrder);
        return getDataTableWrapper(list, productionOrderService::wrapper);
    }

    @ApiOperation("导出生产单列表")
    @PreAuthorize("@ss.hasPermi('production:production_order:export')")
    @Log(title = "生产单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionOrder productionOrder) {
        List<ProductionOrder> list = productionOrderService.selectProductionOrderList(productionOrder);
        ExcelUtil<ProductionOrder> util = new ExcelUtil<ProductionOrder>(ProductionOrder.class);
        util.exportExcel(response, list, "生产单数据");
    }

    @ApiOperation("获取生产单详细信息")
    @PreAuthorize("@ss.hasPermi('production:production_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productionOrderService.selectProductionOrderById(id));
    }

    @ApiOperation("新增生产单")
    @PreAuthorize("@ss.hasPermi('production:production_order:add')")
    @Log(title = "生产单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionOrderWrapper productionOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionOrder.setCreateBy(username);
        productionOrder.setCreateTime(nowDate);
        productionOrder.setUpdateBy(username);
        productionOrder.setUpdateTime(nowDate);
        return toAjax(productionOrderService.insertProductionOrder(productionOrder));
    }

    @ApiOperation("批量新增生产单")
    @PreAuthorize("@ss.hasPermi('production:production_order:add')")
    @Log(title = "生产单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductionOrderWrapper> productionOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productionOrderList).forEach(productionOrder -> {
            productionOrder.setCreateBy(username);
            productionOrder.setCreateTime(nowDate);
            productionOrder.setUpdateBy(username);
            productionOrder.setUpdateTime(nowDate);
        });
        return toAjax(productionOrderService.insertProductionOrderBatch(productionOrderList));
    }

    @ApiOperation("修改生产单")
    @PreAuthorize("@ss.hasPermi('production:production_order:edit')")
    @Log(title = "生产单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionOrderWrapper productionOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionOrder.setUpdateBy(username);
        productionOrder.setUpdateTime(nowDate);
        return toAjax(productionOrderService.updateProductionOrder(productionOrder));
    }

    @ApiOperation("修改生产单,不包含子表")
    @PreAuthorize("@ss.hasPermi('production:production_order:edit')")
    @Log(title = "生产单", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ProductionOrderWrapper productionOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionOrder.setUpdateBy(username);
        productionOrder.setUpdateTime(nowDate);
        return toAjax(productionOrderService.updateProductionOrderOrigin(productionOrder));
    }

    @ApiOperation("批量修改生产单")
    @PreAuthorize("@ss.hasPermi('production:production_order:edit')")
    @Log(title = "生产单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductionOrderWrapper> productionOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productionOrderList).forEach(productionOrder -> {
            productionOrder.setUpdateBy(username);
            productionOrder.setUpdateTime(nowDate);
        });
        return toAjax(productionOrderService.updateProductionOrderBatch(productionOrderList));
    }

    @ApiOperation("删除生产单 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('production:production_order:remove')")
    @Log(title = "生产单 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productionOrderService.deleteProductionOrderByIds(ids));
    }

    @ApiOperation("删除生产单 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('production:production_order:remove')")
    @Log(title = "生产单 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(productionOrderService.deleteProductionOrderByIdsReal(ids));
    }
}
