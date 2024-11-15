package com.ruoyi.storage.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.storage.domain.Packing;
import com.ruoyi.storage.domain.PackingImport;
import com.ruoyi.storage.domain.PackingProductImport;
import com.ruoyi.storage.service.IPackingService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 装箱Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "装箱")
@RestController
@RequestMapping("/storage/packing")
public class PackingController extends BaseController {
    @Resource
    private IPackingService packingService;

    @ApiOperation("装换至出库")
    @PostMapping("/trans/outbound/{packingId}")
    public AjaxResult trans2Outbound(@PathVariable("packingId") Long packingId) {
        return AjaxResult.success(packingService.trans2Outbound(packingId));
    }

    @ApiOperation("查询装箱列表")
    @PreAuthorize("@ss.hasPermi('storage:packing:list')")
    @GetMapping("/list")
    public TableDataInfo list(Packing packing) {
        startPage();
        List<Packing> list = packingService.selectPackingList(packing);
        return getDataTable(list);
    }

    @ApiOperation("导出装箱列表")
    @PreAuthorize("@ss.hasPermi('storage:packing:export')")
    @Log(title = "装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Packing packing) {
        List<Packing> list = packingService.selectPackingList(packing);
        ExcelUtil<Packing> util = new ExcelUtil<Packing>(Packing.class);
        util.exportExcel(response, list, "装箱数据");
    }

    @ApiOperation("导入装箱列表")
    @PostMapping("/import")
    public AjaxResult importProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<PackingImport> util = new ExcelUtil<>(PackingImport.class);
        List<PackingImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(packingService.insertPackingBatch(packingService.reactImportData(importList)));
    }

    @ApiOperation("导入装箱列表模版")
    @PostMapping("/import/template")
    public void importProductTemplate(HttpServletResponse response) {
        ExcelUtil<PackingImport> util = new ExcelUtil<PackingImport>(PackingImport.class);
        util.exportExcel(response, new ArrayList<>(), "装箱导入模版");
    }

    @ApiOperation("导入装箱产品列表")
    @PostMapping("/product/import")
    public AjaxResult importPackageProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<PackingProductImport> util = new ExcelUtil<>(PackingProductImport.class);
        List<PackingProductImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(packingService.reactProductImportData(importList));
    }

    @ApiOperation("导入装箱产品列表模版")
    @PostMapping("/product/import/template")
    public void importPackageProductTemplate(HttpServletResponse response) {
        ExcelUtil<PackingProductImport> util = new ExcelUtil<PackingProductImport>(PackingProductImport.class);
        util.exportExcel(response, new ArrayList<>(), "装箱导入模版");
    }

    @ApiOperation("获取装箱详细信息")
    @PreAuthorize("@ss.hasPermi('storage:packing:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(packingService.selectPackingById(id));
    }

    @ApiOperation("新增装箱")
    @PreAuthorize("@ss.hasPermi('storage:packing:add')")
    @Log(title = "装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Packing packing) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        packing.setCreateBy(username);
        packing.setCreateTime(nowDate);
        packing.setUpdateBy(username);
        packing.setUpdateTime(nowDate);
        return toAjax(packingService.insertPacking(packing));
    }

    @ApiOperation("批量新增装箱")
    @PreAuthorize("@ss.hasPermi('storage:packing:add')")
    @Log(title = "装箱", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Packing> packingList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(packingList).forEach(packing -> {
            packing.setCreateBy(username);
            packing.setCreateTime(nowDate);
            packing.setUpdateBy(username);
            packing.setUpdateTime(nowDate);
        });
        return toAjax(packingService.insertPackingBatch(packingList));
    }

    @ApiOperation("修改装箱")
    @PreAuthorize("@ss.hasPermi('storage:packing:edit')")
    @Log(title = "装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Packing packing) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        packing.setUpdateBy(username);
        packing.setUpdateTime(nowDate);
        return toAjax(packingService.updatePacking(packing));
    }

    @ApiOperation("批量修改装箱")
    @PreAuthorize("@ss.hasPermi('storage:packing:edit')")
    @Log(title = "装箱", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Packing> packingList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(packingList).forEach(packing -> {
            packing.setUpdateBy(username);
            packing.setUpdateTime(nowDate);
        });
        return toAjax(packingService.updatePackingBatch(packingList));
    }

    @ApiOperation("删除装箱")
    @PreAuthorize("@ss.hasPermi('storage:packing:remove')")
    @Log(title = "装箱", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(packingService.deletePackingByIds(ids));
    }
}
