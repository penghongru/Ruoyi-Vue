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
import com.ruoyi.shipping.domain.ShippingManagementDetail;
import com.ruoyi.shipping.domain.wrapper.ShippingManagementDetailWrapper;
import com.ruoyi.shipping.service.IShippingManagementDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出货管理明细Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "出货管理明细")
@RestController
@RequestMapping("/shipping/shipping_management_detail")
public class ShippingManagementDetailController extends BaseController {
    @Resource
    private IShippingManagementDetailService shippingManagementDetailService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(shippingManagementDetailService.checkCodeUnique(code));
    }

    @ApiOperation("查询出货管理明细列表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShippingManagementDetail shippingManagementDetail) {
        startPage();
        List<ShippingManagementDetail> list = shippingManagementDetailService.selectShippingManagementDetailList(shippingManagementDetail);
        return getDataTable(list);
    }

    @ApiOperation("查询出货管理明细列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ShippingManagementDetail shippingManagementDetail) {
        startPage();
        List<ShippingManagementDetail> list = shippingManagementDetailService.selectShippingManagementDetailList(shippingManagementDetail);
        return getDataTableWrapper(list, shippingManagementDetailService::wrapper);
    }

    @ApiOperation("导出出货管理明细列表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:export')")
    @Log(title = "出货管理明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShippingManagementDetail shippingManagementDetail) {
        List<ShippingManagementDetail> list = shippingManagementDetailService.selectShippingManagementDetailList(shippingManagementDetail);
        ExcelUtil<ShippingManagementDetail> util = new ExcelUtil<ShippingManagementDetail>(ShippingManagementDetail.class);
        util.exportExcel(response, list, "出货管理明细数据");
    }

    @ApiOperation("获取出货管理明细详细信息")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shippingManagementDetailService.selectShippingManagementDetailById(id));
    }

    @ApiOperation("新增出货管理明细")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:add')")
    @Log(title = "出货管理明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShippingManagementDetailWrapper shippingManagementDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingManagementDetail.setCreateBy(username);
        shippingManagementDetail.setCreateTime(nowDate);
        shippingManagementDetail.setUpdateBy(username);
        shippingManagementDetail.setUpdateTime(nowDate);
        return toAjax(shippingManagementDetailService.insertShippingManagementDetail(shippingManagementDetail));
    }

    @ApiOperation("批量新增出货管理明细")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:add')")
    @Log(title = "出货管理明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ShippingManagementDetailWrapper> shippingManagementDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shippingManagementDetailList).forEach(shippingManagementDetail -> {
            shippingManagementDetail.setCreateBy(username);
            shippingManagementDetail.setCreateTime(nowDate);
            shippingManagementDetail.setUpdateBy(username);
            shippingManagementDetail.setUpdateTime(nowDate);
        });
        return toAjax(shippingManagementDetailService.insertShippingManagementDetailBatch(shippingManagementDetailList));
    }

    @ApiOperation("修改出货管理明细")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:edit')")
    @Log(title = "出货管理明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShippingManagementDetailWrapper shippingManagementDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingManagementDetail.setUpdateBy(username);
        shippingManagementDetail.setUpdateTime(nowDate);
        return toAjax(shippingManagementDetailService.updateShippingManagementDetail(shippingManagementDetail));
    }

    @ApiOperation("修改出货管理明细,不包含子表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:edit')")
    @Log(title = "出货管理明细", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ShippingManagementDetailWrapper shippingManagementDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingManagementDetail.setUpdateBy(username);
        shippingManagementDetail.setUpdateTime(nowDate);
        return toAjax(shippingManagementDetailService.updateShippingManagementDetailOrigin(shippingManagementDetail));
    }

    @ApiOperation("批量修改出货管理明细")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:edit')")
    @Log(title = "出货管理明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ShippingManagementDetailWrapper> shippingManagementDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shippingManagementDetailList).forEach(shippingManagementDetail -> {
            shippingManagementDetail.setUpdateBy(username);
            shippingManagementDetail.setUpdateTime(nowDate);
        });
        return toAjax(shippingManagementDetailService.updateShippingManagementDetailBatch(shippingManagementDetailList));
    }

    @ApiOperation("删除出货管理明细 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:remove')")
    @Log(title = "出货管理明细 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shippingManagementDetailService.deleteShippingManagementDetailByIds(ids));
    }

    @ApiOperation("删除出货管理明细 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_management_detail:remove')")
    @Log(title = "出货管理明细 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(shippingManagementDetailService.deleteShippingManagementDetailByIdsReal(ids));
    }
}
