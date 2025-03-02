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
import com.ruoyi.business.purchase.domain.FinanceContract;
import com.ruoyi.business.purchase.service.IFinanceContractService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 融资协议Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "融资协议")
@RestController
@RequestMapping("/business/finance_contract")
public class FinanceContractController extends BaseController {
    @Resource
    private IFinanceContractService financeContractService;

    @ApiOperation("查询融资协议列表")
    @PreAuthorize("@ss.hasPermi('business:finance_contract:list')")
    @GetMapping("/list")
    public TableDataInfo list(FinanceContract financeContract) {
        startPage();
        List<FinanceContract> list = financeContractService.selectFinanceContractList(financeContract);
        return getDataTable(list);
    }

    @ApiOperation("导出融资协议列表")
    @PreAuthorize("@ss.hasPermi('business:finance_contract:export')")
    @Log(title = "融资协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FinanceContract financeContract) {
        List<FinanceContract> list = financeContractService.selectFinanceContractList(financeContract);
        ExcelUtil<FinanceContract> util = new ExcelUtil<FinanceContract>(FinanceContract.class);
        util.exportExcel(response, list, "融资协议数据");
    }

    @ApiOperation("获取融资协议详细信息")
    @PreAuthorize("@ss.hasPermi('business:finance_contract:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(financeContractService.selectFinanceContractById(id));
    }

    @ApiOperation("新增融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_contract:add')")
    @Log(title = "融资协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FinanceContract financeContract) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        financeContract.setCreateBy(username);
        financeContract.setCreateTime(nowDate);
        financeContract.setUpdateBy(username);
        financeContract.setUpdateTime(nowDate);
        return toAjax(financeContractService.insertFinanceContract(financeContract));
    }

    @ApiOperation("批量新增融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_contract:add')")
    @Log(title = "融资协议", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<FinanceContract> financeContractList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(financeContractList).forEach(financeContract -> {
            financeContract.setCreateBy(username);
            financeContract.setCreateTime(nowDate);
            financeContract.setUpdateBy(username);
            financeContract.setUpdateTime(nowDate);
        });
        return toAjax(financeContractService.insertFinanceContractBatch(financeContractList));
    }

    @ApiOperation("修改融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_contract:edit')")
    @Log(title = "融资协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FinanceContract financeContract) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        financeContract.setUpdateBy(username);
        financeContract.setUpdateTime(nowDate);
        return toAjax(financeContractService.updateFinanceContract(financeContract));
    }

    @ApiOperation("批量修改融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_contract:edit')")
    @Log(title = "融资协议", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<FinanceContract> financeContractList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(financeContractList).forEach(financeContract -> {
            financeContract.setUpdateBy(username);
            financeContract.setUpdateTime(nowDate);
        });
        return toAjax(financeContractService.updateFinanceContractBatch(financeContractList));
    }

    @ApiOperation("删除融资协议")
    @PreAuthorize("@ss.hasPermi('business:finance_contract:remove')")
    @Log(title = "融资协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(financeContractService.deleteFinanceContractByIds(ids));
    }
}
