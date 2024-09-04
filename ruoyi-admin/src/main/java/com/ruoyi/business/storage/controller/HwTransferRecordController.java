package com.ruoyi.business.storage.controller;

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
import com.ruoyi.business.storage.domain.HwTransferRecord;
import com.ruoyi.business.storage.service.IHwTransferRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 转移记录Controller
 * 
 * @author hongru
 * @date 2024-09-05
 */
@Api(tags = "转移记录")
@RestController
@RequestMapping("/storage/transfer_record")
public class HwTransferRecordController extends BaseController {
    @Resource
    private IHwTransferRecordService hwTransferRecordService;

    @ApiOperation("查询转移记录列表")
    @PreAuthorize("@ss.hasPermi('storage:transfer_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(HwTransferRecord hwTransferRecord) {
        startPage();
        List<HwTransferRecord> list = hwTransferRecordService.selectHwTransferRecordList(hwTransferRecord);
        return getDataTable(list);
    }

    @ApiOperation("导出转移记录列表")
    @PreAuthorize("@ss.hasPermi('storage:transfer_record:export')")
    @Log(title = "转移记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HwTransferRecord hwTransferRecord) {
        List<HwTransferRecord> list = hwTransferRecordService.selectHwTransferRecordList(hwTransferRecord);
        ExcelUtil<HwTransferRecord> util = new ExcelUtil<HwTransferRecord>(HwTransferRecord.class);
        util.exportExcel(response, list, "转移记录数据");
    }

    @ApiOperation("获取转移记录详细信息")
    @PreAuthorize("@ss.hasPermi('storage:transfer_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(hwTransferRecordService.selectHwTransferRecordById(id));
    }

    @ApiOperation("新增转移记录")
    @PreAuthorize("@ss.hasPermi('storage:transfer_record:add')")
    @Log(title = "转移记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HwTransferRecord hwTransferRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwTransferRecord.setCreateBy(username);
        hwTransferRecord.setCreateTime(nowDate);
        hwTransferRecord.setUpdateBy(username);
        hwTransferRecord.setUpdateTime(nowDate);
        return toAjax(hwTransferRecordService.insertHwTransferRecord(hwTransferRecord));
    }

    @ApiOperation("批量新增转移记录")
    @PreAuthorize("@ss.hasPermi('storage:transfer_record:add')")
    @Log(title = "转移记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<HwTransferRecord> hwTransferRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwTransferRecordList).forEach(hwTransferRecord -> {
            hwTransferRecord.setCreateBy(username);
            hwTransferRecord.setCreateTime(nowDate);
            hwTransferRecord.setUpdateBy(username);
            hwTransferRecord.setUpdateTime(nowDate);
        });
        return toAjax(hwTransferRecordService.insertHwTransferRecordBatch(hwTransferRecordList));
    }

    @ApiOperation("修改转移记录")
    @PreAuthorize("@ss.hasPermi('storage:transfer_record:edit')")
    @Log(title = "转移记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HwTransferRecord hwTransferRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwTransferRecord.setUpdateBy(username);
        hwTransferRecord.setUpdateTime(nowDate);
        return toAjax(hwTransferRecordService.updateHwTransferRecord(hwTransferRecord));
    }

    @ApiOperation("批量修改转移记录")
    @PreAuthorize("@ss.hasPermi('storage:transfer_record:edit')")
    @Log(title = "转移记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<HwTransferRecord> hwTransferRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwTransferRecordList).forEach(hwTransferRecord -> {
            hwTransferRecord.setUpdateBy(username);
            hwTransferRecord.setUpdateTime(nowDate);
        });
        return toAjax(hwTransferRecordService.updateHwTransferRecordBatch(hwTransferRecordList));
    }

    @ApiOperation("删除转移记录")
    @PreAuthorize("@ss.hasPermi('storage:transfer_record:remove')")
    @Log(title = "转移记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(hwTransferRecordService.deleteHwTransferRecordByIds(ids));
    }
}
