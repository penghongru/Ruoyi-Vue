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
import com.ruoyi.business.after.domain.BsFeedback;
import com.ruoyi.business.after.service.IBsFeedbackService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 反馈评价管理Controller
 * 
 * @author hongru
 * @date 2025-02-19
 */
@Api(tags = "反馈评价管理")
@RestController
@RequestMapping("/business/feedback")
public class BsFeedbackController extends BaseController {
    @Resource
    private IBsFeedbackService bsFeedbackService;

    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询反馈评价管理列表")
    @PreAuthorize("@ss.hasPermi('business:feedback:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsFeedback bsFeedback) {
        // 非管理员用户只能查看归属当前用户的反馈评价
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsFeedback, belongUtil.getBelong());
        }
        startPage();
        List<BsFeedback> list = bsFeedbackService.selectBsFeedbackList(bsFeedback);
        return getDataTable(list);
    }

    @ApiOperation("导出反馈评价管理列表")
    @PreAuthorize("@ss.hasPermi('business:feedback:export')")
    @Log(title = "反馈评价管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsFeedback bsFeedback) {
        // 非管理员用户只能导出归属当前用户的反馈评价
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsFeedback, belongUtil.getBelong());
        }
        List<BsFeedback> list = bsFeedbackService.selectBsFeedbackList(bsFeedback);
        ExcelUtil<BsFeedback> util = new ExcelUtil<BsFeedback>(BsFeedback.class);
        util.exportExcel(response, list, "反馈评价管理数据");
    }

    @ApiOperation("获取反馈评价管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:feedback:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsFeedbackService.selectBsFeedbackById(id));
    }

    @ApiOperation("新增反馈评价管理")
    @PreAuthorize("@ss.hasPermi('business:feedback:add')")
    @Log(title = "反馈评价管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsFeedback bsFeedback) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsFeedback.setCreateBy(username);
        bsFeedback.setCreateTime(nowDate);
        bsFeedback.setUpdateBy(username);
        bsFeedback.setUpdateTime(nowDate);
        return toAjax(bsFeedbackService.insertBsFeedback(bsFeedback));
    }

    @ApiOperation("批量新增反馈评价管理")
    @PreAuthorize("@ss.hasPermi('business:feedback:add')")
    @Log(title = "反馈评价管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsFeedback> bsFeedbackList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsFeedbackList).forEach(bsFeedback -> {
            bsFeedback.setCreateBy(username);
            bsFeedback.setCreateTime(nowDate);
            bsFeedback.setUpdateBy(username);
            bsFeedback.setUpdateTime(nowDate);
        });
        return toAjax(bsFeedbackService.insertBsFeedbackBatch(bsFeedbackList));
    }

    @ApiOperation("修改反馈评价管理")
    @PreAuthorize("@ss.hasPermi('business:feedback:edit')")
    @Log(title = "反馈评价管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsFeedback bsFeedback) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsFeedback.setUpdateBy(username);
        bsFeedback.setUpdateTime(nowDate);
        return toAjax(bsFeedbackService.updateBsFeedback(bsFeedback));
    }

    @ApiOperation("批量修改反馈评价管理")
    @PreAuthorize("@ss.hasPermi('business:feedback:edit')")
    @Log(title = "反馈评价管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsFeedback> bsFeedbackList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsFeedbackList).forEach(bsFeedback -> {
            bsFeedback.setUpdateBy(username);
            bsFeedback.setUpdateTime(nowDate);
        });
        return toAjax(bsFeedbackService.updateBsFeedbackBatch(bsFeedbackList));
    }

    @ApiOperation("删除反馈评价管理")
    @PreAuthorize("@ss.hasPermi('business:feedback:remove')")
    @Log(title = "反馈评价管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsFeedbackService.deleteBsFeedbackByIds(ids));
    }
}
