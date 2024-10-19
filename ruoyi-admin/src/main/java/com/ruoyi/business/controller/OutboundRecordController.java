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
import com.ruoyi.business.domain.OutboundRecord;
import com.ruoyi.business.service.IOutboundRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库记录Controller
 *
 * @author hongru
 * @date 2024-10-19
 */
@Api(tags = "出库记录")
@RestController
@RequestMapping("/business/outbound_record")
public class OutboundRecordController extends BaseController {
    @Resource
    private IOutboundRecordService outboundRecordService;

    @ApiOperation("检查入库记录是否已出库")
    @GetMapping("/check/exist/{recordId}")
    public AjaxResult checkOutboundRecordUnique(@PathVariable("recordId") Long recordId) {
        return AjaxResult.success(outboundRecordService.checkRecord(recordId));
    }


    @ApiOperation("查询出库记录列表")
    @PreAuthorize("@ss.hasPermi('business:outbound_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(OutboundRecord outboundRecord) {
        startPage();
        List<OutboundRecord> list = outboundRecordService.selectOutboundRecordList(outboundRecord);
        return getDataTable(list);
    }

    @ApiOperation("导出出库记录列表")
    @PreAuthorize("@ss.hasPermi('business:outbound_record:export')")
    @Log(title = "出库记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OutboundRecord outboundRecord) {
        List<OutboundRecord> list = outboundRecordService.selectOutboundRecordList(outboundRecord);
        ExcelUtil<OutboundRecord> util = new ExcelUtil<OutboundRecord>(OutboundRecord.class);
        util.exportExcel(response, list, "出库记录数据");
    }

    @ApiOperation("获取出库记录详细信息")
    @PreAuthorize("@ss.hasPermi('business:outbound_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(outboundRecordService.selectOutboundRecordById(id));
    }

    @ApiOperation("新增出库记录")
    @PreAuthorize("@ss.hasPermi('business:outbound_record:add')")
    @Log(title = "出库记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OutboundRecord outboundRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundRecord.setCreateBy(username);
        outboundRecord.setCreateTime(nowDate);
        outboundRecord.setUpdateBy(username);
        outboundRecord.setUpdateTime(nowDate);
        return toAjax(outboundRecordService.insertOutboundRecord(outboundRecord));
    }

    @ApiOperation("批量新增出库记录")
    @PreAuthorize("@ss.hasPermi('business:outbound_record:add')")
    @Log(title = "出库记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OutboundRecord> outboundRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundRecordList).forEach(outboundRecord -> {
            outboundRecord.setCreateBy(username);
            outboundRecord.setCreateTime(nowDate);
            outboundRecord.setUpdateBy(username);
            outboundRecord.setUpdateTime(nowDate);
        });
        return toAjax(outboundRecordService.insertOutboundRecordBatch(outboundRecordList));
    }

    @ApiOperation("修改出库记录")
    @PreAuthorize("@ss.hasPermi('business:outbound_record:edit')")
    @Log(title = "出库记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OutboundRecord outboundRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundRecord.setUpdateBy(username);
        outboundRecord.setUpdateTime(nowDate);
        return toAjax(outboundRecordService.updateOutboundRecord(outboundRecord));
    }

    @ApiOperation("批量修改出库记录")
    @PreAuthorize("@ss.hasPermi('business:outbound_record:edit')")
    @Log(title = "出库记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OutboundRecord> outboundRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundRecordList).forEach(outboundRecord -> {
            outboundRecord.setUpdateBy(username);
            outboundRecord.setUpdateTime(nowDate);
        });
        return toAjax(outboundRecordService.updateOutboundRecordBatch(outboundRecordList));
    }

    @ApiOperation("删除出库记录")
    @PreAuthorize("@ss.hasPermi('business:outbound_record:remove')")
    @Log(title = "出库记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(outboundRecordService.deleteOutboundRecordByIds(ids));
    }
}
