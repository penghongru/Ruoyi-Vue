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
import com.ruoyi.production.domain.ProductionProcess;
import com.ruoyi.production.domain.wrapper.ProductionProcessWrapper;
import com.ruoyi.production.service.IProductionProcessService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产工序Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "生产工序")
@RestController
@RequestMapping("/production/production_process")
public class ProductionProcessController extends BaseController {
    @Resource
    private IProductionProcessService productionProcessService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('production:production_process:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(productionProcessService.checkCodeUnique(code));
    }

    @ApiOperation("查询生产工序列表")
    @PreAuthorize("@ss.hasPermi('production:production_process:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionProcess productionProcess) {
        startPage();
        List<ProductionProcess> list = productionProcessService.selectProductionProcessList(productionProcess);
        return getDataTable(list);
    }

    @ApiOperation("查询生产工序列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('production:production_process:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ProductionProcess productionProcess) {
        startPage();
        List<ProductionProcess> list = productionProcessService.selectProductionProcessList(productionProcess);
        return getDataTableWrapper(list, productionProcessService::wrapper);
    }

    @ApiOperation("导出生产工序列表")
    @PreAuthorize("@ss.hasPermi('production:production_process:export')")
    @Log(title = "生产工序", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionProcess productionProcess) {
        List<ProductionProcess> list = productionProcessService.selectProductionProcessList(productionProcess);
        ExcelUtil<ProductionProcess> util = new ExcelUtil<ProductionProcess>(ProductionProcess.class);
        util.exportExcel(response, list, "生产工序数据");
    }

    @ApiOperation("获取生产工序详细信息")
    @PreAuthorize("@ss.hasPermi('production:production_process:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productionProcessService.selectProductionProcessById(id));
    }

    @ApiOperation("新增生产工序")
    @PreAuthorize("@ss.hasPermi('production:production_process:add')")
    @Log(title = "生产工序", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionProcessWrapper productionProcess) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionProcess.setCreateBy(username);
        productionProcess.setCreateTime(nowDate);
        productionProcess.setUpdateBy(username);
        productionProcess.setUpdateTime(nowDate);
        return toAjax(productionProcessService.insertProductionProcess(productionProcess));
    }

    @ApiOperation("批量新增生产工序")
    @PreAuthorize("@ss.hasPermi('production:production_process:add')")
    @Log(title = "生产工序", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductionProcessWrapper> productionProcessList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productionProcessList).forEach(productionProcess -> {
            productionProcess.setCreateBy(username);
            productionProcess.setCreateTime(nowDate);
            productionProcess.setUpdateBy(username);
            productionProcess.setUpdateTime(nowDate);
        });
        return toAjax(productionProcessService.insertProductionProcessBatch(productionProcessList));
    }

    @ApiOperation("修改生产工序")
    @PreAuthorize("@ss.hasPermi('production:production_process:edit')")
    @Log(title = "生产工序", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionProcessWrapper productionProcess) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionProcess.setUpdateBy(username);
        productionProcess.setUpdateTime(nowDate);
        return toAjax(productionProcessService.updateProductionProcess(productionProcess));
    }

    @ApiOperation("修改生产工序,不包含子表")
    @PreAuthorize("@ss.hasPermi('production:production_process:edit')")
    @Log(title = "生产工序", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ProductionProcessWrapper productionProcess) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionProcess.setUpdateBy(username);
        productionProcess.setUpdateTime(nowDate);
        return toAjax(productionProcessService.updateProductionProcessOrigin(productionProcess));
    }

    @ApiOperation("批量修改生产工序")
    @PreAuthorize("@ss.hasPermi('production:production_process:edit')")
    @Log(title = "生产工序", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductionProcessWrapper> productionProcessList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productionProcessList).forEach(productionProcess -> {
            productionProcess.setUpdateBy(username);
            productionProcess.setUpdateTime(nowDate);
        });
        return toAjax(productionProcessService.updateProductionProcessBatch(productionProcessList));
    }

    @ApiOperation("删除生产工序 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('production:production_process:remove')")
    @Log(title = "生产工序 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productionProcessService.deleteProductionProcessByIds(ids));
    }

    @ApiOperation("删除生产工序 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('production:production_process:remove')")
    @Log(title = "生产工序 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(productionProcessService.deleteProductionProcessByIdsReal(ids));
    }
}
