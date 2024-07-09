package com.ruoyi.distribution.controller;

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
import com.ruoyi.distribution.domain.DistributionSettle;
import com.ruoyi.distribution.service.IDistributionSettleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 配货设置Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "配货设置")
@RestController
@RequestMapping("/distribution/distribution_settle")
public class DistributionSettleController extends BaseController {
    @Resource
    private IDistributionSettleService distributionSettleService;

    @ApiOperation("查询配货设置列表")
    @PreAuthorize("@ss.hasPermi('distribution:distribution_settle:list')")
    @GetMapping("/list")
    public TableDataInfo list(DistributionSettle distributionSettle) {
        startPage();
        List<DistributionSettle> list = distributionSettleService.selectDistributionSettleList(distributionSettle);
        return getDataTable(list);
    }

    @ApiOperation("导出配货设置列表")
    @PreAuthorize("@ss.hasPermi('distribution:distribution_settle:export')")
    @Log(title = "配货设置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DistributionSettle distributionSettle) {
        List<DistributionSettle> list = distributionSettleService.selectDistributionSettleList(distributionSettle);
        ExcelUtil<DistributionSettle> util = new ExcelUtil<DistributionSettle>(DistributionSettle.class);
        util.exportExcel(response, list, "配货设置数据");
    }

    @ApiOperation("获取配货设置详细信息")
    @PreAuthorize("@ss.hasPermi('distribution:distribution_settle:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(distributionSettleService.selectDistributionSettleById(id));
    }

    @ApiOperation("新增配货设置")
    @PreAuthorize("@ss.hasPermi('distribution:distribution_settle:add')")
    @Log(title = "配货设置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DistributionSettle distributionSettle) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        distributionSettle.setCreateBy(username);
        distributionSettle.setCreateTime(nowDate);
        distributionSettle.setUpdateBy(username);
        distributionSettle.setUpdateTime(nowDate);
        return toAjax(distributionSettleService.insertDistributionSettle(distributionSettle));
    }

    @ApiOperation("批量新增配货设置")
    @PreAuthorize("@ss.hasPermi('distribution:distribution_settle:add')")
    @Log(title = "配货设置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<DistributionSettle> distributionSettleList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(distributionSettleList).forEach(distributionSettle -> {
            distributionSettle.setCreateBy(username);
            distributionSettle.setCreateTime(nowDate);
            distributionSettle.setUpdateBy(username);
            distributionSettle.setUpdateTime(nowDate);
        });
        return toAjax(distributionSettleService.insertDistributionSettleBatch(distributionSettleList));
    }

    @ApiOperation("修改配货设置")
    @PreAuthorize("@ss.hasPermi('distribution:distribution_settle:edit')")
    @Log(title = "配货设置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DistributionSettle distributionSettle) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        distributionSettle.setUpdateBy(username);
        distributionSettle.setUpdateTime(nowDate);
        return toAjax(distributionSettleService.updateDistributionSettle(distributionSettle));
    }

    @ApiOperation("批量修改配货设置")
    @PreAuthorize("@ss.hasPermi('distribution:distribution_settle:edit')")
    @Log(title = "配货设置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<DistributionSettle> distributionSettleList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(distributionSettleList).forEach(distributionSettle -> {
            distributionSettle.setUpdateBy(username);
            distributionSettle.setUpdateTime(nowDate);
        });
        return toAjax(distributionSettleService.updateDistributionSettleBatch(distributionSettleList));
    }

    @ApiOperation("删除配货设置")
    @PreAuthorize("@ss.hasPermi('distribution:distribution_settle:remove')")
    @Log(title = "配货设置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(distributionSettleService.deleteDistributionSettleByIds(ids));
    }
}
