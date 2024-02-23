package com.ruoyi.business.controller;

import com.ruoyi.business.domain.Entry;
import com.ruoyi.business.service.IEntryService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 入境信息Controller
 * 
 * @author hongru
 * @date 2024-01-05
 */
@RestController
@RequestMapping("/business/entry")
public class EntryController extends BaseController {
    @Resource
    private IEntryService entryService;

    /**
     * 查询入境信息列表
     */
    @PreAuthorize("@ss.hasPermi('business:entry:list')")
    @GetMapping("/list")
    public TableDataInfo list(Entry entry) {
        startPage();
        List<Entry> list = entryService.selectEntryList(entry);
        return getDataTable(list);
    }

    /**
     * 导出入境信息列表
     */
    @PreAuthorize("@ss.hasPermi('business:entry:export')")
    @Log(title = "入境信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Entry entry) {
        List<Entry> list = entryService.selectEntryList(entry).stream().map(Entry::convert).collect(Collectors.toList());
        ExcelUtil<Entry> util = new ExcelUtil<Entry>(Entry.class);
        util.exportExcel(response, list, "入境信息数据");
    }

    /**
     * 获取入境信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:entry:query')")
    @GetMapping(value = "/{entryId}")
    public AjaxResult getInfo(@PathVariable("entryId") Long entryId) {
        return success(entryService.selectEntryByEntryId(entryId));
    }

    /**
     * 新增入境信息
     */
    @PreAuthorize("@ss.hasPermi('business:entry:add')")
    @Log(title = "入境信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Entry entry) {
        return AjaxResult.success(entryService.insertEntry(entry));
    }

    /**
     * 修改入境信息
     */
    @PreAuthorize("@ss.hasPermi('business:entry:edit')")
    @Log(title = "入境信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Entry entry) {
        return AjaxResult.success(entryService.updateEntry(entry));
    }

    /**
     * 删除入境信息
     */
    @PreAuthorize("@ss.hasPermi('business:entry:remove')")
    @Log(title = "入境信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{entryIds}")
    public AjaxResult remove(@PathVariable Long[] entryIds) {
        return toAjax(entryService.deleteEntryByEntryIds(entryIds));
    }
}
