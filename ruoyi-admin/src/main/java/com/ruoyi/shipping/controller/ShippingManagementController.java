package com.ruoyi.shipping.controller;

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
import com.ruoyi.shipping.domain.ShippingManagement;
import com.ruoyi.shipping.domain.wrapper.ShippingManagementWrapper;
import com.ruoyi.shipping.service.IShippingManagementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出货管理Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "出货管理")
@RestController
@RequestMapping("/shipping/shipping_management")
public class ShippingManagementController extends BaseController {
    @Resource
    private IShippingManagementService shippingManagementService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(shippingManagementService.checkCodeUnique(code));
    }

    @ApiOperation("查询出货管理列表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShippingManagement shippingManagement) {
        startPage();
        List<ShippingManagement> list = shippingManagementService.selectShippingManagementList(shippingManagement);
        return getDataTable(list);
    }

    @ApiOperation("查询出货管理列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ShippingManagement shippingManagement) {
        startPage();
        List<ShippingManagement> list = shippingManagementService.selectShippingManagementList(shippingManagement);
        return getDataTableWrapper(list, shippingManagementService::wrapper);
    }

    @ApiOperation("导出出货管理列表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:export')")
    @Log(title = "出货管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShippingManagement shippingManagement) {
        List<ShippingManagement> list = shippingManagementService.selectShippingManagementList(shippingManagement);
        ExcelUtil<ShippingManagement> util = new ExcelUtil<ShippingManagement>(ShippingManagement.class);
        util.exportExcel(response, list, "出货管理数据");
    }

    @ApiOperation("获取出货管理详细信息")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shippingManagementService.selectShippingManagementById(id));
    }

    @ApiOperation("新增出货管理")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:add')")
    @Log(title = "出货管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShippingManagementWrapper shippingManagement) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingManagement.setCreateBy(username);
        shippingManagement.setCreateTime(nowDate);
        shippingManagement.setUpdateBy(username);
        shippingManagement.setUpdateTime(nowDate);
        return toAjax(shippingManagementService.insertShippingManagement(shippingManagement));
    }

    @ApiOperation("批量新增出货管理")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:add')")
    @Log(title = "出货管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ShippingManagementWrapper> shippingManagementList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shippingManagementList).forEach(shippingManagement -> {
            shippingManagement.setCreateBy(username);
            shippingManagement.setCreateTime(nowDate);
            shippingManagement.setUpdateBy(username);
            shippingManagement.setUpdateTime(nowDate);
        });
        return toAjax(shippingManagementService.insertShippingManagementBatch(shippingManagementList));
    }

    @ApiOperation("修改出货管理")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:edit')")
    @Log(title = "出货管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShippingManagementWrapper shippingManagement) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingManagement.setUpdateBy(username);
        shippingManagement.setUpdateTime(nowDate);
        return toAjax(shippingManagementService.updateShippingManagement(shippingManagement));
    }

    @ApiOperation("修改出货管理,不包含子表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:edit')")
    @Log(title = "出货管理", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ShippingManagementWrapper shippingManagement) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingManagement.setUpdateBy(username);
        shippingManagement.setUpdateTime(nowDate);
        return toAjax(shippingManagementService.updateShippingManagementOrigin(shippingManagement));
    }

    @ApiOperation("批量修改出货管理")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:edit')")
    @Log(title = "出货管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ShippingManagementWrapper> shippingManagementList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shippingManagementList).forEach(shippingManagement -> {
            shippingManagement.setUpdateBy(username);
            shippingManagement.setUpdateTime(nowDate);
        });
        return toAjax(shippingManagementService.updateShippingManagementBatch(shippingManagementList));
    }

    @ApiOperation("删除出货管理 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:remove')")
    @Log(title = "出货管理 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shippingManagementService.deleteShippingManagementByIds(ids));
    }

    @ApiOperation("删除出货管理 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management:remove')")
    @Log(title = "出货管理 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(shippingManagementService.deleteShippingManagementByIdsReal(ids));
    }
}
