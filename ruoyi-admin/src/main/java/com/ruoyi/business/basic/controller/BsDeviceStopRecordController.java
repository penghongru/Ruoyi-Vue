package com.ruoyi.business.basic.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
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
import com.ruoyi.business.basic.domain.BsDeviceStopRecord;
import com.ruoyi.business.basic.service.IBsDeviceStopRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 设备停机记录Controller
 * 
 * @author hongru
 * @date 2025-04-24
 */
@Api(tags = "设备停机记录")
@RestController
@RequestMapping("/basic/device_stop_record")
public class BsDeviceStopRecordController extends BaseController {
    @Resource
    private IBsDeviceStopRecordService bsDeviceStopRecordService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询设备停机记录列表")
    @PreAuthorize("@ss.hasPermi('basic:device_stop_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsDeviceStopRecord bsDeviceStopRecord) {
        BelongUtil.belongSet(bsDeviceStopRecord,belongUtil.getBelong());
        startPage();
        List<BsDeviceStopRecord> list = bsDeviceStopRecordService.selectBsDeviceStopRecordList(bsDeviceStopRecord);
        return getDataTable(list);
    }

    @ApiOperation("导出设备停机记录列表")
    @PreAuthorize("@ss.hasPermi('basic:device_stop_record:export')")
    @Log(title = "设备停机记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsDeviceStopRecord bsDeviceStopRecord) {
        List<BsDeviceStopRecord> list = bsDeviceStopRecordService.selectBsDeviceStopRecordList(bsDeviceStopRecord);
        ExcelUtil<BsDeviceStopRecord> util = new ExcelUtil<BsDeviceStopRecord>(BsDeviceStopRecord.class);
        util.exportExcel(response, list, "设备停机记录数据");
    }

    @ApiOperation("获取设备停机记录详细信息")
    @PreAuthorize("@ss.hasPermi('basic:device_stop_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsDeviceStopRecordService.selectBsDeviceStopRecordById(id));
    }

    @ApiOperation("新增设备停机记录")
    @PreAuthorize("@ss.hasPermi('basic:device_stop_record:add')")
    @Log(title = "设备停机记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsDeviceStopRecord bsDeviceStopRecord) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        bsDeviceStopRecord.setCreateBy(nickname);
        bsDeviceStopRecord.setCreateTime(nowDate);
        bsDeviceStopRecord.setUpdateBy(nickname);
        bsDeviceStopRecord.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsDeviceStopRecord,belongUtil.getBelong());
        return toAjax(bsDeviceStopRecordService.insertBsDeviceStopRecord(bsDeviceStopRecord));
    }

    @ApiOperation("批量新增设备停机记录")
    @PreAuthorize("@ss.hasPermi('basic:device_stop_record:add')")
    @Log(title = "设备停机记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsDeviceStopRecord> bsDeviceStopRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsDeviceStopRecordList).forEach(bsDeviceStopRecord -> {
            bsDeviceStopRecord.setCreateBy(username);
            bsDeviceStopRecord.setCreateTime(nowDate);
            bsDeviceStopRecord.setUpdateBy(username);
            bsDeviceStopRecord.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsDeviceStopRecord, belong);
        });
        return toAjax(bsDeviceStopRecordService.insertBsDeviceStopRecordBatch(bsDeviceStopRecordList));
    }



    @ApiOperation("修改设备停机记录")
    @PreAuthorize("@ss.hasPermi('basic:device_stop_record:edit')")
    @Log(title = "设备停机记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsDeviceStopRecord bsDeviceStopRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDeviceStopRecord.setUpdateBy(username);
        bsDeviceStopRecord.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsDeviceStopRecord,belongUtil.getBelong());
        return toAjax(bsDeviceStopRecordService.updateBsDeviceStopRecord(bsDeviceStopRecord));
    }

    @ApiOperation("批量修改设备停机记录")
    @PreAuthorize("@ss.hasPermi('basic:device_stop_record:edit')")
    @Log(title = "设备停机记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsDeviceStopRecord> bsDeviceStopRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsDeviceStopRecordList).forEach(bsDeviceStopRecord -> {
            bsDeviceStopRecord.setUpdateBy(username);
            bsDeviceStopRecord.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsDeviceStopRecord,belong);
        });
        return toAjax(bsDeviceStopRecordService.updateBsDeviceStopRecordBatch(bsDeviceStopRecordList));
    }

    @ApiOperation("删除设备停机记录")
    @PreAuthorize("@ss.hasPermi('basic:device_stop_record:remove')")
    @Log(title = "设备停机记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsDeviceStopRecordService.deleteBsDeviceStopRecordByIds(ids));
    }
}
