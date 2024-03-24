package com.ruoyi.business.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.service.IFinanceAgreementService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 融资协议Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "融资协议")
@RestController
@RequestMapping("/business/finance_agreement")
public class FinanceAgreementController extends BaseController {
    @Resource
    private IFinanceAgreementService financeAgreementService;

    @ApiOperation("获取融资协议费用模版")
    @GetMapping("/feeInfo/template")
    public AjaxResult getFeeInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateConfig.financeAgreementTemplate(), new TypeReference<List<Map>>() {
        }));
    }

    @ApiOperation("查询融资协议列表")
    @PreAuthorize("@ss.hasPermi('business:finance_agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(FinanceAgreement financeAgreement) {
        startPage();
        List<FinanceAgreement> list = financeAgreementService.selectFinanceAgreementList(financeAgreement);
        return getDataTable(list);
    }

    @ApiOperation("导出融资协议列表")
    @PreAuthorize("@ss.hasPermi('business:finance_agreement:export')")
    @Log(title = "融资协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FinanceAgreement financeAgreement) {
        List<FinanceAgreement> list = financeAgreementService.selectFinanceAgreementList(financeAgreement);
        ExcelUtil<FinanceAgreement> util = new ExcelUtil<>(FinanceAgreement.class);
        util.exportExcel(response, list, "融资协议数据");
    }

    @ApiOperation("获取融资协议详细信息")
    @PreAuthorize("@ss.hasPermi('business:finance_agreement:query')")
    @GetMapping(value = "/{financeAgreementId}")
    public AjaxResult getInfo(@PathVariable("financeAgreementId") Long financeAgreementId) {
        return success(financeAgreementService.selectFinanceAgreementByFinanceAgreementId(financeAgreementId));
    }

    @ApiOperation("新增融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_agreement:add')")
    @Log(title = "融资协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FinanceAgreement financeAgreement) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        financeAgreement.setCreateBy(username);
        financeAgreement.setCreateTime(nowDate);
        financeAgreement.setUpdateBy(username);
        financeAgreement.setUpdateTime(nowDate);
        return toAjax(financeAgreementService.insertFinanceAgreement(financeAgreement));
    }

    @ApiOperation("批量新增融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_agreement:add')")
    @Log(title = "融资协议", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<FinanceAgreement> financeAgreementList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(financeAgreementList).forEach(financeAgreement -> {
            financeAgreement.setCreateBy(username);
            financeAgreement.setCreateTime(nowDate);
            financeAgreement.setUpdateBy(username);
            financeAgreement.setUpdateTime(nowDate);
        });
        return toAjax(financeAgreementService.insertFinanceAgreementBatch(financeAgreementList));
    }

    @ApiOperation("修改融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_agreement:edit')")
    @Log(title = "融资协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FinanceAgreement financeAgreement) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        financeAgreement.setUpdateBy(username);
        financeAgreement.setUpdateTime(nowDate);
        return toAjax(financeAgreementService.updateFinanceAgreement(financeAgreement));
    }

    @ApiOperation("批量修改融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_agreement:edit')")
    @Log(title = "融资协议", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<FinanceAgreement> financeAgreementList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(financeAgreementList).forEach(financeAgreement -> {
            financeAgreement.setUpdateBy(username);
            financeAgreement.setUpdateTime(nowDate);
        });
        return toAjax(financeAgreementService.updateFinanceAgreementBatch(financeAgreementList));
    }

    @ApiOperation("删除融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_agreement:remove')")
    @Log(title = "融资协议", businessType = BusinessType.DELETE)
    @DeleteMapping("/{financeAgreementIds}")
    public AjaxResult remove(@PathVariable Long[] financeAgreementIds) {
        return toAjax(financeAgreementService.deleteFinanceAgreementByFinanceAgreementIds(financeAgreementIds));
    }
}
