package com.ruoyi.business.after.controller;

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
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.after.domain.BsSequenceApply;
import com.ruoyi.business.after.service.IBsSequenceApplyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 序列号申请Controller
 * 
 * @author hongru
 * @date 2025-02-19
 */
@Api(tags = "序列号申请")
@RestController
@RequestMapping("/business/sequence_apply")
public class BsSequenceApplyController extends BaseController {
    @Resource
    private IBsSequenceApplyService bsSequenceApplyService;

    @Resource
    private BelongUtil belongUtil;

    @ApiOperation(("回复序列号"))
    @PostMapping("/reply/{id}/{sequenceCode}")
    public AjaxResult reply(@PathVariable("id") Long id,@PathVariable("sequenceCode") String sequenceCode) {
        return AjaxResult.success(bsSequenceApplyService.reply(id,sequenceCode));
    }

    @ApiOperation("查询序列号申请列表")
    @PreAuthorize("@ss.hasPermi('business:sequence_apply:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsSequenceApply bsSequenceApply) {
        // 非管理员用户只能查看归属当前用户的设备的序列号申请
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsSequenceApply, belongUtil.getBelong());
        }
        startPage();
        List<BsSequenceApply> list = bsSequenceApplyService.selectBsSequenceApplyList(bsSequenceApply);
        return getDataTable(list);
    }

    @ApiOperation("导出序列号申请列表")
    @PreAuthorize("@ss.hasPermi('business:sequence_apply:export')")
    @Log(title = "序列号申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsSequenceApply bsSequenceApply) {
        // 非管理员用户只能导出归属当前用户的设备的序列号申请
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsSequenceApply, belongUtil.getBelong());
        }
        List<BsSequenceApply> list = bsSequenceApplyService.selectBsSequenceApplyList(bsSequenceApply);
        ExcelUtil<BsSequenceApply> util = new ExcelUtil<BsSequenceApply>(BsSequenceApply.class);
        util.exportExcel(response, list, "序列号申请数据");
    }

    @ApiOperation("获取序列号申请详细信息")
    @PreAuthorize("@ss.hasPermi('business:sequence_apply:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsSequenceApplyService.selectBsSequenceApplyById(id));
    }

    @ApiOperation("新增序列号申请")
    @PreAuthorize("@ss.hasPermi('business:sequence_apply:add')")
    @Log(title = "序列号申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsSequenceApply bsSequenceApply) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsSequenceApply.setCreateBy(username);
        bsSequenceApply.setCreateTime(nowDate);
        bsSequenceApply.setUpdateBy(username);
        bsSequenceApply.setUpdateTime(nowDate);
        // 对于非admin用户，自动填充终端客户/渠道伙伴信息
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsSequenceApply, belongUtil.getBelong());
        }
        return toAjax(bsSequenceApplyService.insertBsSequenceApply(bsSequenceApply));
    }

    @ApiOperation("批量新增序列号申请")
    @PreAuthorize("@ss.hasPermi('business:sequence_apply:add')")
    @Log(title = "序列号申请", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsSequenceApply> bsSequenceApplyList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsSequenceApplyList).forEach(bsSequenceApply -> {
            bsSequenceApply.setCreateBy(username);
            bsSequenceApply.setCreateTime(nowDate);
            bsSequenceApply.setUpdateBy(username);
            bsSequenceApply.setUpdateTime(nowDate);
            // 对于非admin用户，自动填充终端客户/渠道伙伴信息
            if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
                BelongUtil.belongSet(bsSequenceApply, belongUtil.getBelong());
            }
        });
        return toAjax(bsSequenceApplyService.insertBsSequenceApplyBatch(bsSequenceApplyList));
    }

    @ApiOperation("修改序列号申请")
    @PreAuthorize("@ss.hasPermi('business:sequence_apply:edit')")
    @Log(title = "序列号申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsSequenceApply bsSequenceApply) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsSequenceApply.setUpdateBy(username);
        bsSequenceApply.setUpdateTime(nowDate);
        // 对于非admin用户，自动填充终端客户/渠道伙伴信息
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsSequenceApply, belongUtil.getBelong());
        }
        return toAjax(bsSequenceApplyService.updateBsSequenceApply(bsSequenceApply));
    }

    @ApiOperation("批量修改序列号申请")
    @PreAuthorize("@ss.hasPermi('business:sequence_apply:edit')")
    @Log(title = "序列号申请", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsSequenceApply> bsSequenceApplyList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsSequenceApplyList).forEach(bsSequenceApply -> {
            bsSequenceApply.setUpdateBy(username);
            bsSequenceApply.setUpdateTime(nowDate);
            // 对于非admin用户，自动填充终端客户/渠道伙伴信息
            if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
                BelongUtil.belongSet(bsSequenceApply, belongUtil.getBelong());
            }
        });
        return toAjax(bsSequenceApplyService.updateBsSequenceApplyBatch(bsSequenceApplyList));
    }

    @ApiOperation("删除序列号申请")
    @PreAuthorize("@ss.hasPermi('business:sequence_apply:remove')")
    @Log(title = "序列号申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsSequenceApplyService.deleteBsSequenceApplyByIds(ids));
    }
}
