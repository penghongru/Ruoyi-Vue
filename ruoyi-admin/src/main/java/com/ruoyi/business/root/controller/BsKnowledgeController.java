package com.ruoyi.business.root.controller;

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
import com.ruoyi.business.root.domain.BsKnowledge;
import com.ruoyi.business.root.service.IBsKnowledgeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 知识库Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "知识库")
@RestController
@RequestMapping("/business/knowledge")
public class BsKnowledgeController extends BaseController {
    @Resource
    private IBsKnowledgeService bsKnowledgeService;

    @ApiOperation("查询知识库列表")
    @PreAuthorize("@ss.hasPermi('business:knowledge:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsKnowledge bsKnowledge) {
        startPage();
        List<BsKnowledge> list = bsKnowledgeService.selectBsKnowledgeList(bsKnowledge);
        return getDataTable(list);
    }

    @ApiOperation("导出知识库列表")
    @PreAuthorize("@ss.hasPermi('business:knowledge:export')")
    @Log(title = "知识库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsKnowledge bsKnowledge) {
        List<BsKnowledge> list = bsKnowledgeService.selectBsKnowledgeList(bsKnowledge);
        ExcelUtil<BsKnowledge> util = new ExcelUtil<BsKnowledge>(BsKnowledge.class);
        util.exportExcel(response, list, "知识库数据");
    }

    @ApiOperation("获取知识库详细信息")
    @PreAuthorize("@ss.hasPermi('business:knowledge:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsKnowledgeService.selectBsKnowledgeById(id));
    }

    @ApiOperation("新增知识库")
    @PreAuthorize("@ss.hasPermi('business:knowledge:add')")
    @Log(title = "知识库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsKnowledge bsKnowledge) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsKnowledge.setCreateBy(username);
        bsKnowledge.setCreateTime(nowDate);
        bsKnowledge.setUpdateBy(username);
        bsKnowledge.setUpdateTime(nowDate);
        return toAjax(bsKnowledgeService.insertBsKnowledge(bsKnowledge));
    }

    @ApiOperation("批量新增知识库")
    @PreAuthorize("@ss.hasPermi('business:knowledge:add')")
    @Log(title = "知识库", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsKnowledge> bsKnowledgeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsKnowledgeList).forEach(bsKnowledge -> {
            bsKnowledge.setCreateBy(username);
            bsKnowledge.setCreateTime(nowDate);
            bsKnowledge.setUpdateBy(username);
            bsKnowledge.setUpdateTime(nowDate);
        });
        return toAjax(bsKnowledgeService.insertBsKnowledgeBatch(bsKnowledgeList));
    }

    @ApiOperation("修改知识库")
    @PreAuthorize("@ss.hasPermi('business:knowledge:edit')")
    @Log(title = "知识库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsKnowledge bsKnowledge) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsKnowledge.setUpdateBy(username);
        bsKnowledge.setUpdateTime(nowDate);
        return toAjax(bsKnowledgeService.updateBsKnowledge(bsKnowledge));
    }

    @ApiOperation("批量修改知识库")
    @PreAuthorize("@ss.hasPermi('business:knowledge:edit')")
    @Log(title = "知识库", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsKnowledge> bsKnowledgeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsKnowledgeList).forEach(bsKnowledge -> {
            bsKnowledge.setUpdateBy(username);
            bsKnowledge.setUpdateTime(nowDate);
        });
        return toAjax(bsKnowledgeService.updateBsKnowledgeBatch(bsKnowledgeList));
    }

    @ApiOperation("删除知识库")
    @PreAuthorize("@ss.hasPermi('business:knowledge:remove')")
    @Log(title = "知识库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsKnowledgeService.deleteBsKnowledgeByIds(ids));
    }
}
