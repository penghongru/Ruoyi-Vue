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
import com.ruoyi.production.domain.ProductionRecord;
import com.ruoyi.production.domain.wrapper.ProductionRecordWrapper;
import com.ruoyi.production.service.IProductionRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产记录Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "生产记录")
@RestController
@RequestMapping("/production/production_record")
public class ProductionRecordController extends BaseController {
    @Resource
    private IProductionRecordService productionRecordService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('production:production_record:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(productionRecordService.checkCodeUnique(code));
    }

    @ApiOperation("查询生产记录列表")
    @PreAuthorize("@ss.hasPermi('production:production_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionRecord productionRecord) {
        startPage();
        List<ProductionRecord> list = productionRecordService.selectProductionRecordList(productionRecord);
        return getDataTable(list);
    }

    @ApiOperation("查询生产记录列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('production:production_record:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ProductionRecord productionRecord) {
        startPage();
        List<ProductionRecord> list = productionRecordService.selectProductionRecordList(productionRecord);
        return getDataTableWrapper(list, productionRecordService::wrapper);
    }

    @ApiOperation("导出生产记录列表")
    @PreAuthorize("@ss.hasPermi('production:production_record:export')")
    @Log(title = "生产记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionRecord productionRecord) {
        List<ProductionRecord> list = productionRecordService.selectProductionRecordList(productionRecord);
        ExcelUtil<ProductionRecord> util = new ExcelUtil<ProductionRecord>(ProductionRecord.class);
        util.exportExcel(response, list, "生产记录数据");
    }

    @ApiOperation("获取生产记录详细信息")
    @PreAuthorize("@ss.hasPermi('production:production_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productionRecordService.selectProductionRecordById(id));
    }

    @ApiOperation("新增生产记录")
    @PreAuthorize("@ss.hasPermi('production:production_record:add')")
    @Log(title = "生产记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionRecordWrapper productionRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionRecord.setCreateBy(username);
        productionRecord.setCreateTime(nowDate);
        productionRecord.setUpdateBy(username);
        productionRecord.setUpdateTime(nowDate);
        return toAjax(productionRecordService.insertProductionRecord(productionRecord));
    }

    @ApiOperation("批量新增生产记录")
    @PreAuthorize("@ss.hasPermi('production:production_record:add')")
    @Log(title = "生产记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductionRecordWrapper> productionRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productionRecordList).forEach(productionRecord -> {
            productionRecord.setCreateBy(username);
            productionRecord.setCreateTime(nowDate);
            productionRecord.setUpdateBy(username);
            productionRecord.setUpdateTime(nowDate);
        });
        return toAjax(productionRecordService.insertProductionRecordBatch(productionRecordList));
    }

    @ApiOperation("修改生产记录")
    @PreAuthorize("@ss.hasPermi('production:production_record:edit')")
    @Log(title = "生产记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionRecordWrapper productionRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionRecord.setUpdateBy(username);
        productionRecord.setUpdateTime(nowDate);
        return toAjax(productionRecordService.updateProductionRecord(productionRecord));
    }

    @ApiOperation("修改生产记录,不包含子表")
    @PreAuthorize("@ss.hasPermi('production:production_record:edit')")
    @Log(title = "生产记录", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ProductionRecordWrapper productionRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionRecord.setUpdateBy(username);
        productionRecord.setUpdateTime(nowDate);
        return toAjax(productionRecordService.updateProductionRecordOrigin(productionRecord));
    }

    @ApiOperation("批量修改生产记录")
    @PreAuthorize("@ss.hasPermi('production:production_record:edit')")
    @Log(title = "生产记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductionRecordWrapper> productionRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productionRecordList).forEach(productionRecord -> {
            productionRecord.setUpdateBy(username);
            productionRecord.setUpdateTime(nowDate);
        });
        return toAjax(productionRecordService.updateProductionRecordBatch(productionRecordList));
    }

    @ApiOperation("删除生产记录 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('production:production_record:remove')")
    @Log(title = "生产记录 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productionRecordService.deleteProductionRecordByIds(ids));
    }

    @ApiOperation("删除生产记录 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('production:production_record:remove')")
    @Log(title = "生产记录 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(productionRecordService.deleteProductionRecordByIdsReal(ids));
    }
}
