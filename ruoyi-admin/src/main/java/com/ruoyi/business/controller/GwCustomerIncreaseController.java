package com.ruoyi.business.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.google.common.collect.ImmutableMap;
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
import com.ruoyi.business.domain.GwCustomerIncrease;
import com.ruoyi.business.service.IGwCustomerIncreaseService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 会员增长Controller
 *
 * @author hongru
 * @date 2024-07-08
 */
@Api(tags = "会员增长")
@RestController
@RequestMapping("/business/increase")
public class GwCustomerIncreaseController extends BaseController {
    @Resource
    private IGwCustomerIncreaseService gwCustomerIncreaseService;

    @ApiOperation("查询会员增长列表")
    @PreAuthorize("@ss.hasPermi('business:increase:list')")
    @GetMapping("/list")
    public TableDataInfo list(GwCustomerIncrease gwCustomerIncrease) {
        startPage();
        List<GwCustomerIncrease> list = gwCustomerIncreaseService.selectGwCustomerIncreaseList(gwCustomerIncrease);
        return getDataTable(list, ImmutableMap.of("increaseTotal", gwCustomerIncreaseService.sumIncreaseTotal(gwCustomerIncrease)));
    }

    @ApiOperation("导出会员增长列表")
    @PreAuthorize("@ss.hasPermi('business:increase:export')")
    @Log(title = "会员增长", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GwCustomerIncrease gwCustomerIncrease) {
        List<GwCustomerIncrease> list = gwCustomerIncreaseService.selectGwCustomerIncreaseList(gwCustomerIncrease);
        ExcelUtil<GwCustomerIncrease> util = new ExcelUtil<GwCustomerIncrease>(GwCustomerIncrease.class);
        util.exportExcel(response, list, "会员增长数据");
    }

    @ApiOperation("获取会员增长详细信息")
    @PreAuthorize("@ss.hasPermi('business:increase:query')")
    @GetMapping(value = "/{customerIncreaseId}")
    public AjaxResult getInfo(@PathVariable("customerIncreaseId") Long customerIncreaseId) {
        return success(gwCustomerIncreaseService.selectGwCustomerIncreaseByCustomerIncreaseId(customerIncreaseId));
    }

    @ApiOperation("新增会员增长")
    @PreAuthorize("@ss.hasPermi('business:increase:add')")
    @Log(title = "会员增长", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GwCustomerIncrease gwCustomerIncrease) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwCustomerIncrease.setCreateBy(username);
        gwCustomerIncrease.setCreateTime(nowDate);
        gwCustomerIncrease.setUpdateBy(username);
        gwCustomerIncrease.setUpdateTime(nowDate);
        return toAjax(gwCustomerIncreaseService.insertGwCustomerIncrease(gwCustomerIncrease));
    }

    @ApiOperation("批量新增会员增长")
    @PreAuthorize("@ss.hasPermi('business:increase:add')")
    @Log(title = "会员增长", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<GwCustomerIncrease> gwCustomerIncreaseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwCustomerIncreaseList).forEach(gwCustomerIncrease -> {
            gwCustomerIncrease.setCreateBy(username);
            gwCustomerIncrease.setCreateTime(nowDate);
            gwCustomerIncrease.setUpdateBy(username);
            gwCustomerIncrease.setUpdateTime(nowDate);
        });
        return toAjax(gwCustomerIncreaseService.insertGwCustomerIncreaseBatch(gwCustomerIncreaseList));
    }

    @ApiOperation("修改会员增长")
    @PreAuthorize("@ss.hasPermi('business:increase:edit')")
    @Log(title = "会员增长", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GwCustomerIncrease gwCustomerIncrease) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwCustomerIncrease.setUpdateBy(username);
        gwCustomerIncrease.setUpdateTime(nowDate);
        return toAjax(gwCustomerIncreaseService.updateGwCustomerIncrease(gwCustomerIncrease));
    }

    @ApiOperation("批量修改会员增长")
    @PreAuthorize("@ss.hasPermi('business:increase:edit')")
    @Log(title = "会员增长", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<GwCustomerIncrease> gwCustomerIncreaseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwCustomerIncreaseList).forEach(gwCustomerIncrease -> {
            gwCustomerIncrease.setUpdateBy(username);
            gwCustomerIncrease.setUpdateTime(nowDate);
        });
        return toAjax(gwCustomerIncreaseService.updateGwCustomerIncreaseBatch(gwCustomerIncreaseList));
    }

    @ApiOperation("删除会员增长")
    @PreAuthorize("@ss.hasPermi('business:increase:remove')")
    @Log(title = "会员增长", businessType = BusinessType.DELETE)
    @DeleteMapping("/{customerIncreaseIds}")
    public AjaxResult remove(@PathVariable Long[] customerIncreaseIds) {
        return toAjax(gwCustomerIncreaseService.deleteGwCustomerIncreaseByCustomerIncreaseIds(customerIncreaseIds));
    }
}
