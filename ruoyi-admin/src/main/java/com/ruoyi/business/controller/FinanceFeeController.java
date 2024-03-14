package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.FinanceFee;
import com.ruoyi.business.service.IFinanceFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 财务费用Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "财务费用")
@RestController
@RequestMapping("/business/finance_fee")
public class FinanceFeeController extends BaseController {
    @Resource
    private IFinanceFeeService financeFeeService;

    @ApiOperation("查询财务费用列表")
    @PreAuthorize("@ss.hasPermi('business:finance_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(FinanceFee financeFee) {
        startPage();
        List<FinanceFee> list = financeFeeService.selectFinanceFeeList(financeFee);
        return getDataTable(list);
    }

    @ApiOperation("导出财务费用列表")
    @PreAuthorize("@ss.hasPermi('business:finance_fee:export')")
    @Log(title = "财务费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FinanceFee financeFee) {
        List<FinanceFee> list = financeFeeService.selectFinanceFeeList(financeFee);
        ExcelUtil<FinanceFee> util = new ExcelUtil<FinanceFee>(FinanceFee.class);
        util.exportExcel(response, list, "财务费用数据");
    }

    @ApiOperation("获取财务费用详细信息")
    @PreAuthorize("@ss.hasPermi('business:finance_fee:query')")
    @GetMapping(value = "/{financeFeeId}")
    public AjaxResult getInfo(@PathVariable("financeFeeId") Long financeFeeId) {
        return success(financeFeeService.selectFinanceFeeByFinanceFeeId(financeFeeId));
    }

    @ApiOperation("新增财务费用")
    @PreAuthorize("@ss.hasPermi('business:finance_fee:add')")
    @Log(title = "财务费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FinanceFee financeFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        financeFee.setCreateBy(username);
        financeFee.setCreateTime(nowDate);
        financeFee.setUpdateBy(username);
        financeFee.setUpdateTime(nowDate);
        return toAjax(financeFeeService.insertFinanceFee(financeFee));
    }

    @ApiOperation("批量新增财务费用")
    @PreAuthorize("@ss.hasPermi('business:finance_fee:add')")
    @Log(title = "财务费用", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<FinanceFee> financeFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(financeFeeList).forEach(financeFee -> {
            financeFee.setCreateBy(username);
            financeFee.setCreateTime(nowDate);
            financeFee.setUpdateBy(username);
            financeFee.setUpdateTime(nowDate);
        });
        return toAjax(financeFeeService.insertFinanceFeeBatch(financeFeeList));
    }

    @ApiOperation("修改财务费用")
    @PreAuthorize("@ss.hasPermi('business:finance_fee:edit')")
    @Log(title = "财务费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FinanceFee financeFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        financeFee.setUpdateBy(username);
        financeFee.setUpdateTime(nowDate);
        return toAjax(financeFeeService.updateFinanceFee(financeFee));
    }

    @ApiOperation("批量修改财务费用")
    @PreAuthorize("@ss.hasPermi('business:finance_fee:edit')")
    @Log(title = "财务费用", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<FinanceFee> financeFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(financeFeeList).forEach(financeFee -> {
            financeFee.setUpdateBy(username);
            financeFee.setUpdateTime(nowDate);
        });
        return toAjax(financeFeeService.updateFinanceFeeBatch(financeFeeList));
    }

    @ApiOperation("删除财务费用")
    @PreAuthorize("@ss.hasPermi('business:finance_fee:remove')")
    @Log(title = "财务费用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{financeFeeIds}")
    public AjaxResult remove(@PathVariable Long[] financeFeeIds) {
        return toAjax(financeFeeService.deleteFinanceFeeByFinanceFeeIds(financeFeeIds));
    }
}
