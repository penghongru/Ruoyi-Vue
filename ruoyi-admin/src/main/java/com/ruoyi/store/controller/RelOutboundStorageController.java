package com.ruoyi.store.controller;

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
import com.ruoyi.store.domain.RelOutboundStorage;
import com.ruoyi.store.service.IRelOutboundStorageService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出入关系库Controller
 * 
 * @author hongru
 * @date 2023-12-19
 */
@RestController
@RequestMapping("/store/rel_outbound_storage")
public class RelOutboundStorageController extends BaseController {
    @Resource
    private IRelOutboundStorageService relOutboundStorageService;

    /**
     * 查询出入关系库列表
     */
    @PreAuthorize("@ss.hasPermi('store:rel_outbound_storage:list')")
    @GetMapping("/list")
    public TableDataInfo list(RelOutboundStorage relOutboundStorage) {
        startPage();
        List<RelOutboundStorage> list = relOutboundStorageService.selectRelOutboundStorageList(relOutboundStorage);
        return getDataTable(list);
    }

    /**
     * 导出出入关系库列表
     */
    @PreAuthorize("@ss.hasPermi('store:rel_outbound_storage:export')")
    @Log(title = "出入关系库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RelOutboundStorage relOutboundStorage) {
        List<RelOutboundStorage> list = relOutboundStorageService.selectRelOutboundStorageList(relOutboundStorage);
        ExcelUtil<RelOutboundStorage> util = new ExcelUtil<RelOutboundStorage>(RelOutboundStorage.class);
        util.exportExcel(response, list, "出入关系库数据");
    }

    /**
     * 获取出入关系库详细信息
     */
    @PreAuthorize("@ss.hasPermi('store:rel_outbound_storage:query')")
    @GetMapping(value = "/{storageId}")
    public AjaxResult getInfo(@PathVariable("storageId") Long storageId) {
        return success(relOutboundStorageService.selectRelOutboundStorageByStorageId(storageId));
    }

    /**
     * 新增出入关系库
     */
    @PreAuthorize("@ss.hasPermi('store:rel_outbound_storage:add')")
    @Log(title = "出入关系库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RelOutboundStorage relOutboundStorage) {
        return AjaxResult.success(relOutboundStorageService.insertRelOutboundStorage(relOutboundStorage));
    }

    /**
     * 修改出入关系库
     */
    @PreAuthorize("@ss.hasPermi('store:rel_outbound_storage:edit')")
    @Log(title = "出入关系库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RelOutboundStorage relOutboundStorage) {
        return AjaxResult.success(relOutboundStorageService.updateRelOutboundStorage(relOutboundStorage));
    }

    /**
     * 删除出入关系库
     */
    @PreAuthorize("@ss.hasPermi('store:rel_outbound_storage:remove')")
    @Log(title = "出入关系库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{storageIds}")
    public AjaxResult remove(@PathVariable Long[] storageIds) {
        return toAjax(relOutboundStorageService.deleteRelOutboundStorageByStorageIds(storageIds));
    }
}
