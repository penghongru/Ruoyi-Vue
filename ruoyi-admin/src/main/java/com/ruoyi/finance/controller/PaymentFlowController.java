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
import com.ruoyi.finance.domain.PaymentFlow;
import com.ruoyi.finance.service.IPaymentFlowService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收付流水Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "收付流水")
@RestController
@RequestMapping("/finance/payment_flow")
public class PaymentFlowController extends BaseController {
    @Resource
    private IPaymentFlowService paymentFlowService;

    @ApiOperation("查询收付流水列表")
    @PreAuthorize("@ss.hasPermi('finance:payment_flow:list')")
    @GetMapping("/list")
    public TableDataInfo list(PaymentFlow paymentFlow) {
        startPage();
        List<PaymentFlow> list = paymentFlowService.selectPaymentFlowList(paymentFlow);
        return getDataTable(list);
    }

    @ApiOperation("导出收付流水列表")
    @PreAuthorize("@ss.hasPermi('finance:payment_flow:export')")
    @Log(title = "收付流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PaymentFlow paymentFlow) {
        List<PaymentFlow> list = paymentFlowService.selectPaymentFlowList(paymentFlow);
        ExcelUtil<PaymentFlow> util = new ExcelUtil<PaymentFlow>(PaymentFlow.class);
        util.exportExcel(response, list, "收付流水数据");
    }

    @ApiOperation("获取收付流水详细信息")
    @PreAuthorize("@ss.hasPermi('finance:payment_flow:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(paymentFlowService.selectPaymentFlowById(id));
    }

    @ApiOperation("新增收付流水")
    @PreAuthorize("@ss.hasPermi('finance:payment_flow:add')")
    @Log(title = "收付流水", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PaymentFlow paymentFlow) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        paymentFlow.setCreateBy(username);
        paymentFlow.setCreateTime(nowDate);
        paymentFlow.setUpdateBy(username);
        paymentFlow.setUpdateTime(nowDate);
        return toAjax(paymentFlowService.insertPaymentFlow(paymentFlow));
    }

    @ApiOperation("批量新增收付流水")
    @PreAuthorize("@ss.hasPermi('finance:payment_flow:add')")
    @Log(title = "收付流水", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PaymentFlow> paymentFlowList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(paymentFlowList).forEach(paymentFlow -> {
            paymentFlow.setCreateBy(username);
            paymentFlow.setCreateTime(nowDate);
            paymentFlow.setUpdateBy(username);
            paymentFlow.setUpdateTime(nowDate);
        });
        return toAjax(paymentFlowService.insertPaymentFlowBatch(paymentFlowList));
    }

    @ApiOperation("修改收付流水")
    @PreAuthorize("@ss.hasPermi('finance:payment_flow:edit')")
    @Log(title = "收付流水", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PaymentFlow paymentFlow) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        paymentFlow.setUpdateBy(username);
        paymentFlow.setUpdateTime(nowDate);
        return toAjax(paymentFlowService.updatePaymentFlow(paymentFlow));
    }

    @ApiOperation("批量修改收付流水")
    @PreAuthorize("@ss.hasPermi('finance:payment_flow:edit')")
    @Log(title = "收付流水", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PaymentFlow> paymentFlowList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(paymentFlowList).forEach(paymentFlow -> {
            paymentFlow.setUpdateBy(username);
            paymentFlow.setUpdateTime(nowDate);
        });
        return toAjax(paymentFlowService.updatePaymentFlowBatch(paymentFlowList));
    }

    @ApiOperation("删除收付流水")
    @PreAuthorize("@ss.hasPermi('finance:payment_flow:remove')")
    @Log(title = "收付流水", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(paymentFlowService.deletePaymentFlowByIds(ids));
    }
}
