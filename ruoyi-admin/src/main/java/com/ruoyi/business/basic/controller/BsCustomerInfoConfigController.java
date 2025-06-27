package com.ruoyi.business.basic.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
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
import com.ruoyi.business.basic.domain.BsCustomerInfoConfig;
import com.ruoyi.business.basic.service.IBsCustomerInfoConfigService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客户信息配置Controller
 * 
 * @author hongru
 * @date 2025-06-27
 */
@Api(tags = "客户信息配置")
@RestController
@RequestMapping("/basic/customer_info_config")
public class BsCustomerInfoConfigController extends BaseController {
    @Resource
    private IBsCustomerInfoConfigService bsCustomerInfoConfigService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询客户信息配置列表")
    @PreAuthorize("@ss.hasPermi('basic:customer_info_config:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsCustomerInfoConfig bsCustomerInfoConfig) {
        BelongUtil.belongSet(bsCustomerInfoConfig, belongUtil.getBelong());
        startPage();
        List<BsCustomerInfoConfig> list = bsCustomerInfoConfigService.selectBsCustomerInfoConfigList(bsCustomerInfoConfig);
        return getDataTable(list);
    }

    @ApiOperation("导出客户信息配置列表")
    @PreAuthorize("@ss.hasPermi('basic:customer_info_config:export')")
    @Log(title = "客户信息配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsCustomerInfoConfig bsCustomerInfoConfig) {
        List<BsCustomerInfoConfig> list = bsCustomerInfoConfigService.selectBsCustomerInfoConfigList(bsCustomerInfoConfig);
        ExcelUtil<BsCustomerInfoConfig> util = new ExcelUtil<BsCustomerInfoConfig>(BsCustomerInfoConfig.class);
        util.exportExcel(response, list, "客户信息配置数据");
    }

    @ApiOperation("获取客户信息配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:customer_info_config:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsCustomerInfoConfigService.selectBsCustomerInfoConfigById(id));
    }

    @ApiOperation("新增客户信息配置")
    @PreAuthorize("@ss.hasPermi('basic:customer_info_config:add')")
    @Log(title = "客户信息配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsCustomerInfoConfig bsCustomerInfoConfig) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsCustomerInfoConfig.setCreateBy(username);
        bsCustomerInfoConfig.setCreateTime(nowDate);
        bsCustomerInfoConfig.setUpdateBy(username);
        bsCustomerInfoConfig.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsCustomerInfoConfig, belongUtil.getBelong());
        return toAjax(bsCustomerInfoConfigService.insertBsCustomerInfoConfig(bsCustomerInfoConfig));
    }

    @ApiOperation("批量新增客户信息配置")
    @PreAuthorize("@ss.hasPermi('basic:customer_info_config:add')")
    @Log(title = "客户信息配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsCustomerInfoConfig> bsCustomerInfoConfigList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsCustomerInfoConfigList).forEach(bsCustomerInfoConfig -> {
            BelongUtil.belongSet(bsCustomerInfoConfig, belong);
            bsCustomerInfoConfig.setCreateBy(username);
            bsCustomerInfoConfig.setCreateTime(nowDate);
            bsCustomerInfoConfig.setUpdateBy(username);
            bsCustomerInfoConfig.setUpdateTime(nowDate);
        });
        return toAjax(bsCustomerInfoConfigService.insertBsCustomerInfoConfigBatch(bsCustomerInfoConfigList));
    }

    @ApiOperation("修改客户信息配置")
    @PreAuthorize("@ss.hasPermi('basic:customer_info_config:edit')")
    @Log(title = "客户信息配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsCustomerInfoConfig bsCustomerInfoConfig) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsCustomerInfoConfig.setUpdateBy(username);
        bsCustomerInfoConfig.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsCustomerInfoConfig, belongUtil.getBelong());
        return toAjax(bsCustomerInfoConfigService.updateBsCustomerInfoConfig(bsCustomerInfoConfig));
    }

    @ApiOperation("批量修改客户信息配置")
    @PreAuthorize("@ss.hasPermi('basic:customer_info_config:edit')")
    @Log(title = "客户信息配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsCustomerInfoConfig> bsCustomerInfoConfigList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsCustomerInfoConfigList).forEach(bsCustomerInfoConfig -> {
            BelongUtil.belongSet(bsCustomerInfoConfig, belong);
            bsCustomerInfoConfig.setUpdateBy(username);
            bsCustomerInfoConfig.setUpdateTime(nowDate);
        });
        return toAjax(bsCustomerInfoConfigService.updateBsCustomerInfoConfigBatch(bsCustomerInfoConfigList));
    }

    @ApiOperation("删除客户信息配置")
    @PreAuthorize("@ss.hasPermi('basic:customer_info_config:remove')")
    @Log(title = "客户信息配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsCustomerInfoConfigService.deleteBsCustomerInfoConfigByIds(ids));
    }
}
