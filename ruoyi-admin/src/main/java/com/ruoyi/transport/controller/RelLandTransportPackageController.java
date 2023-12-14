package com.ruoyi.transport.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.transport.domain.RelLandTransportPackage;
import com.ruoyi.transport.service.IRelLandTransportPackageService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 关系-陆路运输-集装箱Controller
 * 
 * @author hongru
 * @date 2023-12-14
 */
@RestController
@RequestMapping("/transport/rel_land_transport_package")
public class RelLandTransportPackageController extends BaseController {
    @Resource
    private IRelLandTransportPackageService relLandTransportPackageService;

    /**
     * 查询关系-陆路运输-集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_land_transport_package:list')")
    @GetMapping("/list")
    public TableDataInfo list(RelLandTransportPackage relLandTransportPackage) {
        startPage();
        List<RelLandTransportPackage> list = relLandTransportPackageService.selectRelLandTransportPackageList(relLandTransportPackage);
        return getDataTable(list);
    }

    /**
     * 导出关系-陆路运输-集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_land_transport_package:export')")
    @Log(title = "关系-陆路运输-集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RelLandTransportPackage relLandTransportPackage) {
        List<RelLandTransportPackage> list = relLandTransportPackageService.selectRelLandTransportPackageList(relLandTransportPackage);
        ExcelUtil<RelLandTransportPackage> util = new ExcelUtil<RelLandTransportPackage>(RelLandTransportPackage.class);
        util.exportExcel(response, list, "关系-陆路运输-集装箱数据");
    }

    /**
     * 获取关系-陆路运输-集装箱详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_land_transport_package:query')")
    @GetMapping(value = "/{shipPackageId}")
    public AjaxResult getInfo(@PathVariable("shipPackageId") Long shipPackageId) {
        return success(relLandTransportPackageService.selectRelLandTransportPackageByShipPackageId(shipPackageId));
    }

    /**
     * 新增关系-陆路运输-集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_land_transport_package:add')")
    @Log(title = "关系-陆路运输-集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RelLandTransportPackage relLandTransportPackage) {
        return AjaxResult.success(relLandTransportPackageService.insertRelLandTransportPackage(relLandTransportPackage));
    }

    /**
     * 修改关系-陆路运输-集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_land_transport_package:edit')")
    @Log(title = "关系-陆路运输-集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RelLandTransportPackage relLandTransportPackage) {
        return AjaxResult.success(relLandTransportPackageService.updateRelLandTransportPackage(relLandTransportPackage));
    }

    /**
     * 删除关系-陆路运输-集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_land_transport_package:remove')")
    @Log(title = "关系-陆路运输-集装箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{shipPackageIds}")
    public AjaxResult remove(@PathVariable Long[] shipPackageIds) {
        return toAjax(relLandTransportPackageService.deleteRelLandTransportPackageByShipPackageIds(shipPackageIds));
    }
}
