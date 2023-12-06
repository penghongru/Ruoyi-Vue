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
import com.ruoyi.basic.domain.RelCompanyAppendix;
import com.ruoyi.basic.service.IRelCompanyAppendixService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 公司附件关联Controller
 * 
 * @author hongru
 * @date 2023-12-06
 */
@RestController
@RequestMapping("/basic/rel_company_appendix")
public class RelCompanyAppendixController extends BaseController {
    @Resource
    private IRelCompanyAppendixService relCompanyAppendixService;

    /**
     * 查询公司附件关联列表
     */
    @PreAuthorize("@ss.hasPermi('basic:rel_company_appendix:list')")
    @GetMapping("/list")
    public TableDataInfo list(RelCompanyAppendix relCompanyAppendix) {
        startPage();
        List<RelCompanyAppendix> list = relCompanyAppendixService.selectRelCompanyAppendixList(relCompanyAppendix);
        return getDataTable(list);
    }

    /**
     * 导出公司附件关联列表
     */
    @PreAuthorize("@ss.hasPermi('basic:rel_company_appendix:export')")
    @Log(title = "公司附件关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RelCompanyAppendix relCompanyAppendix) {
        List<RelCompanyAppendix> list = relCompanyAppendixService.selectRelCompanyAppendixList(relCompanyAppendix);
        ExcelUtil<RelCompanyAppendix> util = new ExcelUtil<RelCompanyAppendix>(RelCompanyAppendix.class);
        util.exportExcel(response, list, "公司附件关联数据");
    }

    /**
     * 获取公司附件关联详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:rel_company_appendix:query')")
    @GetMapping(value = "/{companyId}")
    public AjaxResult getInfo(@PathVariable("companyId") Long companyId) {
        return success(relCompanyAppendixService.selectRelCompanyAppendixByCompanyId(companyId));
    }

    /**
     * 新增公司附件关联
     */
    @PreAuthorize("@ss.hasPermi('basic:rel_company_appendix:add')")
    @Log(title = "公司附件关联", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RelCompanyAppendix relCompanyAppendix) {
        return toAjax(relCompanyAppendixService.insertRelCompanyAppendix(relCompanyAppendix));
    }

    /**
     * 修改公司附件关联
     */
    @PreAuthorize("@ss.hasPermi('basic:rel_company_appendix:edit')")
    @Log(title = "公司附件关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RelCompanyAppendix relCompanyAppendix) {
        return toAjax(relCompanyAppendixService.updateRelCompanyAppendix(relCompanyAppendix));
    }

    /**
     * 删除公司附件关联
     */
    @PreAuthorize("@ss.hasPermi('basic:rel_company_appendix:remove')")
    @Log(title = "公司附件关联", businessType = BusinessType.DELETE)
	@DeleteMapping("/{companyIds}")
    public AjaxResult remove(@PathVariable Long[] companyIds) {
        return toAjax(relCompanyAppendixService.deleteRelCompanyAppendixByCompanyIds(companyIds));
    }
}
