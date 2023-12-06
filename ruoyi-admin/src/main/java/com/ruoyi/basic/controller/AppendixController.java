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
import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 附件Controller
 * 
 * @author hongru
 * @date 2023-12-06
 */
@RestController
@RequestMapping("/basic/appendix")
public class AppendixController extends BaseController {
    @Resource
    private IAppendixService appendixService;

    /**
     * 查询附件列表
     */
    @PreAuthorize("@ss.hasPermi('basic:appendix:list')")
    @GetMapping("/list")
    public TableDataInfo list(Appendix appendix) {
        startPage();
        List<Appendix> list = appendixService.selectAppendixList(appendix);
        return getDataTable(list);
    }

    /**
     * 导出附件列表
     */
    @PreAuthorize("@ss.hasPermi('basic:appendix:export')")
    @Log(title = "附件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Appendix appendix) {
        List<Appendix> list = appendixService.selectAppendixList(appendix);
        ExcelUtil<Appendix> util = new ExcelUtil<Appendix>(Appendix.class);
        util.exportExcel(response, list, "附件数据");
    }

    /**
     * 获取附件详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:appendix:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appendixService.selectAppendixById(id));
    }

    /**
     * 新增附件
     */
    @PreAuthorize("@ss.hasPermi('basic:appendix:add')")
    @Log(title = "附件", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Appendix appendix) {
        return toAjax(appendixService.insertAppendix(appendix));
    }

    /**
     * 修改附件
     */
    @PreAuthorize("@ss.hasPermi('basic:appendix:edit')")
    @Log(title = "附件", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Appendix appendix) {
        return toAjax(appendixService.updateAppendix(appendix));
    }

    /**
     * 删除附件
     */
    @PreAuthorize("@ss.hasPermi('basic:appendix:remove')")
    @Log(title = "附件", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appendixService.deleteAppendixByIds(ids));
    }
}
