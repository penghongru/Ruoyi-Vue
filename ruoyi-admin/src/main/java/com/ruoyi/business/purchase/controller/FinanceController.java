package com.ruoyi.business.purchase.controller;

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
import com.ruoyi.business.purchase.domain.Finance;
import com.ruoyi.business.purchase.service.IFinanceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 融资公司Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "融资公司")
@RestController
@RequestMapping("/business/finance")
public class FinanceController extends BaseController {
    @Resource
    private IFinanceService financeService;

    @ApiOperation("查询融资公司列表")
    @PreAuthorize("@ss.hasPermi('business:finance:list')")
    @GetMapping("/list")
    public TableDataInfo list(Finance finance) {
        startPage();
        List<Finance> list = financeService.selectFinanceList(finance);
        return getDataTable(list);
    }

    @ApiOperation("导出融资公司列表")
    @PreAuthorize("@ss.hasPermi('business:finance:export')")
    @Log(title = "融资公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Finance finance) {
        List<Finance> list = financeService.selectFinanceList(finance);
        ExcelUtil<Finance> util = new ExcelUtil<Finance>(Finance.class);
        util.exportExcel(response, list, "融资公司数据");
    }

    @ApiOperation("获取融资公司详细信息")
    @PreAuthorize("@ss.hasPermi('business:finance:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(financeService.selectFinanceById(id));
    }

    @ApiOperation("新增融资公司")
    @PreAuthorize("@ss.hasPermi('business:finance:add')")
    @Log(title = "融资公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Finance finance) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        finance.setCreateBy(username);
        finance.setCreateTime(nowDate);
        finance.setUpdateBy(username);
        finance.setUpdateTime(nowDate);
        return toAjax(financeService.insertFinance(finance));
    }

    @ApiOperation("批量新增融资公司")
    @PreAuthorize("@ss.hasPermi('business:finance:add')")
    @Log(title = "融资公司", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Finance> financeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(financeList).forEach(finance -> {
            finance.setCreateBy(username);
            finance.setCreateTime(nowDate);
            finance.setUpdateBy(username);
            finance.setUpdateTime(nowDate);
        });
        return toAjax(financeService.insertFinanceBatch(financeList));
    }

    @ApiOperation("修改融资公司")
    @PreAuthorize("@ss.hasPermi('business:finance:edit')")
    @Log(title = "融资公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Finance finance) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        finance.setUpdateBy(username);
        finance.setUpdateTime(nowDate);
        return toAjax(financeService.updateFinance(finance));
    }

    @ApiOperation("批量修改融资公司")
    @PreAuthorize("@ss.hasPermi('business:finance:edit')")
    @Log(title = "融资公司", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Finance> financeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(financeList).forEach(finance -> {
            finance.setUpdateBy(username);
            finance.setUpdateTime(nowDate);
        });
        return toAjax(financeService.updateFinanceBatch(financeList));
    }

    @ApiOperation("删除融资公司")
    @PreAuthorize("@ss.hasPermi('business:finance:remove')")
    @Log(title = "融资公司", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(financeService.deleteFinanceByIds(ids));
    }
}
