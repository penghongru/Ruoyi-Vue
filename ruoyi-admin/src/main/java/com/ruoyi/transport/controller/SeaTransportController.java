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
import com.ruoyi.transport.domain.SeaTransport;
import com.ruoyi.transport.service.ISeaTransportService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 海运Controller
 * 
 * @author hongru
 * @date 2023-12-21
 */
@RestController
@RequestMapping("/transport/sea_transport")
public class SeaTransportController extends BaseController {
    @Resource
    private ISeaTransportService seaTransportService;

    /**
     * 查询海运列表
     */
    @PreAuthorize("@ss.hasPermi('transport:sea_transport:list')")
    @GetMapping("/list")
    public TableDataInfo list(SeaTransport seaTransport) {
        startPage();
        List<SeaTransport> list = seaTransportService.selectSeaTransportList(seaTransport);
        return getDataTableWrapper(list,v->seaTransportService.wrapper(v));
    }

    /**
     * 导出海运列表
     */
    @PreAuthorize("@ss.hasPermi('transport:sea_transport:export')")
    @Log(title = "海运", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SeaTransport seaTransport) {
        List<SeaTransport> list = seaTransportService.selectSeaTransportList(seaTransport);
        ExcelUtil<SeaTransport> util = new ExcelUtil<SeaTransport>(SeaTransport.class);
        util.exportExcel(response, list, "海运数据");
    }

    /**
     * 获取海运详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:sea_transport:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(seaTransportService.wrapper(seaTransportService.selectSeaTransportById(id)));
    }

    /**
     * 新增海运
     */
    @PreAuthorize("@ss.hasPermi('transport:sea_transport:add')")
    @Log(title = "海运", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SeaTransport seaTransport) {
        return AjaxResult.success(seaTransportService.insertSeaTransport(seaTransport));
    }

    /**
     * 修改海运
     */
    @PreAuthorize("@ss.hasPermi('transport:sea_transport:edit')")
    @Log(title = "海运", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SeaTransport seaTransport) {
        return AjaxResult.success(seaTransportService.updateSeaTransport(seaTransport));
    }

    /**
     * 删除海运
     */
    @PreAuthorize("@ss.hasPermi('transport:sea_transport:remove')")
    @Log(title = "海运", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(seaTransportService.deleteSeaTransportByIds(ids));
    }
}
