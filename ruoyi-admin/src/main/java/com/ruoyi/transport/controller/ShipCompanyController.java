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
import com.ruoyi.transport.domain.ShipCompany;
import com.ruoyi.transport.service.IShipCompanyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 海运公司Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "海运公司")
@RestController
@RequestMapping("/transport/ship_company")
public class ShipCompanyController extends BaseController {
    @Resource
    private IShipCompanyService shipCompanyService;

    @ApiOperation("查询海运公司列表")
    @PreAuthorize("@ss.hasPermi('transport:ship_company:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipCompany shipCompany) {
        startPage();
        List<ShipCompany> list = shipCompanyService.selectShipCompanyList(shipCompany);
        return getDataTable(list);
    }

    @ApiOperation("导出海运公司列表")
    @PreAuthorize("@ss.hasPermi('transport:ship_company:export')")
    @Log(title = "海运公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipCompany shipCompany) {
        List<ShipCompany> list = shipCompanyService.selectShipCompanyList(shipCompany);
        ExcelUtil<ShipCompany> util = new ExcelUtil<ShipCompany>(ShipCompany.class);
        util.exportExcel(response, list, "海运公司数据");
    }

    @ApiOperation("获取海运公司详细信息")
    @PreAuthorize("@ss.hasPermi('transport:ship_company:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipCompanyService.selectShipCompanyById(id));
    }

    @ApiOperation("新增海运公司")
    @PreAuthorize("@ss.hasPermi('transport:ship_company:add')")
    @Log(title = "海运公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipCompany shipCompany) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shipCompany.setCreateBy(username);
        shipCompany.setCreateTime(nowDate);
        shipCompany.setUpdateBy(username);
        shipCompany.setUpdateTime(nowDate);
        return toAjax(shipCompanyService.insertShipCompany(shipCompany));
    }

    @ApiOperation("批量新增海运公司")
    @PreAuthorize("@ss.hasPermi('transport:ship_company:add')")
    @Log(title = "海运公司", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ShipCompany> shipCompanyList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shipCompanyList).forEach(shipCompany -> {
            shipCompany.setCreateBy(username);
            shipCompany.setCreateTime(nowDate);
            shipCompany.setUpdateBy(username);
            shipCompany.setUpdateTime(nowDate);
        });
        return toAjax(shipCompanyService.insertShipCompanyBatch(shipCompanyList));
    }

    @ApiOperation("修改海运公司")
    @PreAuthorize("@ss.hasPermi('transport:ship_company:edit')")
    @Log(title = "海运公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipCompany shipCompany) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shipCompany.setUpdateBy(username);
        shipCompany.setUpdateTime(nowDate);
        return toAjax(shipCompanyService.updateShipCompany(shipCompany));
    }

    @ApiOperation("批量修改海运公司")
    @PreAuthorize("@ss.hasPermi('transport:ship_company:edit')")
    @Log(title = "海运公司", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ShipCompany> shipCompanyList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shipCompanyList).forEach(shipCompany -> {
            shipCompany.setUpdateBy(username);
            shipCompany.setUpdateTime(nowDate);
        });
        return toAjax(shipCompanyService.updateShipCompanyBatch(shipCompanyList));
    }

    @ApiOperation("删除海运公司")
    @PreAuthorize("@ss.hasPermi('transport:ship_company:remove')")
    @Log(title = "海运公司", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipCompanyService.deleteShipCompanyByIds(ids));
    }
}
