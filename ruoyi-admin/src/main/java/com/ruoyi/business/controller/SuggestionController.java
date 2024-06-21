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
import com.ruoyi.business.domain.Suggestion;
import com.ruoyi.business.service.ISuggestionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 投诉Controller
 * 
 * @author hongru
 * @date 2024-06-21
 */
@Api(tags = "投诉")
@RestController
@RequestMapping("/business/suggestion")
public class SuggestionController extends BaseController {
    @Resource
    private ISuggestionService suggestionService;

    @ApiOperation("查询投诉列表")
    @PreAuthorize("@ss.hasPermi('business:suggestion:list')")
    @GetMapping("/list")
    public TableDataInfo list(Suggestion suggestion) {
        startPage();
        List<Suggestion> list = suggestionService.selectSuggestionList(suggestion);
        return getDataTable(list);
    }

    @ApiOperation("导出投诉列表")
    @PreAuthorize("@ss.hasPermi('business:suggestion:export')")
    @Log(title = "投诉", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Suggestion suggestion) {
        List<Suggestion> list = suggestionService.selectSuggestionList(suggestion);
        ExcelUtil<Suggestion> util = new ExcelUtil<Suggestion>(Suggestion.class);
        util.exportExcel(response, list, "投诉数据");
    }

    @ApiOperation("获取投诉详细信息")
    @PreAuthorize("@ss.hasPermi('business:suggestion:query')")
    @GetMapping(value = "/{suggestionId}")
    public AjaxResult getInfo(@PathVariable("suggestionId") Long suggestionId) {
        return success(suggestionService.selectSuggestionBySuggestionId(suggestionId));
    }

    @ApiOperation("新增投诉")
    @PreAuthorize("@ss.hasPermi('business:suggestion:add')")
    @Log(title = "投诉", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Suggestion suggestion) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        suggestion.setCreateBy(username);
        suggestion.setCreateTime(nowDate);
        suggestion.setUpdateBy(username);
        suggestion.setUpdateTime(nowDate);
        return toAjax(suggestionService.insertSuggestion(suggestion));
    }

    @ApiOperation("批量新增投诉")
    @PreAuthorize("@ss.hasPermi('business:suggestion:add')")
    @Log(title = "投诉", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Suggestion> suggestionList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(suggestionList).forEach(suggestion -> {
            suggestion.setCreateBy(username);
            suggestion.setCreateTime(nowDate);
            suggestion.setUpdateBy(username);
            suggestion.setUpdateTime(nowDate);
        });
        return toAjax(suggestionService.insertSuggestionBatch(suggestionList));
    }

    @ApiOperation("修改投诉")
    @PreAuthorize("@ss.hasPermi('business:suggestion:edit')")
    @Log(title = "投诉", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Suggestion suggestion) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        suggestion.setUpdateBy(username);
        suggestion.setUpdateTime(nowDate);
        return toAjax(suggestionService.updateSuggestion(suggestion));
    }

    @ApiOperation("批量修改投诉")
    @PreAuthorize("@ss.hasPermi('business:suggestion:edit')")
    @Log(title = "投诉", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Suggestion> suggestionList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(suggestionList).forEach(suggestion -> {
            suggestion.setUpdateBy(username);
            suggestion.setUpdateTime(nowDate);
        });
        return toAjax(suggestionService.updateSuggestionBatch(suggestionList));
    }

    @ApiOperation("删除投诉")
    @PreAuthorize("@ss.hasPermi('business:suggestion:remove')")
    @Log(title = "投诉", businessType = BusinessType.DELETE)
	@DeleteMapping("/{suggestionIds}")
    public AjaxResult remove(@PathVariable Long[] suggestionIds) {
        return toAjax(suggestionService.deleteSuggestionBySuggestionIds(suggestionIds));
    }
}
