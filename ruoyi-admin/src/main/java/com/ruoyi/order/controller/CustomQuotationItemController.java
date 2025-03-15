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
import com.ruoyi.order.domain.CustomQuotationItem;
import com.ruoyi.order.domain.wrapper.CustomQuotationItemWrapper;
import com.ruoyi.order.service.ICustomQuotationItemService;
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
@RequestMapping("/order/custom_quotation_item")
public class CustomQuotationItemController extends BaseController {
    @Resource
    private ICustomQuotationItemService customQuotationItemService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(customQuotationItemService.checkCodeUnique(code));
    }

    @ApiOperation("查询定制核价单明细列表")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:list')")
    @GetMapping("/list")
    public TableDataInfo list(CustomQuotationItem customQuotationItem) {
        startPage();
        List<CustomQuotationItem> list = customQuotationItemService.selectCustomQuotationItemList(customQuotationItem);
        return getDataTable(list);
    }

    @ApiOperation("查询定制核价单明细列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(CustomQuotationItem customQuotationItem) {
        startPage();
        List<CustomQuotationItem> list = customQuotationItemService.selectCustomQuotationItemList(customQuotationItem);
        return getDataTableWrapper(list, customQuotationItemService::wrapper);
    }

    @ApiOperation("导出定制核价单明细列表")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:export')")
    @Log(title = "定制核价单明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CustomQuotationItem customQuotationItem) {
        List<CustomQuotationItem> list = customQuotationItemService.selectCustomQuotationItemList(customQuotationItem);
        ExcelUtil<CustomQuotationItem> util = new ExcelUtil<CustomQuotationItem>(CustomQuotationItem.class);
        util.exportExcel(response, list, "定制核价单明细数据");
    }

    @ApiOperation("获取定制核价单明细详细信息")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customQuotationItemService.selectCustomQuotationItemById(id));
    }

    @ApiOperation("新增定制核价单明细")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:add')")
    @Log(title = "定制核价单明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomQuotationItemWrapper customQuotationItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customQuotationItem.setCreateBy(username);
        customQuotationItem.setCreateTime(nowDate);
        customQuotationItem.setUpdateBy(username);
        customQuotationItem.setUpdateTime(nowDate);
        return toAjax(customQuotationItemService.insertCustomQuotationItem(customQuotationItem));
    }

    @ApiOperation("批量新增定制核价单明细")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:add')")
    @Log(title = "定制核价单明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CustomQuotationItemWrapper> customQuotationItemList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customQuotationItemList).forEach(customQuotationItem -> {
            customQuotationItem.setCreateBy(username);
            customQuotationItem.setCreateTime(nowDate);
            customQuotationItem.setUpdateBy(username);
            customQuotationItem.setUpdateTime(nowDate);
        });
        return toAjax(customQuotationItemService.insertCustomQuotationItemBatch(customQuotationItemList));
    }

    @ApiOperation("修改定制核价单明细")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:edit')")
    @Log(title = "定制核价单明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomQuotationItemWrapper customQuotationItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customQuotationItem.setUpdateBy(username);
        customQuotationItem.setUpdateTime(nowDate);
        return toAjax(customQuotationItemService.updateCustomQuotationItem(customQuotationItem));
    }

    @ApiOperation("修改定制核价单明细,不包含子表")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:edit')")
    @Log(title = "定制核价单明细", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody CustomQuotationItemWrapper customQuotationItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customQuotationItem.setUpdateBy(username);
        customQuotationItem.setUpdateTime(nowDate);
        return toAjax(customQuotationItemService.updateCustomQuotationItemOrigin(customQuotationItem));
    }

    @ApiOperation("批量修改定制核价单明细")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:edit')")
    @Log(title = "定制核价单明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CustomQuotationItemWrapper> customQuotationItemList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customQuotationItemList).forEach(customQuotationItem -> {
            customQuotationItem.setUpdateBy(username);
            customQuotationItem.setUpdateTime(nowDate);
        });
        return toAjax(customQuotationItemService.updateCustomQuotationItemBatch(customQuotationItemList));
    }

    @ApiOperation("删除定制核价单明细 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:remove')")
    @Log(title = "定制核价单明细 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customQuotationItemService.deleteCustomQuotationItemByIds(ids));
    }

    @ApiOperation("删除定制核价单明细 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('order:custom_quotation_item:remove')")
    @Log(title = "定制核价单明细 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(customQuotationItemService.deleteCustomQuotationItemByIdsReal(ids));
    }
}
