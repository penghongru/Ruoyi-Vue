package com.ruoyi.business.controller;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.business.domain.NoteQuery;
import com.ruoyi.business.domain.wrapper.NoteWrapper;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.domain.Note;
import com.ruoyi.business.service.INoteService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.client.RestTemplate;

/**
 * 投票Controller
 *
 * @author hongru
 * @date 2024-06-16
 */
@Api(tags = "投票")
@RestController
@RequestMapping("/business/note")
public class NoteController extends BaseController {
    @Resource
    private INoteService noteService;
    @Resource
    private RedisTemplate redisTemplate;


    @ApiOperation("获取投票访问量")
    @PostMapping("/view/increase/{noteId}")
    public AjaxResult increaseView(@PathVariable("noteId")String noteId) {
        String key = "note_view_" + noteId;
        Long viewCount = redisTemplate.opsForValue().increment(key, 10L);
        return AjaxResult.success(viewCount);
    }

    @ApiOperation("查询投票列表")
    @PreAuthorize("@ss.hasPermi('business:note:list')")
    @GetMapping("/list")
    public TableDataInfo list(NoteQuery note) {
        startPage();
        if (Optional.of(getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getRoles)
                .orElse(Collections.emptyList())
                .stream()
                .map(SysRole::getRoleName)
                .anyMatch("业务员"::equals)) {
            note.setBusinessName(getLoginUser().getUser().getNickName());
        }
        if (Optional.of(getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getRoles)
                .orElse(Collections.emptyList())
                .stream()
                .map(SysRole::getRoleName)
                .anyMatch("录单员"::equals)) {
            note.setRecordName(getLoginUser().getUser().getNickName());
        }
        List<NoteWrapper> list = noteService.selectNoteList(note);
        return getDataTable(list);
    }

    @ApiOperation("导出投票列表")
    @PreAuthorize("@ss.hasPermi('business:note:export')")
    @Log(title = "投票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NoteQuery note) {
        List<NoteWrapper> list = noteService.selectNoteList(note);
        ExcelUtil<NoteWrapper> util = new ExcelUtil<NoteWrapper>(NoteWrapper.class);
        util.exportExcel(response, list, "投票数据");
    }

    @ApiOperation("获取投票详细信息")
    @PreAuthorize("@ss.hasPermi('business:note:query')")
    @GetMapping(value = "/{noteId}")
    public AjaxResult getInfo(@PathVariable("noteId") Long noteId) {
        return success(noteService.selectNoteByNoteId(noteId));
    }

    @ApiOperation("新增投票")
    @PreAuthorize("@ss.hasPermi('business:note:add')")
    @Log(title = "投票", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Note note) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        note.setCreateBy(username);
        note.setCreateTime(nowDate);
        note.setUpdateBy(username);
        note.setUpdateTime(nowDate);
        return toAjax(noteService.insertNote(note));
    }

    @ApiOperation("批量新增投票")
    @PreAuthorize("@ss.hasPermi('business:note:add')")
    @Log(title = "投票", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Note> noteList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(noteList).forEach(note -> {
            note.setCreateBy(username);
            note.setCreateTime(nowDate);
            note.setUpdateBy(username);
            note.setUpdateTime(nowDate);
        });
        return toAjax(noteService.insertNoteBatch(noteList));
    }

    @ApiOperation("修改投票")
    @PreAuthorize("@ss.hasPermi('business:note:edit')")
    @Log(title = "投票", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Note note) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        note.setUpdateBy(username);
        note.setUpdateTime(nowDate);
        return toAjax(noteService.updateNote(note));
    }

    @ApiOperation("批量修改投票")
    @PreAuthorize("@ss.hasPermi('business:note:edit')")
    @Log(title = "投票", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Note> noteList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(noteList).forEach(note -> {
            note.setUpdateBy(username);
            note.setUpdateTime(nowDate);
        });
        return toAjax(noteService.updateNoteBatch(noteList));
    }

    @ApiOperation("删除投票")
    @PreAuthorize("@ss.hasPermi('business:note:remove')")
    @Log(title = "投票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{noteIds}")
    public AjaxResult remove(@PathVariable Long[] noteIds) {
        return toAjax(noteService.deleteNoteByNoteIds(noteIds));
    }
}
