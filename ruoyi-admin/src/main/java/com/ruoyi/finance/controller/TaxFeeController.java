package com.ruoyi.finance.controller;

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
import com.ruoyi.finance.domain.TaxFee;
import com.ruoyi.finance.service.ITaxFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 税费Controller
 * 
 * @author hongru
 * @date 2025-03-06
 */
@Api(tags = "税费")
@RestController
@RequestMapping("/finance/tax_fee")
public class TaxFeeController extends BaseController {
    @Resource
    private ITaxFeeService taxFeeService;

    @ApiOperation("查询税费列表")
    @PreAuthorize("@ss.hasPermi('finance:tax_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(TaxFee taxFee) {
        startPage();
        List<TaxFee> list = taxFeeService.selectTaxFeeList(taxFee);
        return getDataTable(list);
    }

    @ApiOperation("导出税费列表")
    @PreAuthorize("@ss.hasPermi('finance:tax_fee:export')")
    @Log(title = "税费", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TaxFee taxFee) {
        List<TaxFee> list = taxFeeService.selectTaxFeeList(taxFee);
        ExcelUtil<TaxFee> util = new ExcelUtil<TaxFee>(TaxFee.class);
        util.exportExcel(response, list, "税费数据");
    }

    @ApiOperation("获取税费详细信息")
    @PreAuthorize("@ss.hasPermi('finance:tax_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(taxFeeService.selectTaxFeeById(id));
    }

    @ApiOperation("新增税费")
    @PreAuthorize("@ss.hasPermi('finance:tax_fee:add')")
    @Log(title = "税费", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TaxFee taxFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        taxFee.setCreateBy(username);
        taxFee.setCreateTime(nowDate);
        taxFee.setUpdateBy(username);
        taxFee.setUpdateTime(nowDate);
        return toAjax(taxFeeService.insertTaxFee(taxFee));
    }

    @ApiOperation("批量新增税费")
    @PreAuthorize("@ss.hasPermi('finance:tax_fee:add')")
    @Log(title = "税费", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<TaxFee> taxFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(taxFeeList).forEach(taxFee -> {
            taxFee.setCreateBy(username);
            taxFee.setCreateTime(nowDate);
            taxFee.setUpdateBy(username);
            taxFee.setUpdateTime(nowDate);
        });
        return toAjax(taxFeeService.insertTaxFeeBatch(taxFeeList));
    }

    @ApiOperation("修改税费")
    @PreAuthorize("@ss.hasPermi('finance:tax_fee:edit')")
    @Log(title = "税费", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TaxFee taxFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        taxFee.setUpdateBy(username);
        taxFee.setUpdateTime(nowDate);
        return toAjax(taxFeeService.updateTaxFee(taxFee));
    }

    @ApiOperation("批量修改税费")
    @PreAuthorize("@ss.hasPermi('finance:tax_fee:edit')")
    @Log(title = "税费", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<TaxFee> taxFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(taxFeeList).forEach(taxFee -> {
            taxFee.setUpdateBy(username);
            taxFee.setUpdateTime(nowDate);
        });
        return toAjax(taxFeeService.updateTaxFeeBatch(taxFeeList));
    }

    @ApiOperation("删除税费")
    @PreAuthorize("@ss.hasPermi('finance:tax_fee:remove')")
    @Log(title = "税费", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(taxFeeService.deleteTaxFeeByIds(ids));
    }
}
