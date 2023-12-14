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
import com.ruoyi.transport.domain.LandTransport;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 陆路运输Controller
 * 
 * @author hongru
 * @date 2023-12-14
 */
@RestController
@RequestMapping("/transport/land_transport")
public class LandTransportController extends BaseController {
    @Resource
    private ILandTransportService landTransportService;

    /**
     * 查询陆路运输列表
     */
    @PreAuthorize("@ss.hasPermi('transport:land_transport:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandTransport landTransport) {
        startPage();
        List<LandTransport> list = landTransportService.selectLandTransportList(landTransport);
        return getDataTableWrapper(list,v->landTransportService.wrapper(v));
    }

    /**
     * 导出陆路运输列表
     */
    @PreAuthorize("@ss.hasPermi('transport:land_transport:export')")
    @Log(title = "陆路运输", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandTransport landTransport) {
        List<LandTransport> list = landTransportService.selectLandTransportList(landTransport);
        ExcelUtil<LandTransport> util = new ExcelUtil<LandTransport>(LandTransport.class);
        util.exportExcel(response, list, "陆路运输数据");
    }

    /**
     * 获取陆路运输详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:land_transport:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(landTransportService.wrapper(landTransportService.selectLandTransportById(id)));
    }

    /**
     * 新增陆路运输
     */
    @PreAuthorize("@ss.hasPermi('transport:land_transport:add')")
    @Log(title = "陆路运输", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandTransport landTransport) {
        return AjaxResult.success(landTransportService.insertLandTransport(landTransport));
    }

    /**
     * 修改陆路运输
     */
    @PreAuthorize("@ss.hasPermi('transport:land_transport:edit')")
    @Log(title = "陆路运输", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandTransport landTransport) {
        return AjaxResult.success(landTransportService.updateLandTransport(landTransport));
    }

    /**
     * 删除陆路运输
     */
    @PreAuthorize("@ss.hasPermi('transport:land_transport:remove')")
    @Log(title = "陆路运输", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(landTransportService.deleteLandTransportByIds(ids));
    }
}
