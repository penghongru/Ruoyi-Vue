package com.ruoyi.transport.controller;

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
import com.ruoyi.transport.domain.ShipCompanyFee;
import com.ruoyi.transport.service.IShipCompanyFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 海运公司启运港固定费用Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "海运公司启运港固定费用")
@RestController
@RequestMapping("/transport/ship_company_fee")
public class ShipCompanyFeeController extends BaseController {
    @Resource
    private IShipCompanyFeeService shipCompanyFeeService;

    @ApiOperation("查询海运公司启运港固定费用列表")
    @PreAuthorize("@ss.hasPermi('transport:ship_company_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipCompanyFee shipCompanyFee) {
        startPage();
        List<ShipCompanyFee> list = shipCompanyFeeService.selectShipCompanyFeeList(shipCompanyFee);
        return getDataTable(list);
    }

    @ApiOperation("导出海运公司启运港固定费用列表")
    @PreAuthorize("@ss.hasPermi('transport:ship_company_fee:export')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipCompanyFee shipCompanyFee) {
        List<ShipCompanyFee> list = shipCompanyFeeService.selectShipCompanyFeeList(shipCompanyFee);
        ExcelUtil<ShipCompanyFee> util = new ExcelUtil<ShipCompanyFee>(ShipCompanyFee.class);
        util.exportExcel(response, list, "海运公司启运港固定费用数据");
    }

    @ApiOperation("获取海运公司启运港固定费用详细信息")
    @PreAuthorize("@ss.hasPermi('transport:ship_company_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipCompanyFeeService.selectShipCompanyFeeById(id));
    }

    @ApiOperation("新增海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('transport:ship_company_fee:add')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipCompanyFee shipCompanyFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shipCompanyFee.setCreateBy(username);
        shipCompanyFee.setCreateTime(nowDate);
        shipCompanyFee.setUpdateBy(username);
        shipCompanyFee.setUpdateTime(nowDate);
        return toAjax(shipCompanyFeeService.insertShipCompanyFee(shipCompanyFee));
    }

    @ApiOperation("批量新增海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('transport:ship_company_fee:add')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ShipCompanyFee> shipCompanyFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shipCompanyFeeList).forEach(shipCompanyFee -> {
            shipCompanyFee.setCreateBy(username);
            shipCompanyFee.setCreateTime(nowDate);
            shipCompanyFee.setUpdateBy(username);
            shipCompanyFee.setUpdateTime(nowDate);
        });
        return toAjax(shipCompanyFeeService.insertShipCompanyFeeBatch(shipCompanyFeeList));
    }

    @ApiOperation("修改海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('transport:ship_company_fee:edit')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipCompanyFee shipCompanyFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shipCompanyFee.setUpdateBy(username);
        shipCompanyFee.setUpdateTime(nowDate);
        return toAjax(shipCompanyFeeService.updateShipCompanyFee(shipCompanyFee));
    }

    @ApiOperation("批量修改海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('transport:ship_company_fee:edit')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ShipCompanyFee> shipCompanyFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shipCompanyFeeList).forEach(shipCompanyFee -> {
            shipCompanyFee.setUpdateBy(username);
            shipCompanyFee.setUpdateTime(nowDate);
        });
        return toAjax(shipCompanyFeeService.updateShipCompanyFeeBatch(shipCompanyFeeList));
    }

    @ApiOperation("删除海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('transport:ship_company_fee:remove')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipCompanyFeeService.deleteShipCompanyFeeByIds(ids));
    }
}
