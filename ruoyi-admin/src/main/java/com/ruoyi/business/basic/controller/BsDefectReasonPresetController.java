package com.ruoyi.business.basic.controller;

import com.ruoyi.business.basic.service.IBsDefectReasonPresetService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * FQC不良原因预设项配置Controller
 *
 * @author ruoyi
 * @date 2025-11-04
 */
@Api(tags = "FQC不良原因预设项配置")
@RestController
@RequestMapping("/basic/defect_reason_preset")
public class BsDefectReasonPresetController extends BaseController {
    @Resource
    private IBsDefectReasonPresetService bsDefectReasonPresetService;

    /**
     * 获取当前租户的预设项列表
     */
    @ApiOperation("获取当前租户的预设项列表")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:query')")
    @GetMapping("/current")
    public AjaxResult getCurrentTenantPresetItems() {
        List<String> presetItems = bsDefectReasonPresetService.getCurrentTenantPresetItems();
        return success(presetItems);
    }

    /**
     * 保存或更新当前租户的预设项配置
     */
    @ApiOperation("保存或更新当前租户的预设项配置")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:edit')")
    @Log(title = "FQC不良原因预设项配置", businessType = BusinessType.UPDATE)
    @PostMapping("/current")
    public AjaxResult saveOrUpdateCurrentTenantPreset(@RequestBody List<String> presetItems) {
        // 验证预设项不能为空
        if (presetItems == null || presetItems.isEmpty()) {
            return error("预设项不能为空");
        }
        
        // 验证每个预设项不能为空字符串
        for (String item : presetItems) {
            if (item == null || item.trim().isEmpty()) {
                return error("预设项内容不能为空");
            }
        }
        
        int result = bsDefectReasonPresetService.saveOrUpdateCurrentTenantPreset(presetItems);
        return toAjax(result);
    }
}

