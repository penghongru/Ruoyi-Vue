package com.ruoyi.business.basic.controller;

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
import com.ruoyi.business.basic.domain.BsEngineerAfterSale;
import com.ruoyi.business.basic.service.IBsEngineerAfterSaleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 售后工程师Controller
 * 
 * @author hongru
 * @date 2025-02-14
 */
@Api(tags = "售后工程师")
@RestController
@RequestMapping("/business/after_sale")
public class BsEngineerAfterSaleController extends BaseController {
    @Resource
    private IBsEngineerAfterSaleService bsEngineerAfterSaleService;

    @ApiOperation("查询售后工程师列表")
    @PreAuthorize("@ss.hasPermi('business:after_sale:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsEngineerAfterSale bsEngineerAfterSale) {
        startPage();
        List<BsEngineerAfterSale> list = bsEngineerAfterSaleService.selectBsEngineerAfterSaleList(bsEngineerAfterSale);
        return getDataTable(list);
    }

    @ApiOperation("导出售后工程师列表")
    @PreAuthorize("@ss.hasPermi('business:after_sale:export')")
    @Log(title = "售后工程师", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsEngineerAfterSale bsEngineerAfterSale) {
        List<BsEngineerAfterSale> list = bsEngineerAfterSaleService.selectBsEngineerAfterSaleList(bsEngineerAfterSale);
        ExcelUtil<BsEngineerAfterSale> util = new ExcelUtil<BsEngineerAfterSale>(BsEngineerAfterSale.class);
        util.exportExcel(response, list, "售后工程师数据");
    }

    @ApiOperation("获取售后工程师详细信息")
    @PreAuthorize("@ss.hasPermi('business:after_sale:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsEngineerAfterSaleService.selectBsEngineerAfterSaleById(id));
    }

    @ApiOperation("新增售后工程师")
    @PreAuthorize("@ss.hasPermi('business:after_sale:add')")
    @Log(title = "售后工程师", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsEngineerAfterSale bsEngineerAfterSale) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsEngineerAfterSale.setCreateBy(username);
        bsEngineerAfterSale.setCreateTime(nowDate);
        bsEngineerAfterSale.setUpdateBy(username);
        bsEngineerAfterSale.setUpdateTime(nowDate);
        return toAjax(bsEngineerAfterSaleService.insertBsEngineerAfterSale(bsEngineerAfterSale));
    }

    @ApiOperation("批量新增售后工程师")
    @PreAuthorize("@ss.hasPermi('business:after_sale:add')")
    @Log(title = "售后工程师", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsEngineerAfterSale> bsEngineerAfterSaleList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsEngineerAfterSaleList).forEach(bsEngineerAfterSale -> {
            bsEngineerAfterSale.setCreateBy(username);
            bsEngineerAfterSale.setCreateTime(nowDate);
            bsEngineerAfterSale.setUpdateBy(username);
            bsEngineerAfterSale.setUpdateTime(nowDate);
        });
        return toAjax(bsEngineerAfterSaleService.insertBsEngineerAfterSaleBatch(bsEngineerAfterSaleList));
    }

    @ApiOperation("修改售后工程师")
    @PreAuthorize("@ss.hasPermi('business:after_sale:edit')")
    @Log(title = "售后工程师", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsEngineerAfterSale bsEngineerAfterSale) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsEngineerAfterSale.setUpdateBy(username);
        bsEngineerAfterSale.setUpdateTime(nowDate);
        return toAjax(bsEngineerAfterSaleService.updateBsEngineerAfterSale(bsEngineerAfterSale));
    }

    @ApiOperation("批量修改售后工程师")
    @PreAuthorize("@ss.hasPermi('business:after_sale:edit')")
    @Log(title = "售后工程师", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsEngineerAfterSale> bsEngineerAfterSaleList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsEngineerAfterSaleList).forEach(bsEngineerAfterSale -> {
            bsEngineerAfterSale.setUpdateBy(username);
            bsEngineerAfterSale.setUpdateTime(nowDate);
        });
        return toAjax(bsEngineerAfterSaleService.updateBsEngineerAfterSaleBatch(bsEngineerAfterSaleList));
    }

    @ApiOperation("删除售后工程师")
    @PreAuthorize("@ss.hasPermi('business:after_sale:remove')")
    @Log(title = "售后工程师", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsEngineerAfterSaleService.deleteBsEngineerAfterSaleByIds(ids));
    }
}
