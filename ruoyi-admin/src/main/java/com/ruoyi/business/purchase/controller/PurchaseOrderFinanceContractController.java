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
import com.ruoyi.business.purchase.domain.PurchaseOrderFinanceContract;
import com.ruoyi.business.purchase.service.IPurchaseOrderFinanceContractService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购订单融资协议Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "采购订单融资协议")
@RestController
@RequestMapping("/business/purchase_finance_contract")
public class PurchaseOrderFinanceContractController extends BaseController {
    @Resource
    private IPurchaseOrderFinanceContractService purchaseOrderFinanceContractService;

    @ApiOperation("查询采购订单融资协议列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_finance_contract:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrderFinanceContract purchaseOrderFinanceContract) {
        startPage();
        List<PurchaseOrderFinanceContract> list = purchaseOrderFinanceContractService.selectPurchaseOrderFinanceContractList(purchaseOrderFinanceContract);
        return getDataTable(list);
    }

    @ApiOperation("导出采购订单融资协议列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_finance_contract:export')")
    @Log(title = "采购订单融资协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrderFinanceContract purchaseOrderFinanceContract) {
        List<PurchaseOrderFinanceContract> list = purchaseOrderFinanceContractService.selectPurchaseOrderFinanceContractList(purchaseOrderFinanceContract);
        ExcelUtil<PurchaseOrderFinanceContract> util = new ExcelUtil<PurchaseOrderFinanceContract>(PurchaseOrderFinanceContract.class);
        util.exportExcel(response, list, "采购订单融资协议数据");
    }

    @ApiOperation("获取采购订单融资协议详细信息")
    @PreAuthorize("@ss.hasPermi('business:purchase_finance_contract:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseOrderFinanceContractService.selectPurchaseOrderFinanceContractById(id));
    }

    @ApiOperation("新增采购订单融资协议")
    @PreAuthorize("@ss.hasPermi('business:purchase_finance_contract:add')")
    @Log(title = "采购订单融资协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrderFinanceContract purchaseOrderFinanceContract) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrderFinanceContract.setCreateBy(username);
        purchaseOrderFinanceContract.setCreateTime(nowDate);
        purchaseOrderFinanceContract.setUpdateBy(username);
        purchaseOrderFinanceContract.setUpdateTime(nowDate);
        return toAjax(purchaseOrderFinanceContractService.insertPurchaseOrderFinanceContract(purchaseOrderFinanceContract));
    }

    @ApiOperation("批量新增采购订单融资协议")
    @PreAuthorize("@ss.hasPermi('business:purchase_finance_contract:add')")
    @Log(title = "采购订单融资协议", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseOrderFinanceContract> purchaseOrderFinanceContractList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderFinanceContractList).forEach(purchaseOrderFinanceContract -> {
            purchaseOrderFinanceContract.setCreateBy(username);
            purchaseOrderFinanceContract.setCreateTime(nowDate);
            purchaseOrderFinanceContract.setUpdateBy(username);
            purchaseOrderFinanceContract.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderFinanceContractService.insertPurchaseOrderFinanceContractBatch(purchaseOrderFinanceContractList));
    }

    @ApiOperation("修改采购订单融资协议")
    @PreAuthorize("@ss.hasPermi('business:purchase_finance_contract:edit')")
    @Log(title = "采购订单融资协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrderFinanceContract purchaseOrderFinanceContract) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrderFinanceContract.setUpdateBy(username);
        purchaseOrderFinanceContract.setUpdateTime(nowDate);
        return toAjax(purchaseOrderFinanceContractService.updatePurchaseOrderFinanceContract(purchaseOrderFinanceContract));
    }

    @ApiOperation("批量修改采购订单融资协议")
    @PreAuthorize("@ss.hasPermi('business:purchase_finance_contract:edit')")
    @Log(title = "采购订单融资协议", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseOrderFinanceContract> purchaseOrderFinanceContractList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderFinanceContractList).forEach(purchaseOrderFinanceContract -> {
            purchaseOrderFinanceContract.setUpdateBy(username);
            purchaseOrderFinanceContract.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderFinanceContractService.updatePurchaseOrderFinanceContractBatch(purchaseOrderFinanceContractList));
    }

    @ApiOperation("删除采购订单融资协议")
    @PreAuthorize("@ss.hasPermi('business:purchase_finance_contract:remove')")
    @Log(title = "采购订单融资协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseOrderFinanceContractService.deletePurchaseOrderFinanceContractByIds(ids));
    }
}
