package com.ruoyi.business.basic.controller;

import com.ruoyi.business.basic.domain.BsFqcRecord;
import com.ruoyi.business.basic.domain.BsFqcRecordExportVO;
import com.ruoyi.business.basic.domain.BsFqcRecordItem;
import com.ruoyi.business.basic.service.IBsFqcRecordService;
import com.ruoyi.business.basic.service.IBsFqcRecordItemService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.constants.CommonApprovalStatus;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * FQC不良记录Controller
 *
 * @author ruoyi
 * @date 2025-09-30
 */
@Api(tags = "FQC不良记录")
@RestController
@RequestMapping("/basic/fqc_record")
public class BsFqcRecordController extends BaseController {
    @Resource
    private IBsFqcRecordService bsFqcRecordService;
    @Resource
    private IBsFqcRecordItemService bsFqcRecordItemService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("审批拒绝")
    @PostMapping("/approval/reject/{recordId}")
    public AjaxResult approvalReject(@PathVariable("recordId") Long recordId) {
        Optional.ofNullable(bsFqcRecordService.selectBsFqcRecordById(recordId))
                .map(record -> {
                    record.setApprovalStatus(CommonApprovalStatus.APPROVAL_REJECT);
                    return record;
                })
                .ifPresent(bsFqcRecordService::updateBsFqcRecord);
        return AjaxResult.success();
    }

    @ApiOperation("审批通过")
    @PostMapping("/approval/pass/{recordId}")
    public AjaxResult approvalPass(@PathVariable("recordId") Long recordId) {
        Optional.ofNullable(bsFqcRecordService.selectBsFqcRecordById(recordId))
                .map(record -> {
                    record.setApprovalStatus(CommonApprovalStatus.APPROVAL_PASS);
                    return record;
                })
                .ifPresent(bsFqcRecordService::updateBsFqcRecord);
        return AjaxResult.success();
    }

    @ApiOperation("查询FQC不良记录列表")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsFqcRecord bsFqcRecord) {
        BelongUtil.belongSet(bsFqcRecord, belongUtil.getBelong());
        startPage();
        List<BsFqcRecord> list = bsFqcRecordService.selectBsFqcRecordList(bsFqcRecord);
        return getDataTable(list);
    }

    @ApiOperation("获取FQC不良记录详细信息")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsFqcRecordService.selectBsFqcRecordById(id));
    }

    @ApiOperation("新增FQC不良记录")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:add')")
    @Log(title = "FQC不良记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsFqcRecord bsFqcRecord) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        bsFqcRecord.setCreateBy(nickname);
        bsFqcRecord.setCreateTime(nowDate);
        bsFqcRecord.setUpdateBy(nickname);
        bsFqcRecord.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsFqcRecord, belongUtil.getBelong());
        return toAjax(bsFqcRecordService.insertBsFqcRecord(bsFqcRecord));
    }

    @ApiOperation("批量新增FQC不良记录")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:add')")
    @Log(title = "FQC不良记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsFqcRecord> bsFqcRecordList) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsFqcRecordList).forEach(bsFqcRecord -> {
            BelongUtil.belongSet(bsFqcRecord, belong);
            bsFqcRecord.setCreateBy(nickname);
            bsFqcRecord.setCreateTime(nowDate);
            bsFqcRecord.setUpdateBy(nickname);
            bsFqcRecord.setUpdateTime(nowDate);
        });
        return toAjax(bsFqcRecordService.insertBsFqcRecordBatch(bsFqcRecordList));
    }

    @ApiOperation("修改FQC不良记录")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:edit')")
    @Log(title = "FQC不良记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsFqcRecord bsFqcRecord) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        bsFqcRecord.setUpdateBy(nickname);
        bsFqcRecord.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsFqcRecord, belongUtil.getBelong());
        return toAjax(bsFqcRecordService.updateBsFqcRecord(bsFqcRecord));
    }

    @ApiOperation("批量修改FQC不良记录")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:edit')")
    @Log(title = "FQC不良记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsFqcRecord> bsFqcRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsFqcRecordList).forEach(bsFqcRecord -> {
            BelongUtil.belongSet(bsFqcRecord, belong);
            bsFqcRecord.setUpdateBy(username);
            bsFqcRecord.setUpdateTime(nowDate);
        });
        return toAjax(bsFqcRecordService.updateBsFqcRecordBatch(bsFqcRecordList));
    }

    @ApiOperation("删除FQC不良记录")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:remove')")
    @Log(title = "FQC不良记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsFqcRecordService.deleteBsFqcRecordByIds(ids));
    }

    @ApiOperation("查询FQC不良记录子表列表")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:query')")
    @GetMapping("/items/{recordId}")
    public AjaxResult getItems(@PathVariable("recordId") Long recordId) {
        List<BsFqcRecordItem> itemList = bsFqcRecordItemService.selectBsFqcRecordItemByRecordId(recordId);
        return success(itemList);
    }

    @ApiOperation("新增FQC不良记录子表")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:edit')")
    @Log(title = "FQC不良记录子表", businessType = BusinessType.INSERT)
    @PostMapping("/items")
    public AjaxResult addItem(@RequestBody BsFqcRecordItem item) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        item.setCreateBy(nickname);
        item.setUpdateBy(nickname);
        item.setCreateTime(nowDate);
        item.setUpdateTime(nowDate);
        return toAjax(bsFqcRecordItemService.insertBsFqcRecordItem(item));
    }

    @ApiOperation("修改FQC不良记录子表")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:edit')")
    @Log(title = "FQC不良记录子表", businessType = BusinessType.UPDATE)
    @PutMapping("/items")
    public AjaxResult editItem(@RequestBody BsFqcRecordItem item) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        item.setUpdateBy(nickname);
        item.setUpdateTime(nowDate);
        return toAjax(bsFqcRecordItemService.updateBsFqcRecordItem(item));
    }

    @ApiOperation("删除FQC不良记录子表")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:edit')")
    @Log(title = "FQC不良记录子表", businessType = BusinessType.DELETE)
    @DeleteMapping("/items/{ids}")
    public AjaxResult removeItems(@PathVariable Long[] ids) {
        return toAjax(bsFqcRecordItemService.deleteBsFqcRecordItemByIds(ids));
    }

    @ApiOperation("批量保存FQC不良记录子表（支持重复数据合并）")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:edit')")
    @Log(title = "FQC不良记录子表", businessType = BusinessType.UPDATE)
    @PostMapping("/items/batch/{recordId}")
    public AjaxResult saveItemsBatch(@PathVariable("recordId") Long recordId, @RequestBody List<BsFqcRecordItem> itemList) {
        String username = getUsername();
        int result = bsFqcRecordItemService.saveFqcRecordItems(recordId, itemList, username);
        return toAjax(result);
    }

    /**
     * 导出FQC不良记录列表
     */
    @ApiOperation("导出FQC不良记录")
    @PreAuthorize("@ss.hasPermi('basic:fqc_record:export')")
    @Log(title = "FQC不良记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsFqcRecord bsFqcRecord) {
        List<BsFqcRecordExportVO> list = bsFqcRecordService.selectFqcRecordExportList(bsFqcRecord);
        ExcelUtil<BsFqcRecordExportVO> util = new ExcelUtil<>(BsFqcRecordExportVO.class);
        util.exportExcel(response, list, "FQC不良记录");
    }
}

