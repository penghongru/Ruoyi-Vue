package com.ruoyi.storage.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.domain.OrderImport;
import com.ruoyi.storage.domain.Outbound;
import com.ruoyi.storage.domain.OutboundDetail;
import com.ruoyi.storage.domain.OutboundImport;
import com.ruoyi.storage.domain.OutboundProductImport;
import com.ruoyi.storage.service.IOutboundService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;

/**
 * 出库Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "出库")
@RestController
@RequestMapping("/storage/outbound")
public class OutboundController extends BaseController {
    @Resource
    private IOutboundService outboundService;

    @ApiOperation("查询出库列表")
    @PreAuthorize("@ss.hasPermi('storage:outbound:list')")
    @GetMapping("/list")
    public TableDataInfo list(Outbound outbound) {
        startPage();
        List<Outbound> list = outboundService.selectOutboundList(outbound);
        return getDataTable(list);
    }

    @ApiOperation("导出出库列表")
    @PreAuthorize("@ss.hasPermi('storage:outbound:export')")
    @Log(title = "出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Outbound outbound) {
        List<Outbound> list = outboundService.selectOutboundList(outbound);
        ExcelUtil<Outbound> util = new ExcelUtil<Outbound>(Outbound.class);
        util.exportExcel(response, list, "出库数据");
    }

    @ApiOperation("导入出库单列表")
    @PostMapping("/import")
    public AjaxResult importProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<OutboundImport> util = new ExcelUtil<>(OutboundImport.class);
        List<OutboundImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(outboundService.insertOutboundBatch(outboundService.reactImportData(importList)));
    }

    @ApiOperation("导入出库单列表模版")
    @PostMapping("/import/template")
    public void importProductTemplate(HttpServletResponse response) {
        ExcelUtil<OutboundImport> util = new ExcelUtil<OutboundImport>(OutboundImport.class);
        util.exportExcel(response, new ArrayList<>(), "出库单导入模版");
    }

    @ApiOperation("导入出库单产品列表")
    @PostMapping("/product/import")
    public AjaxResult importOutboundProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<OutboundProductImport> util = new ExcelUtil<>(OutboundProductImport.class);
        List<OutboundProductImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(outboundService.reactProductImportData(importList));
    }

    @ApiOperation("导入出库单产品列表模版")
    @PostMapping("/product/import/template")
    public void importOutboundProductTemplate(HttpServletResponse response) {
        ExcelUtil<OutboundProductImport> util = new ExcelUtil<OutboundProductImport>(OutboundProductImport.class);
        util.exportExcel(response, new ArrayList<>(), "出库单导入模版");
    }

    @ApiOperation("获取出库详细信息")
    @PreAuthorize("@ss.hasPermi('storage:outbound:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(outboundService.selectOutboundById(id));
    }

    @ApiOperation("新增出库")
    @PreAuthorize("@ss.hasPermi('storage:outbound:add')")
    @Log(title = "出库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Outbound outbound) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outbound.setCreateBy(username);
        outbound.setCreateTime(nowDate);
        outbound.setUpdateBy(username);
        outbound.setUpdateTime(nowDate);
        return toAjax(outboundService.insertOutbound(outbound));
    }

    @ApiOperation("批量新增出库")
    @PreAuthorize("@ss.hasPermi('storage:outbound:add')")
    @Log(title = "出库", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Outbound> outboundList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundList).forEach(outbound -> {
            outbound.setCreateBy(username);
            outbound.setCreateTime(nowDate);
            outbound.setUpdateBy(username);
            outbound.setUpdateTime(nowDate);
        });
        return toAjax(outboundService.insertOutboundBatch(outboundList));
    }

    @ApiOperation("修改出库")
    @PreAuthorize("@ss.hasPermi('storage:outbound:edit')")
    @Log(title = "出库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Outbound outbound) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outbound.setUpdateBy(username);
        outbound.setUpdateTime(nowDate);
        return toAjax(outboundService.updateOutbound(outbound));
    }

    @ApiOperation("批量修改出库")
    @PreAuthorize("@ss.hasPermi('storage:outbound:edit')")
    @Log(title = "出库", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Outbound> outboundList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundList).forEach(outbound -> {
            outbound.setUpdateBy(username);
            outbound.setUpdateTime(nowDate);
        });
        return toAjax(outboundService.updateOutboundBatch(outboundList));
    }

    @ApiOperation("删除出库")
    @PreAuthorize("@ss.hasPermi('storage:outbound:remove')")
    @Log(title = "出库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(outboundService.deleteOutboundByIds(ids));
    }
}
