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
import com.ruoyi.distribution.domain.Distribution;
import com.ruoyi.distribution.service.IDistributionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 配货Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "配货")
@RestController
@RequestMapping("/distribution/distribution")
public class DistributionController extends BaseController {
    @Resource
    private IDistributionService distributionService;

    @ApiOperation("查询配货列表")
    @PreAuthorize("@ss.hasPermi('distribution:distribution:list')")
    @GetMapping("/list")
    public TableDataInfo list(Distribution distribution) {
        startPage();
        List<Distribution> list = distributionService.selectDistributionList(distribution);
        return getDataTable(list);
    }

    @ApiOperation("导出配货列表")
    @PreAuthorize("@ss.hasPermi('distribution:distribution:export')")
    @Log(title = "配货", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Distribution distribution) {
        List<Distribution> list = distributionService.selectDistributionList(distribution);
        ExcelUtil<Distribution> util = new ExcelUtil<Distribution>(Distribution.class);
        util.exportExcel(response, list, "配货数据");
    }

    @ApiOperation("获取配货详细信息")
    @PreAuthorize("@ss.hasPermi('distribution:distribution:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(distributionService.selectDistributionById(id));
    }

    @ApiOperation("新增配货")
    @PreAuthorize("@ss.hasPermi('distribution:distribution:add')")
    @Log(title = "配货", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Distribution distribution) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        distribution.setCreateBy(username);
        distribution.setCreateTime(nowDate);
        distribution.setUpdateBy(username);
        distribution.setUpdateTime(nowDate);
        return toAjax(distributionService.insertDistribution(distribution));
    }

    @ApiOperation("批量新增配货")
    @PreAuthorize("@ss.hasPermi('distribution:distribution:add')")
    @Log(title = "配货", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Distribution> distributionList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(distributionList).forEach(distribution -> {
            distribution.setCreateBy(username);
            distribution.setCreateTime(nowDate);
            distribution.setUpdateBy(username);
            distribution.setUpdateTime(nowDate);
        });
        return toAjax(distributionService.insertDistributionBatch(distributionList));
    }

    @ApiOperation("修改配货")
    @PreAuthorize("@ss.hasPermi('distribution:distribution:edit')")
    @Log(title = "配货", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Distribution distribution) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        distribution.setUpdateBy(username);
        distribution.setUpdateTime(nowDate);
        return toAjax(distributionService.updateDistribution(distribution));
    }

    @ApiOperation("批量修改配货")
    @PreAuthorize("@ss.hasPermi('distribution:distribution:edit')")
    @Log(title = "配货", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Distribution> distributionList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(distributionList).forEach(distribution -> {
            distribution.setUpdateBy(username);
            distribution.setUpdateTime(nowDate);
        });
        return toAjax(distributionService.updateDistributionBatch(distributionList));
    }

    @ApiOperation("删除配货")
    @PreAuthorize("@ss.hasPermi('distribution:distribution:remove')")
    @Log(title = "配货", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(distributionService.deleteDistributionByIds(ids));
    }
}
