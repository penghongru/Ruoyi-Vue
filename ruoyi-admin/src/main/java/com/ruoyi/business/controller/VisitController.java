package com.ruoyi.business.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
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
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.domain.Visit;
import com.ruoyi.business.service.IVisitService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 拜访记录Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "拜访记录")
@RestController
@RequestMapping("/business/visit_record")
public class VisitController extends BaseController {
    @Resource
    private IVisitService visitService;

    @ApiOperation("查询拜访记录列表")
    @PreAuthorize("@ss.hasPermi('business:visit_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(Visit visit) {
        startPage();
        List<Visit> list = visitService.selectVisitList(visit);
        return getDataTable(list);
    }

    @ApiOperation("导出拜访记录列表")
    @PreAuthorize("@ss.hasPermi('business:visit_record:export')")
    @Log(title = "拜访记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Visit visit) {
        List<Visit> list = visitService.selectVisitList(visit);
        ExcelUtil<Visit> util = new ExcelUtil<Visit>(Visit.class);
        util.exportExcel(response, list, "拜访记录数据");
    }

    @ApiOperation("获取拜访记录详细信息")
    @PreAuthorize("@ss.hasPermi('business:visit_record:query')")
    @GetMapping(value = "/{storageAgreementId}")
    public AjaxResult getInfo(@PathVariable("storageAgreementId") Long storageAgreementId) {
        return success(visitService.selectVisitByStorageAgreementId(storageAgreementId));
    }

    @ApiOperation("新增拜访记录")
    @PreAuthorize("@ss.hasPermi('business:visit_record:add')")
    @Log(title = "拜访记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Visit visit) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        visit.setCreateBy(username);
        visit.setCreateTime(nowDate);
        visit.setUpdateBy(username);
        visit.setUpdateTime(nowDate);
        return toAjax(visitService.insertVisit(visit));
    }

    @ApiOperation("批量新增拜访记录")
    @PreAuthorize("@ss.hasPermi('business:visit_record:add')")
    @Log(title = "拜访记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Visit> visitList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(visitList).forEach(visit -> {
            visit.setCreateBy(username);
            visit.setCreateTime(nowDate);
            visit.setUpdateBy(username);
            visit.setUpdateTime(nowDate);
        });
        return toAjax(visitService.insertVisitBatch(visitList));
    }

    @ApiOperation("修改拜访记录")
    @PreAuthorize("@ss.hasPermi('business:visit_record:edit')")
    @Log(title = "拜访记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Visit visit) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        visit.setUpdateBy(username);
        visit.setUpdateTime(nowDate);
        return toAjax(visitService.updateVisit(visit));
    }

    @ApiOperation("批量修改拜访记录")
    @PreAuthorize("@ss.hasPermi('business:visit_record:edit')")
    @Log(title = "拜访记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Visit> visitList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(visitList).forEach(visit -> {
            visit.setUpdateBy(username);
            visit.setUpdateTime(nowDate);
        });
        return toAjax(visitService.updateVisitBatch(visitList));
    }

    @ApiOperation("删除拜访记录")
    @PreAuthorize("@ss.hasPermi('business:visit_record:remove')")
    @Log(title = "拜访记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{storageAgreementIds}")
    public AjaxResult remove(@PathVariable Long[] storageAgreementIds) {
        return toAjax(visitService.deleteVisitByStorageAgreementIds(storageAgreementIds));
    }
}
