package com.ruoyi.business.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.google.common.collect.ImmutableMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.service.INoteRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 投票记录Controller
 *
 * @author hongru
 * @date 2024-06-16
 */
@Api(tags = "投票记录")
@RestController
@RequestMapping("/business/record")
public class NoteRecordController extends BaseController {
    private static final Logger LOGGER = LoggerFactory.getLogger(NoteRecordController.class);
    @Resource
    private INoteRecordService noteRecordService;

    @ApiOperation("查询投票记录列表")
    @PreAuthorize("@ss.hasPermi('business:record:list')")
    @GetMapping("/list")
    public TableDataInfo list(NoteRecord noteRecord) {
        startPage();
        List<NoteRecord> list = noteRecordService.selectNoteRecordList(noteRecord);
        return getDataTable(list, ImmutableMap.of(
                "total", noteRecordService.sumTotalReceive(noteRecord)
        ));
    }

    @ApiOperation("导出投票记录列表")
    @PreAuthorize("@ss.hasPermi('business:record:export')")
    @Log(title = "投票记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NoteRecord noteRecord) {
        List<NoteRecord> list = noteRecordService.selectNoteRecordList(noteRecord);
        ExcelUtil<NoteRecord> util = new ExcelUtil<NoteRecord>(NoteRecord.class);
        util.exportExcel(response, list, "投票记录数据");
    }

    @ApiOperation("获取投票记录详细信息")
    @PreAuthorize("@ss.hasPermi('business:record:query')")
    @GetMapping(value = "/{recordId}")
    public AjaxResult getInfo(@PathVariable("recordId") Long recordId) {
        return success(noteRecordService.selectNoteRecordByRecordId(recordId));
    }

    @ApiOperation("新增投票记录")
    @PreAuthorize("@ss.hasPermi('business:record:add')")
    @Log(title = "投票记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody NoteRecord noteRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        noteRecord.setCreateBy(username);
        noteRecord.setCreateTime(nowDate);
        noteRecord.setUpdateBy(username);
        noteRecord.setUpdateTime(nowDate);
        noteRecord.setIp(getLoginUser().getIpaddr());
        return toAjax(noteRecordService.insertNoteRecord(noteRecord));
    }

    @ApiOperation("批量新增投票记录")
    @PreAuthorize("@ss.hasPermi('business:record:add')")
    @Log(title = "投票记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<NoteRecord> noteRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(noteRecordList).forEach(noteRecord -> {
            noteRecord.setCreateBy(username);
            noteRecord.setCreateTime(nowDate);
            noteRecord.setUpdateBy(username);
            noteRecord.setUpdateTime(nowDate);
        });
        return toAjax(noteRecordService.insertNoteRecordBatch(noteRecordList));
    }

    @ApiOperation("修改投票记录")
    @PreAuthorize("@ss.hasPermi('business:record:edit')")
    @Log(title = "投票记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NoteRecord noteRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        noteRecord.setUpdateBy(username);
        noteRecord.setUpdateTime(nowDate);
        return toAjax(noteRecordService.updateNoteRecord(noteRecord));
    }

    @ApiOperation("批量修改投票记录")
    @PreAuthorize("@ss.hasPermi('business:record:edit')")
    @Log(title = "投票记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<NoteRecord> noteRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(noteRecordList).forEach(noteRecord -> {
            noteRecord.setUpdateBy(username);
            noteRecord.setUpdateTime(nowDate);
        });
        return toAjax(noteRecordService.updateNoteRecordBatch(noteRecordList));
    }

    @ApiOperation("删除投票记录")
    @PreAuthorize("@ss.hasPermi('business:record:remove')")
    @Log(title = "投票记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{recordIds}")
    public AjaxResult remove(@PathVariable Long[] recordIds) {
        return toAjax(noteRecordService.deleteNoteRecordByRecordIds(recordIds));
    }
}
