package com.ruoyi.basic.controller;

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
import com.ruoyi.basic.domain.TransportFleet;
import com.ruoyi.basic.service.ITransportFleetService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 运输车队Controller
 * 
 * @author hongru
 * @date 2023-11-30
 */
@RestController
@RequestMapping("/basic/transport_fleet")
public class TransportFleetController extends BaseController {
    @Resource
    private ITransportFleetService transportFleetService;

    /**
     * 查询运输车队列表
     */
    @PreAuthorize("@ss.hasPermi('basic:transport_fleet:list')")
    @GetMapping("/list")
    public TableDataInfo list(TransportFleet transportFleet) {
        startPage();
        List<TransportFleet> list = transportFleetService.selectTransportFleetList(transportFleet);
        return getDataTable(list);
    }

    /**
     * 导出运输车队列表
     */
    @PreAuthorize("@ss.hasPermi('basic:transport_fleet:export')")
    @Log(title = "运输车队", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TransportFleet transportFleet) {
        List<TransportFleet> list = transportFleetService.selectTransportFleetList(transportFleet);
        ExcelUtil<TransportFleet> util = new ExcelUtil<TransportFleet>(TransportFleet.class);
        util.exportExcel(response, list, "运输车队数据");
    }

    /**
     * 获取运输车队详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:transport_fleet:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(transportFleetService.selectTransportFleetById(id));
    }

    /**
     * 新增运输车队
     */
    @PreAuthorize("@ss.hasPermi('basic:transport_fleet:add')")
    @Log(title = "运输车队", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TransportFleet transportFleet) {
        return toAjax(transportFleetService.insertTransportFleet(transportFleet));
    }

    /**
     * 修改运输车队
     */
    @PreAuthorize("@ss.hasPermi('basic:transport_fleet:edit')")
    @Log(title = "运输车队", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TransportFleet transportFleet) {
        return toAjax(transportFleetService.updateTransportFleet(transportFleet));
    }

    /**
     * 删除运输车队
     */
    @PreAuthorize("@ss.hasPermi('basic:transport_fleet:remove')")
    @Log(title = "运输车队", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(transportFleetService.deleteTransportFleetByIds(ids));
    }
}
