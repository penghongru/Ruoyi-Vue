package com.ruoyi.business.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.StorageAgreement;
import com.ruoyi.business.service.IStorageAgreementService;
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
 * 仓储协议Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "仓储协议")
@RestController
@RequestMapping("/business/storage_agreement")
public class StorageAgreementController extends BaseController {
    @Resource
    private IStorageAgreementService storageAgreementService;

    @ApiOperation("获取仓储协议费用模版")
    @GetMapping("/feeInfo/template")
    public AjaxResult getFeeInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateConfig.storageAgreementTemplate(), new TypeReference<Map>() {
        }));
    }

    @ApiOperation("查询仓储协议列表")
    @PreAuthorize("@ss.hasPermi('business:storage_agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorageAgreement storageAgreement) {
        startPage();
        List<StorageAgreement> list = storageAgreementService.selectStorageAgreementList(storageAgreement);
        return getDataTable(list);
    }

    @ApiOperation("导出仓储协议列表")
    @PreAuthorize("@ss.hasPermi('business:storage_agreement:export')")
    @Log(title = "仓储协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorageAgreement storageAgreement) {
        List<StorageAgreement> list = storageAgreementService.selectStorageAgreementList(storageAgreement);
        ExcelUtil<StorageAgreement> util = new ExcelUtil<>(StorageAgreement.class);
        util.exportExcel(response, list, "仓储协议数据");
    }

    @ApiOperation("获取仓储协议详细信息")
    @PreAuthorize("@ss.hasPermi('business:storage_agreement:query')")
    @GetMapping(value = "/{storageAgreementId}")
    public AjaxResult getInfo(@PathVariable("storageAgreementId") Long storageAgreementId) {
        return success(storageAgreementService.selectStorageAgreementByStorageAgreementId(storageAgreementId));
    }

    @ApiOperation("新增仓储协议")
    @PreAuthorize("@ss.hasPermi('business:storage_agreement:add')")
    @Log(title = "仓储协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorageAgreement storageAgreement) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageAgreement.setCreateBy(username);
        storageAgreement.setCreateTime(nowDate);
        storageAgreement.setUpdateBy(username);
        storageAgreement.setUpdateTime(nowDate);
        return toAjax(storageAgreementService.insertStorageAgreement(storageAgreement));
    }

    @ApiOperation("批量新增仓储协议")
    @PreAuthorize("@ss.hasPermi('business:storage_agreement:add')")
    @Log(title = "仓储协议", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorageAgreement> storageAgreementList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageAgreementList).forEach(storageAgreement -> {
            storageAgreement.setCreateBy(username);
            storageAgreement.setCreateTime(nowDate);
            storageAgreement.setUpdateBy(username);
            storageAgreement.setUpdateTime(nowDate);
        });
        return toAjax(storageAgreementService.insertStorageAgreementBatch(storageAgreementList));
    }

    @ApiOperation("修改仓储协议")
    @PreAuthorize("@ss.hasPermi('business:storage_agreement:edit')")
    @Log(title = "仓储协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorageAgreement storageAgreement) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageAgreement.setUpdateBy(username);
        storageAgreement.setUpdateTime(nowDate);
        return toAjax(storageAgreementService.updateStorageAgreement(storageAgreement));
    }

    @ApiOperation("批量修改仓储协议")
    @PreAuthorize("@ss.hasPermi('business:storage_agreement:edit')")
    @Log(title = "仓储协议", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorageAgreement> storageAgreementList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageAgreementList).forEach(storageAgreement -> {
            storageAgreement.setUpdateBy(username);
            storageAgreement.setUpdateTime(nowDate);
        });
        return toAjax(storageAgreementService.updateStorageAgreementBatch(storageAgreementList));
    }

    @ApiOperation("删除仓储协议")
    @PreAuthorize("@ss.hasPermi('business:storage_agreement:remove')")
    @Log(title = "仓储协议", businessType = BusinessType.DELETE)
    @DeleteMapping("/{storageAgreementIds}")
    public AjaxResult remove(@PathVariable Long[] storageAgreementIds) {
        return toAjax(storageAgreementService.deleteStorageAgreementByStorageAgreementIds(storageAgreementIds));
    }
}
