package com.ruoyi.business.device.controller;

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
import com.ruoyi.business.device.domain.BsProductAlarm;
import com.ruoyi.business.device.service.IBsProductAlarmService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品报警Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "产品报警")
@RestController
@RequestMapping("/business/product_alarm")
public class BsProductAlarmController extends BaseController {
    @Resource
    private IBsProductAlarmService bsProductAlarmService;

    @ApiOperation("查询产品报警列表")
    @PreAuthorize("@ss.hasPermi('business:product_alarm:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsProductAlarm bsProductAlarm) {
        startPage();
        List<BsProductAlarm> list = bsProductAlarmService.selectBsProductAlarmList(bsProductAlarm);
        return getDataTable(list);
    }

    @ApiOperation("导出产品报警列表")
    @PreAuthorize("@ss.hasPermi('business:product_alarm:export')")
    @Log(title = "产品报警", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsProductAlarm bsProductAlarm) {
        List<BsProductAlarm> list = bsProductAlarmService.selectBsProductAlarmList(bsProductAlarm);
        ExcelUtil<BsProductAlarm> util = new ExcelUtil<BsProductAlarm>(BsProductAlarm.class);
        util.exportExcel(response, list, "产品报警数据");
    }

    @ApiOperation("获取产品报警详细信息")
    @PreAuthorize("@ss.hasPermi('business:product_alarm:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsProductAlarmService.selectBsProductAlarmById(id));
    }

    @ApiOperation("新增产品报警")
    @PreAuthorize("@ss.hasPermi('business:product_alarm:add')")
    @Log(title = "产品报警", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsProductAlarm bsProductAlarm) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductAlarm.setCreateBy(username);
        bsProductAlarm.setCreateTime(nowDate);
        bsProductAlarm.setUpdateBy(username);
        bsProductAlarm.setUpdateTime(nowDate);
        return toAjax(bsProductAlarmService.insertBsProductAlarm(bsProductAlarm));
    }

    @ApiOperation("批量新增产品报警")
    @PreAuthorize("@ss.hasPermi('business:product_alarm:add')")
    @Log(title = "产品报警", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsProductAlarm> bsProductAlarmList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductAlarmList).forEach(bsProductAlarm -> {
            bsProductAlarm.setCreateBy(username);
            bsProductAlarm.setCreateTime(nowDate);
            bsProductAlarm.setUpdateBy(username);
            bsProductAlarm.setUpdateTime(nowDate);
        });
        return toAjax(bsProductAlarmService.insertBsProductAlarmBatch(bsProductAlarmList));
    }

    @ApiOperation("修改产品报警")
    @PreAuthorize("@ss.hasPermi('business:product_alarm:edit')")
    @Log(title = "产品报警", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsProductAlarm bsProductAlarm) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductAlarm.setUpdateBy(username);
        bsProductAlarm.setUpdateTime(nowDate);
        return toAjax(bsProductAlarmService.updateBsProductAlarm(bsProductAlarm));
    }

    @ApiOperation("批量修改产品报警")
    @PreAuthorize("@ss.hasPermi('business:product_alarm:edit')")
    @Log(title = "产品报警", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsProductAlarm> bsProductAlarmList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductAlarmList).forEach(bsProductAlarm -> {
            bsProductAlarm.setUpdateBy(username);
            bsProductAlarm.setUpdateTime(nowDate);
        });
        return toAjax(bsProductAlarmService.updateBsProductAlarmBatch(bsProductAlarmList));
    }

    @ApiOperation("删除产品报警")
    @PreAuthorize("@ss.hasPermi('business:product_alarm:remove')")
    @Log(title = "产品报警", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsProductAlarmService.deleteBsProductAlarmByIds(ids));
    }
}
