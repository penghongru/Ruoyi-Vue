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
import com.ruoyi.transport.domain.RelPackagePortPound;
import com.ruoyi.transport.service.IRelPackagePortPoundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 关系-集装箱-港口过磅Controller
 * 
 * @author hongru
 * @date 2023-12-13
 */
@RestController
@RequestMapping("/transport/rel_package_port_pound")
public class RelPackagePortPoundController extends BaseController {
    @Resource
    private IRelPackagePortPoundService relPackagePortPoundService;

    /**
     * 查询关系-集装箱-港口过磅列表
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_package_port_pound:list')")
    @GetMapping("/list")
    public TableDataInfo list(RelPackagePortPound relPackagePortPound) {
        startPage();
        List<RelPackagePortPound> list = relPackagePortPoundService.selectRelPackagePortPoundList(relPackagePortPound);
        return getDataTable(list);
    }

    /**
     * 导出关系-集装箱-港口过磅列表
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_package_port_pound:export')")
    @Log(title = "关系-集装箱-港口过磅", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RelPackagePortPound relPackagePortPound) {
        List<RelPackagePortPound> list = relPackagePortPoundService.selectRelPackagePortPoundList(relPackagePortPound);
        ExcelUtil<RelPackagePortPound> util = new ExcelUtil<RelPackagePortPound>(RelPackagePortPound.class);
        util.exportExcel(response, list, "关系-集装箱-港口过磅数据");
    }

    /**
     * 获取关系-集装箱-港口过磅详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_package_port_pound:query')")
    @GetMapping(value = "/{packageId}")
    public AjaxResult getInfo(@PathVariable("packageId") Long packageId) {
        return success(relPackagePortPoundService.selectRelPackagePortPoundByPackageId(packageId));
    }

    /**
     * 新增关系-集装箱-港口过磅
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_package_port_pound:add')")
    @Log(title = "关系-集装箱-港口过磅", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RelPackagePortPound relPackagePortPound) {
        return AjaxResult.success(relPackagePortPoundService.insertRelPackagePortPound(relPackagePortPound));
    }

    /**
     * 修改关系-集装箱-港口过磅
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_package_port_pound:edit')")
    @Log(title = "关系-集装箱-港口过磅", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RelPackagePortPound relPackagePortPound) {
        return AjaxResult.success(relPackagePortPoundService.updateRelPackagePortPound(relPackagePortPound));
    }

    /**
     * 删除关系-集装箱-港口过磅
     */
    @PreAuthorize("@ss.hasPermi('transport:rel_package_port_pound:remove')")
    @Log(title = "关系-集装箱-港口过磅", businessType = BusinessType.DELETE)
	@DeleteMapping("/{packageIds}")
    public AjaxResult remove(@PathVariable Long[] packageIds) {
        return toAjax(relPackagePortPoundService.deleteRelPackagePortPoundByPackageIds(packageIds));
    }
}
