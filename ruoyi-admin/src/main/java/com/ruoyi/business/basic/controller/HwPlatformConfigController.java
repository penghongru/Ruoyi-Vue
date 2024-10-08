package com.ruoyi.business.basic.controller;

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
import com.ruoyi.business.basic.domain.HwPlatformConfig;
import com.ruoyi.business.basic.service.IHwPlatformConfigService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 平台配置Controller
 *
 * @author hongru
 * @date 2024-09-23
 */
@Api(tags = "平台配置")
@RestController
@RequestMapping("/basic/config")
public class HwPlatformConfigController extends BaseController {
    @Resource
    private IHwPlatformConfigService hwPlatformConfigService;

    @ApiOperation("查询平台配置列表")
    @PreAuthorize("@ss.hasPermi('basic:config:list')")
    @GetMapping("/list")
    public TableDataInfo list(HwPlatformConfig hwPlatformConfig) {
        startPage();
        List<HwPlatformConfig> list = hwPlatformConfigService.selectHwPlatformConfigList(hwPlatformConfig);
        return getDataTable(list);
    }

    @ApiOperation("导出平台配置列表")
    @PreAuthorize("@ss.hasPermi('basic:config:export')")
    @Log(title = "平台配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HwPlatformConfig hwPlatformConfig) {
        List<HwPlatformConfig> list = hwPlatformConfigService.selectHwPlatformConfigList(hwPlatformConfig);
        ExcelUtil<HwPlatformConfig> util = new ExcelUtil<HwPlatformConfig>(HwPlatformConfig.class);
        util.exportExcel(response, list, "平台配置数据");
    }

    @ApiOperation("获取平台配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:config:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(hwPlatformConfigService.selectHwPlatformConfigById(id));
    }

    @ApiOperation("设置选中平台为默认平台")
    @GetMapping(value = "/default/{id}")
    public AjaxResult selectPlatform(@PathVariable("id") Long id) {
        return AjaxResult.success(hwPlatformConfigService.selectDefaultPlatform(id));
    }


    @ApiOperation("新增平台配置")
    @PreAuthorize("@ss.hasPermi('basic:config:add')")
    @Log(title = "平台配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HwPlatformConfig hwPlatformConfig) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwPlatformConfig.setCreateBy(username);
        hwPlatformConfig.setCreateTime(nowDate);
        hwPlatformConfig.setUpdateBy(username);
        hwPlatformConfig.setUpdateTime(nowDate);
        return toAjax(hwPlatformConfigService.insertHwPlatformConfig(hwPlatformConfig));
    }

    @ApiOperation("批量新增平台配置")
    @PreAuthorize("@ss.hasPermi('basic:config:add')")
    @Log(title = "平台配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<HwPlatformConfig> hwPlatformConfigList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwPlatformConfigList).forEach(hwPlatformConfig -> {
            hwPlatformConfig.setCreateBy(username);
            hwPlatformConfig.setCreateTime(nowDate);
            hwPlatformConfig.setUpdateBy(username);
            hwPlatformConfig.setUpdateTime(nowDate);
        });
        return toAjax(hwPlatformConfigService.insertHwPlatformConfigBatch(hwPlatformConfigList));
    }

    @ApiOperation("修改平台配置")
    @PreAuthorize("@ss.hasPermi('basic:config:edit')")
    @Log(title = "平台配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HwPlatformConfig hwPlatformConfig) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwPlatformConfig.setUpdateBy(username);
        hwPlatformConfig.setUpdateTime(nowDate);
        return toAjax(hwPlatformConfigService.updateHwPlatformConfig(hwPlatformConfig));
    }

    @ApiOperation("批量修改平台配置")
    @PreAuthorize("@ss.hasPermi('basic:config:edit')")
    @Log(title = "平台配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<HwPlatformConfig> hwPlatformConfigList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwPlatformConfigList).forEach(hwPlatformConfig -> {
            hwPlatformConfig.setUpdateBy(username);
            hwPlatformConfig.setUpdateTime(nowDate);
        });
        return toAjax(hwPlatformConfigService.updateHwPlatformConfigBatch(hwPlatformConfigList));
    }

    @ApiOperation("删除平台配置")
    @PreAuthorize("@ss.hasPermi('basic:config:remove')")
    @Log(title = "平台配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(hwPlatformConfigService.deleteHwPlatformConfigByIds(ids));
    }
}
