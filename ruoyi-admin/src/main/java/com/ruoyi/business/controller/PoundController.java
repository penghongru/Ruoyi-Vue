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
import com.ruoyi.business.domain.Pound;
import com.ruoyi.business.service.IPoundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 磅单Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "磅单")
@RestController
@RequestMapping("/business/pound")
public class PoundController extends BaseController {
    @Resource
    private IPoundService poundService;

    @ApiOperation("查询磅单列表")
    @PreAuthorize("@ss.hasPermi('business:pound:list')")
    @GetMapping("/list")
    public TableDataInfo list(Pound pound) {
        startPage();
        List<Pound> list = poundService.selectPoundList(pound);
        return getDataTable(list);
    }

    @ApiOperation("导出磅单列表")
    @PreAuthorize("@ss.hasPermi('business:pound:export')")
    @Log(title = "磅单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Pound pound) {
        List<Pound> list = poundService.selectPoundList(pound);
        ExcelUtil<Pound> util = new ExcelUtil<Pound>(Pound.class);
        util.exportExcel(response, list, "磅单数据");
    }

    @ApiOperation("获取磅单详细信息")
    @PreAuthorize("@ss.hasPermi('business:pound:query')")
    @GetMapping(value = "/{poundId}")
    public AjaxResult getInfo(@PathVariable("poundId") Long poundId) {
        return success(poundService.selectPoundByPoundId(poundId));
    }

    @ApiOperation("新增磅单")
    @PreAuthorize("@ss.hasPermi('business:pound:add')")
    @Log(title = "磅单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Pound pound) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        pound.setCreateBy(username);
        pound.setCreateTime(nowDate);
        pound.setUpdateBy(username);
        pound.setUpdateTime(nowDate);
        return toAjax(poundService.insertPound(pound));
    }

    @ApiOperation("批量新增磅单")
    @PreAuthorize("@ss.hasPermi('business:pound:add')")
    @Log(title = "磅单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Pound> poundList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(poundList).forEach(pound -> {
            pound.setCreateBy(username);
            pound.setCreateTime(nowDate);
            pound.setUpdateBy(username);
            pound.setUpdateTime(nowDate);
        });
        return toAjax(poundService.insertPoundBatch(poundList));
    }

    @ApiOperation("修改磅单")
    @PreAuthorize("@ss.hasPermi('business:pound:edit')")
    @Log(title = "磅单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Pound pound) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        pound.setUpdateBy(username);
        pound.setUpdateTime(nowDate);
        return toAjax(poundService.updatePound(pound));
    }

    @ApiOperation("批量修改磅单")
    @PreAuthorize("@ss.hasPermi('business:pound:edit')")
    @Log(title = "磅单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Pound> poundList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(poundList).forEach(pound -> {
            pound.setUpdateBy(username);
            pound.setUpdateTime(nowDate);
        });
        return toAjax(poundService.updatePoundBatch(poundList));
    }

    @ApiOperation("删除磅单")
    @PreAuthorize("@ss.hasPermi('business:pound:remove')")
    @Log(title = "磅单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{poundIds}")
    public AjaxResult remove(@PathVariable Long[] poundIds) {
        return toAjax(poundService.deletePoundByPoundIds(poundIds));
    }
}
