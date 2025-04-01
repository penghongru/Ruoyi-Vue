package com.ruoyi.order.controller;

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
import com.ruoyi.order.domain.CustomQuotation;
import com.ruoyi.order.domain.wrapper.CustomQuotationWrapper;
import com.ruoyi.order.service.ICustomQuotationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 定制核价单明细Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "定制核价单明细")
@RestController
@RequestMapping("/order/custom_quotation")
public class CustomQuotationController extends BaseController {
    @Resource
    private ICustomQuotationService customQuotationService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(customQuotationService.checkCodeUnique(code));
    }

    @ApiOperation("查询定制核价单明细列表")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:list')")
    @GetMapping("/list")
    public TableDataInfo list(CustomQuotation customQuotation) {
        startPage();
        List<CustomQuotation> list = customQuotationService.selectCustomQuotationList(customQuotation);
        return getDataTable(list);
    }

    @ApiOperation("查询定制核价单明细列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(CustomQuotation customQuotation) {
        startPage();
        List<CustomQuotation> list = customQuotationService.selectCustomQuotationList(customQuotation);
        return getDataTableWrapper(list, customQuotationService::wrapper);
    }

    @ApiOperation("导出定制核价单明细列表")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:export')")
    @Log(title = "定制核价单明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CustomQuotation customQuotation) {
        List<CustomQuotation> list = customQuotationService.selectCustomQuotationList(customQuotation);
        ExcelUtil<CustomQuotation> util = new ExcelUtil<CustomQuotation>(CustomQuotation.class);
        util.exportExcel(response, list, "定制核价单明细数据");
    }

    @ApiOperation("获取定制核价单明细详细信息")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customQuotationService.selectCustomQuotationById(id));
    }

    @ApiOperation("新增定制核价单明细")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:add')")
    @Log(title = "定制核价单明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomQuotationWrapper customQuotation) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customQuotation.setCreateBy(username);
        customQuotation.setCreateTime(nowDate);
        customQuotation.setUpdateBy(username);
        customQuotation.setUpdateTime(nowDate);
        return toAjax(customQuotationService.insertCustomQuotation(customQuotation));
    }

    @ApiOperation("批量新增定制核价单明细")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:add')")
    @Log(title = "定制核价单明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CustomQuotationWrapper> customQuotationList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customQuotationList).forEach(customQuotation -> {
            customQuotation.setCreateBy(username);
            customQuotation.setCreateTime(nowDate);
            customQuotation.setUpdateBy(username);
            customQuotation.setUpdateTime(nowDate);
        });
        return toAjax(customQuotationService.insertCustomQuotationBatch(customQuotationList));
    }

    @ApiOperation("修改定制核价单明细")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:edit')")
    @Log(title = "定制核价单明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomQuotationWrapper customQuotation) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customQuotation.setUpdateBy(username);
        customQuotation.setUpdateTime(nowDate);
        return toAjax(customQuotationService.updateCustomQuotation(customQuotation));
    }

    @ApiOperation("修改定制核价单明细,不包含子表")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:edit')")
    @Log(title = "定制核价单明细", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody CustomQuotationWrapper customQuotation) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customQuotation.setUpdateBy(username);
        customQuotation.setUpdateTime(nowDate);
        return toAjax(customQuotationService.updateCustomQuotationOrigin(customQuotation));
    }

    @ApiOperation("批量修改定制核价单明细")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:edit')")
    @Log(title = "定制核价单明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CustomQuotationWrapper> customQuotationList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customQuotationList).forEach(customQuotation -> {
            customQuotation.setUpdateBy(username);
            customQuotation.setUpdateTime(nowDate);
        });
        return toAjax(customQuotationService.updateCustomQuotationBatch(customQuotationList));
    }

    @ApiOperation("删除定制核价单明细 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:remove')")
    @Log(title = "定制核价单明细 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customQuotationService.deleteCustomQuotationByIds(ids));
    }

    @ApiOperation("删除定制核价单明细 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation:remove')")
    @Log(title = "定制核价单明细 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(customQuotationService.deleteCustomQuotationByIdsReal(ids));
    }
}
