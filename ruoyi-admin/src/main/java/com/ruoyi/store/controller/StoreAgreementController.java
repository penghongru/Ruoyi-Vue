package com.ruoyi.store.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.store.domain.StoreAgreement;
import com.ruoyi.store.service.IStoreAgreementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 仓储协议Controller
 * 
 * @author hongru
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/store/store_agreement")
public class StoreAgreementController extends BaseController {
    @Resource
    private IStoreAgreementService storeAgreementService;

    /**
     * 查询仓储协议列表
     */
    @PreAuthorize("@ss.hasPermi('store:store_agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(StoreAgreement storeAgreement) {
        startPage();
        List<StoreAgreement> list = storeAgreementService.selectStoreAgreementList(storeAgreement);
        return getDataTableWrapper(list,v -> storeAgreementService.wrapper(v));
    }

    /**
     * 导出仓储协议列表
     */
    @PreAuthorize("@ss.hasPermi('store:store_agreement:export')")
    @Log(title = "仓储协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StoreAgreement storeAgreement) {
        List<StoreAgreement> list = storeAgreementService.selectStoreAgreementList(storeAgreement);
        ExcelUtil<StoreAgreement> util = new ExcelUtil<StoreAgreement>(StoreAgreement.class);
        util.exportExcel(response, list, "仓储协议数据");
    }

    /**
     * 获取仓储协议详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:store_agreement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storeAgreementService.wrapper(storeAgreementService.selectStoreAgreementById(id)));
    }

    /**
     * 新增仓储协议
     */
    @PreAuthorize("@ss.hasPermi('store:store_agreement:add')")
    @Log(title = "仓储协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StoreAgreement storeAgreement) {
        return AjaxResult.success(storeAgreementService.insertStoreAgreement(storeAgreement));
    }

    /**
     * 修改仓储协议
     */
    @PreAuthorize("@ss.hasPermi('store:store_agreement:edit')")
    @Log(title = "仓储协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StoreAgreement storeAgreement) {
        return AjaxResult.success(storeAgreementService.updateStoreAgreement(storeAgreement));
    }

    /**
     * 删除仓储协议
     */
    @PreAuthorize("@ss.hasPermi('store:store_agreement:remove')")
    @Log(title = "仓储协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storeAgreementService.deleteStoreAgreementByIds(ids));
    }
}
