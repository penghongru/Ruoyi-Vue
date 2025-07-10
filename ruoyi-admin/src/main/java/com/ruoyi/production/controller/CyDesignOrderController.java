package com.ruoyi.production.controller;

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
import com.ruoyi.production.domain.CyDesignOrder;
import com.ruoyi.production.service.ICyDesignOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 设计单Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-10
 */
@Api(tags = "设计单")
@RestController
@RequestMapping("/production/design_order")
public class CyDesignOrderController extends BaseController {
    @Resource
    private ICyDesignOrderService cyDesignOrderService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('production:design_order:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(cyDesignOrderService.checkCodeUnique(code));
    }

    @ApiOperation("查询设计单列表")
    @PreAuthorize("@ss.hasPermi('production:design_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(CyDesignOrder cyDesignOrder) {
        startPage();
        List<CyDesignOrder> list = cyDesignOrderService.selectCyDesignOrderList(cyDesignOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出设计单列表")
    @PreAuthorize("@ss.hasPermi('production:design_order:export')")
    @Log(title = "设计单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CyDesignOrder cyDesignOrder) {
        List<CyDesignOrder> list = cyDesignOrderService.selectCyDesignOrderList(cyDesignOrder);
        ExcelUtil<CyDesignOrder> util = new ExcelUtil<CyDesignOrder>(CyDesignOrder.class);
        util.exportExcel(response, list, "设计单数据");
    }

    @ApiOperation("获取设计单详细信息")
    @PreAuthorize("@ss.hasPermi('production:design_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(cyDesignOrderService.selectCyDesignOrderById(id));
    }

    @ApiOperation("新增设计单")
    @PreAuthorize("@ss.hasPermi('production:design_order:add')")
    @Log(title = "设计单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CyDesignOrder cyDesignOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        cyDesignOrder.setCreateBy(username);
        cyDesignOrder.setCreateTime(nowDate);
        cyDesignOrder.setUpdateBy(username);
        cyDesignOrder.setUpdateTime(nowDate);
        return toAjax(cyDesignOrderService.insertCyDesignOrder(cyDesignOrder));
    }

    @ApiOperation("批量新增设计单")
    @PreAuthorize("@ss.hasPermi('production:design_order:add')")
    @Log(title = "设计单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CyDesignOrder> cyDesignOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(cyDesignOrderList).forEach(cyDesignOrder -> {
            cyDesignOrder.setCreateBy(username);
            cyDesignOrder.setCreateTime(nowDate);
            cyDesignOrder.setUpdateBy(username);
            cyDesignOrder.setUpdateTime(nowDate);
        });
        return toAjax(cyDesignOrderService.insertCyDesignOrderBatch(cyDesignOrderList));
    }

    @ApiOperation("修改设计单")
    @PreAuthorize("@ss.hasPermi('production:design_order:edit')")
    @Log(title = "设计单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CyDesignOrder cyDesignOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        cyDesignOrder.setUpdateBy(username);
        cyDesignOrder.setUpdateTime(nowDate);
        return toAjax(cyDesignOrderService.updateCyDesignOrder(cyDesignOrder));
    }

    @ApiOperation("修改设计单,不包含子表")
    @PreAuthorize("@ss.hasPermi('production:design_order:edit')")
    @Log(title = "设计单", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody CyDesignOrder cyDesignOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        cyDesignOrder.setUpdateBy(username);
        cyDesignOrder.setUpdateTime(nowDate);
        return toAjax(cyDesignOrderService.updateCyDesignOrderOrigin(cyDesignOrder));
    }

    @ApiOperation("批量修改设计单")
    @PreAuthorize("@ss.hasPermi('production:design_order:edit')")
    @Log(title = "设计单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CyDesignOrder> cyDesignOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(cyDesignOrderList).forEach(cyDesignOrder -> {
            cyDesignOrder.setUpdateBy(username);
            cyDesignOrder.setUpdateTime(nowDate);
        });
        return toAjax(cyDesignOrderService.updateCyDesignOrderBatch(cyDesignOrderList));
    }

    @ApiOperation("删除设计单 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('production:design_order:remove')")
    @Log(title = "设计单 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(cyDesignOrderService.deleteCyDesignOrderByIds(ids));
    }

    @ApiOperation("删除设计单 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('production:design_order:remove')")
    @Log(title = "设计单 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(cyDesignOrderService.deleteCyDesignOrderByIdsReal(ids));
    }

    @ApiOperation("从定制核价单创建设计单")
    @PreAuthorize("@ss.hasPermi('production:design_order:create_from_quotation')")
    @Log(title = "下发设计", businessType = BusinessType.INSERT)
    @PostMapping("/createFromQuotation/{quotationId}")
    public AjaxResult createFromQuotation(@PathVariable Long quotationId) {
        String businessUser = getUsername();
        return toAjax(cyDesignOrderService.createDesignOrderFromQuotation(quotationId, businessUser));
    }

    @ApiOperation("从设计单创建生产单")
    @PreAuthorize("@ss.hasPermi('production:design_order:create_production_order')")
    @Log(title = "下发生产", businessType = BusinessType.INSERT)
    @PostMapping("/createProductionOrder/{designOrderId}")
    public AjaxResult createProductionOrder(@PathVariable Long designOrderId) {
        String operator = getUsername();
        return toAjax(cyDesignOrderService.createProductionOrderFromDesign(designOrderId, operator));
    }
}
