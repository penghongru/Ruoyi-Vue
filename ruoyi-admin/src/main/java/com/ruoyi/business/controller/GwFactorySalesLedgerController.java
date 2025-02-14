package com.ruoyi.business.controller;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.google.common.collect.ImmutableMap;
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
import com.ruoyi.business.domain.GwFactorySalesLedger;
import com.ruoyi.business.service.IGwFactorySalesLedgerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 工厂销售收入台账Controller
 *
 * @author hongru
 * @date 2025-02-15
 */
@Api(tags = "工厂销售收入台账")
@RestController
@RequestMapping("/business/factory_sales_ledger")
public class GwFactorySalesLedgerController extends BaseController {
    @Resource
    private IGwFactorySalesLedgerService gwFactorySalesLedgerService;

    @ApiOperation("查询工厂销售收入台账列表")
    @PreAuthorize("@ss.hasPermi('business:factory_sales_ledger:list')")
    @GetMapping("/list")
    public TableDataInfo list(GwFactorySalesLedger gwFactorySalesLedger) {
        startPage();
        List<GwFactorySalesLedger> list = gwFactorySalesLedgerService.selectGwFactorySalesLedgerList(gwFactorySalesLedger);
        return getDataTable(list, ImmutableMap.of(
                "salesCount", Optional.ofNullable(gwFactorySalesLedgerService.sumSalesCount(gwFactorySalesLedger)).orElse(0.0),
                "salesAmount", Optional.ofNullable(gwFactorySalesLedgerService.sumSalesAmount(gwFactorySalesLedger)).orElse(0.0),
                "receiveAmount", Optional.ofNullable(gwFactorySalesLedgerService.sumReceiveAmount(gwFactorySalesLedger)).orElse(0.0)
        ));
    }

    @ApiOperation("导出工厂销售收入台账列表")
    @PreAuthorize("@ss.hasPermi('business:factory_sales_ledger:export')")
    @Log(title = "工厂销售收入台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GwFactorySalesLedger gwFactorySalesLedger) {
        List<GwFactorySalesLedger> list = gwFactorySalesLedgerService.selectGwFactorySalesLedgerList(gwFactorySalesLedger);
        ExcelUtil<GwFactorySalesLedger> util = new ExcelUtil<GwFactorySalesLedger>(GwFactorySalesLedger.class);
        util.exportExcel(response, list, "工厂销售收入台账数据");
    }

    @ApiOperation("获取工厂销售收入台账详细信息")
    @PreAuthorize("@ss.hasPermi('business:factory_sales_ledger:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(gwFactorySalesLedgerService.selectGwFactorySalesLedgerById(id));
    }

    @ApiOperation("新增工厂销售收入台账")
    @PreAuthorize("@ss.hasPermi('business:factory_sales_ledger:add')")
    @Log(title = "工厂销售收入台账", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GwFactorySalesLedger gwFactorySalesLedger) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwFactorySalesLedger.setCreateBy(username);
        gwFactorySalesLedger.setCreateTime(nowDate);
        gwFactorySalesLedger.setUpdateBy(username);
        gwFactorySalesLedger.setUpdateTime(nowDate);
        return toAjax(gwFactorySalesLedgerService.insertGwFactorySalesLedger(gwFactorySalesLedger));
    }

    @ApiOperation("批量新增工厂销售收入台账")
    @PreAuthorize("@ss.hasPermi('business:factory_sales_ledger:add')")
    @Log(title = "工厂销售收入台账", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<GwFactorySalesLedger> gwFactorySalesLedgerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwFactorySalesLedgerList).forEach(gwFactorySalesLedger -> {
            gwFactorySalesLedger.setCreateBy(username);
            gwFactorySalesLedger.setCreateTime(nowDate);
            gwFactorySalesLedger.setUpdateBy(username);
            gwFactorySalesLedger.setUpdateTime(nowDate);
        });
        return toAjax(gwFactorySalesLedgerService.insertGwFactorySalesLedgerBatch(gwFactorySalesLedgerList));
    }

    @ApiOperation("修改工厂销售收入台账")
    @PreAuthorize("@ss.hasPermi('business:factory_sales_ledger:edit')")
    @Log(title = "工厂销售收入台账", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GwFactorySalesLedger gwFactorySalesLedger) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwFactorySalesLedger.setUpdateBy(username);
        gwFactorySalesLedger.setUpdateTime(nowDate);
        return toAjax(gwFactorySalesLedgerService.updateGwFactorySalesLedger(gwFactorySalesLedger));
    }

    @ApiOperation("批量修改工厂销售收入台账")
    @PreAuthorize("@ss.hasPermi('business:factory_sales_ledger:edit')")
    @Log(title = "工厂销售收入台账", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<GwFactorySalesLedger> gwFactorySalesLedgerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwFactorySalesLedgerList).forEach(gwFactorySalesLedger -> {
            gwFactorySalesLedger.setUpdateBy(username);
            gwFactorySalesLedger.setUpdateTime(nowDate);
        });
        return toAjax(gwFactorySalesLedgerService.updateGwFactorySalesLedgerBatch(gwFactorySalesLedgerList));
    }

    @ApiOperation("删除工厂销售收入台账")
    @PreAuthorize("@ss.hasPermi('business:factory_sales_ledger:remove')")
    @Log(title = "工厂销售收入台账", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(gwFactorySalesLedgerService.deleteGwFactorySalesLedgerByIds(ids));
    }
}
