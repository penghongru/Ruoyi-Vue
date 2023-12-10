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
import com.ruoyi.transport.domain.TransportPanel;
import com.ruoyi.transport.service.ITransportPanelService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 运输面板Controller
 * 
 * @author hongru
 * @date 2023-12-10
 */
@RestController
@RequestMapping("/transport/panel")
public class TransportPanelController extends BaseController {
    @Resource
    private ITransportPanelService transportPanelService;

    /**
     * 查询运输面板列表
     */
    @PreAuthorize("@ss.hasPermi('transport:panel:list')")
    @GetMapping("/list")
    public TableDataInfo list(TransportPanel transportPanel) {
        startPage();
        List<TransportPanel> list = transportPanelService.selectTransportPanelList(transportPanel);
        return getDataTableWrapper(list,v->transportPanelService.wrapper(v));
    }

    /**
     * 导出运输面板列表
     */
    @PreAuthorize("@ss.hasPermi('transport:panel:export')")
    @Log(title = "运输面板", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TransportPanel transportPanel) {
        List<TransportPanel> list = transportPanelService.selectTransportPanelList(transportPanel);
        ExcelUtil<TransportPanel> util = new ExcelUtil<TransportPanel>(TransportPanel.class);
        util.exportExcel(response, list, "运输面板数据");
    }

    /**
     * 获取运输面板详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:panel:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(transportPanelService.wrapper(transportPanelService.selectTransportPanelById(id)));
    }

    /**
     * 新增运输面板
     */
    @PreAuthorize("@ss.hasPermi('transport:panel:add')")
    @Log(title = "运输面板", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TransportPanel transportPanel) {
        return AjaxResult.success(transportPanelService.insertTransportPanel(transportPanel));
    }

    /**
     * 修改运输面板
     */
    @PreAuthorize("@ss.hasPermi('transport:panel:edit')")
    @Log(title = "运输面板", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TransportPanel transportPanel) {
        return AjaxResult.success(transportPanelService.updateTransportPanel(transportPanel));
    }

    /**
     * 删除运输面板
     */
    @PreAuthorize("@ss.hasPermi('transport:panel:remove')")
    @Log(title = "运输面板", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(transportPanelService.deleteTransportPanelByIds(ids));
    }
}
