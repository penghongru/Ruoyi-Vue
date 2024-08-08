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
import com.ruoyi.storage.domain.Returned;
import com.ruoyi.storage.domain.ReturnedDetail;
import com.ruoyi.storage.domain.ReturnedImport;
import com.ruoyi.storage.domain.ReturnedProductImport;
import com.ruoyi.storage.service.IReturnedService;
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
 * 退货Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "退货")
@RestController
@RequestMapping("/storage/returned")
public class ReturnedController extends BaseController {
    @Resource
    private IReturnedService returnedService;

    @ApiOperation("查询退货列表")
    @PreAuthorize("@ss.hasPermi('storage:returned:list')")
    @GetMapping("/list")
    public TableDataInfo list(Returned returned) {
        startPage();
        List<Returned> list = returnedService.selectReturnedList(returned);
        return getDataTable(list);
    }

    @ApiOperation("导出退货列表")
    @PreAuthorize("@ss.hasPermi('storage:returned:export')")
    @Log(title = "退货", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Returned returned) {
        List<Returned> list = returnedService.selectReturnedList(returned);
        ExcelUtil<Returned> util = new ExcelUtil<Returned>(Returned.class);
        util.exportExcel(response, list, "退货数据");
    }

    @ApiOperation("导入订单列表")
    @PostMapping("/import")
    public AjaxResult importProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<ReturnedImport> util = new ExcelUtil<>(ReturnedImport.class);
        List<ReturnedImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(returnedService.insertReturnedBatch(returnedService.reactImportData(importList)));
    }

    @ApiOperation("导入订单列表模版")
    @PostMapping("/import/template")
    public void importProductTemplate(HttpServletResponse response) {
        ExcelUtil<ReturnedImport> util = new ExcelUtil<ReturnedImport>(ReturnedImport.class);
        util.exportExcel(response, new ArrayList<>(), "订单导入模版");
    }

    @ApiOperation("导入订单产品列表")
    @PostMapping("/product/import")
    public AjaxResult importReturnProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<ReturnedProductImport> util = new ExcelUtil<>(ReturnedProductImport.class);
        List<ReturnedProductImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(returnedService.reactReturnImportData(importList));
    }

    @ApiOperation("导入订单产品列表模版")
    @PostMapping("/product/import/template")
    public void importReturnProductTemplate(HttpServletResponse response) {
        ExcelUtil<ReturnedProductImport> util = new ExcelUtil<ReturnedProductImport>(ReturnedProductImport.class);
        util.exportExcel(response, new ArrayList<>(), "订单导入模版");
    }

    @ApiOperation("获取退货详细信息")
    @PreAuthorize("@ss.hasPermi('storage:returned:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(returnedService.selectReturnedById(id));
    }

    @ApiOperation("新增退货")
    @PreAuthorize("@ss.hasPermi('storage:returned:add')")
    @Log(title = "退货", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Returned returned) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        returned.setCreateBy(username);
        returned.setCreateTime(nowDate);
        returned.setUpdateBy(username);
        returned.setUpdateTime(nowDate);
        return toAjax(returnedService.insertReturned(returned));
    }

    @ApiOperation("批量新增退货")
    @PreAuthorize("@ss.hasPermi('storage:returned:add')")
    @Log(title = "退货", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Returned> returnedList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(returnedList).forEach(returned -> {
            returned.setCreateBy(username);
            returned.setCreateTime(nowDate);
            returned.setUpdateBy(username);
            returned.setUpdateTime(nowDate);
        });
        return toAjax(returnedService.insertReturnedBatch(returnedList));
    }

    @ApiOperation("修改退货")
    @PreAuthorize("@ss.hasPermi('storage:returned:edit')")
    @Log(title = "退货", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Returned returned) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        returned.setUpdateBy(username);
        returned.setUpdateTime(nowDate);
        return toAjax(returnedService.updateReturned(returned));
    }

    @ApiOperation("批量修改退货")
    @PreAuthorize("@ss.hasPermi('storage:returned:edit')")
    @Log(title = "退货", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Returned> returnedList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(returnedList).forEach(returned -> {
            returned.setUpdateBy(username);
            returned.setUpdateTime(nowDate);
        });
        return toAjax(returnedService.updateReturnedBatch(returnedList));
    }

    @ApiOperation("删除退货")
    @PreAuthorize("@ss.hasPermi('storage:returned:remove')")
    @Log(title = "退货", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(returnedService.deleteReturnedByIds(ids));
    }
}
