package com.ruoyi.order.controller;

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
import com.ruoyi.order.domain.PurchaseWriteOff;
import com.ruoyi.order.service.IPurchaseWriteOffService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购冲销Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "采购冲销")
@RestController
@RequestMapping("/order/purchase_write_off")
public class PurchaseWriteOffController extends BaseController {
    @Resource
    private IPurchaseWriteOffService purchaseWriteOffService;

    @ApiOperation("查询采购冲销列表")
    @PreAuthorize("@ss.hasPermi('order:purchase_write_off:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseWriteOff purchaseWriteOff) {
        startPage();
        List<PurchaseWriteOff> list = purchaseWriteOffService.selectPurchaseWriteOffList(purchaseWriteOff);
        return getDataTable(list);
    }

    @ApiOperation("导出采购冲销列表")
    @PreAuthorize("@ss.hasPermi('order:purchase_write_off:export')")
    @Log(title = "采购冲销", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseWriteOff purchaseWriteOff) {
        List<PurchaseWriteOff> list = purchaseWriteOffService.selectPurchaseWriteOffList(purchaseWriteOff);
        ExcelUtil<PurchaseWriteOff> util = new ExcelUtil<PurchaseWriteOff>(PurchaseWriteOff.class);
        util.exportExcel(response, list, "采购冲销数据");
    }

    @ApiOperation("获取采购冲销详细信息")
    @PreAuthorize("@ss.hasPermi('order:purchase_write_off:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseWriteOffService.selectPurchaseWriteOffById(id));
    }

    @ApiOperation("新增采购冲销")
    @PreAuthorize("@ss.hasPermi('order:purchase_write_off:add')")
    @Log(title = "采购冲销", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseWriteOff purchaseWriteOff) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseWriteOff.setCreateBy(username);
        purchaseWriteOff.setCreateTime(nowDate);
        purchaseWriteOff.setUpdateBy(username);
        purchaseWriteOff.setUpdateTime(nowDate);
        return toAjax(purchaseWriteOffService.insertPurchaseWriteOff(purchaseWriteOff));
    }

    @ApiOperation("批量新增采购冲销")
    @PreAuthorize("@ss.hasPermi('order:purchase_write_off:add')")
    @Log(title = "采购冲销", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseWriteOff> purchaseWriteOffList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseWriteOffList).forEach(purchaseWriteOff -> {
            purchaseWriteOff.setCreateBy(username);
            purchaseWriteOff.setCreateTime(nowDate);
            purchaseWriteOff.setUpdateBy(username);
            purchaseWriteOff.setUpdateTime(nowDate);
        });
        return toAjax(purchaseWriteOffService.insertPurchaseWriteOffBatch(purchaseWriteOffList));
    }

    @ApiOperation("修改采购冲销")
    @PreAuthorize("@ss.hasPermi('order:purchase_write_off:edit')")
    @Log(title = "采购冲销", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseWriteOff purchaseWriteOff) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseWriteOff.setUpdateBy(username);
        purchaseWriteOff.setUpdateTime(nowDate);
        return toAjax(purchaseWriteOffService.updatePurchaseWriteOff(purchaseWriteOff));
    }

    @ApiOperation("批量修改采购冲销")
    @PreAuthorize("@ss.hasPermi('order:purchase_write_off:edit')")
    @Log(title = "采购冲销", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseWriteOff> purchaseWriteOffList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseWriteOffList).forEach(purchaseWriteOff -> {
            purchaseWriteOff.setUpdateBy(username);
            purchaseWriteOff.setUpdateTime(nowDate);
        });
        return toAjax(purchaseWriteOffService.updatePurchaseWriteOffBatch(purchaseWriteOffList));
    }

    @ApiOperation("删除采购冲销")
    @PreAuthorize("@ss.hasPermi('order:purchase_write_off:remove')")
    @Log(title = "采购冲销", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseWriteOffService.deletePurchaseWriteOffByIds(ids));
    }
}
