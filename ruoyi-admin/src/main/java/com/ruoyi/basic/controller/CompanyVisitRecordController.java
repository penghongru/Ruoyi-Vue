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
import com.ruoyi.basic.domain.CompanyVisitRecord;
import com.ruoyi.basic.service.ICompanyVisitRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 拜访记录Controller
 * 
 * @author hongru
 * @date 2023-12-19
 */
@RestController
@RequestMapping("/basic/visit_record")
public class CompanyVisitRecordController extends BaseController {
    @Resource
    private ICompanyVisitRecordService companyVisitRecordService;

    /**
     * 查询拜访记录列表
     */
    @PreAuthorize("@ss.hasPermi('basic:visit_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(CompanyVisitRecord companyVisitRecord) {
        startPage();
        List<CompanyVisitRecord> list = companyVisitRecordService.selectCompanyVisitRecordList(companyVisitRecord);
        return getDataTableWrapper(list,v->companyVisitRecordService.wrapper(v));
    }

    /**
     * 导出拜访记录列表
     */
    @PreAuthorize("@ss.hasPermi('basic:visit_record:export')")
    @Log(title = "拜访记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CompanyVisitRecord companyVisitRecord) {
        List<CompanyVisitRecord> list = companyVisitRecordService.selectCompanyVisitRecordList(companyVisitRecord);
        ExcelUtil<CompanyVisitRecord> util = new ExcelUtil<CompanyVisitRecord>(CompanyVisitRecord.class);
        util.exportExcel(response, list, "拜访记录数据");
    }

    /**
     * 获取拜访记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:visit_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(companyVisitRecordService.wrapper(companyVisitRecordService.selectCompanyVisitRecordById(id)));
    }

    /**
     * 新增拜访记录
     */
    @PreAuthorize("@ss.hasPermi('basic:visit_record:add')")
    @Log(title = "拜访记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CompanyVisitRecord companyVisitRecord) {
        return AjaxResult.success(companyVisitRecordService.insertCompanyVisitRecord(companyVisitRecord));
    }

    /**
     * 修改拜访记录
     */
    @PreAuthorize("@ss.hasPermi('basic:visit_record:edit')")
    @Log(title = "拜访记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CompanyVisitRecord companyVisitRecord) {
        return AjaxResult.success(companyVisitRecordService.updateCompanyVisitRecord(companyVisitRecord));
    }

    /**
     * 删除拜访记录
     */
    @PreAuthorize("@ss.hasPermi('basic:visit_record:remove')")
    @Log(title = "拜访记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(companyVisitRecordService.deleteCompanyVisitRecordByIds(ids));
    }
}
