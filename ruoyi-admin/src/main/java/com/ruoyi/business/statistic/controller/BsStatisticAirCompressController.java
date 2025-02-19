package com.ruoyi.business.statistic.controller;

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
import com.ruoyi.business.statistic.domain.BsStatisticAirCompress;
import com.ruoyi.business.statistic.service.IBsStatisticAirCompressService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 压缩空气能耗及质量统计报表Controller
 * 
 * @author hongru
 * @date 2025-02-19
 */
@Api(tags = "压缩空气能耗及质量统计报表")
@RestController
@RequestMapping("/business/statistic_air_compress")
public class BsStatisticAirCompressController extends BaseController {
    @Resource
    private IBsStatisticAirCompressService bsStatisticAirCompressService;

    @ApiOperation("查询压缩空气能耗及质量统计报表列表")
    @PreAuthorize("@ss.hasPermi('business:statistic_air_compress:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsStatisticAirCompress bsStatisticAirCompress) {
        startPage();
        List<BsStatisticAirCompress> list = bsStatisticAirCompressService.selectBsStatisticAirCompressList(bsStatisticAirCompress);
        return getDataTable(list);
    }

    @ApiOperation("导出压缩空气能耗及质量统计报表列表")
    @PreAuthorize("@ss.hasPermi('business:statistic_air_compress:export')")
    @Log(title = "压缩空气能耗及质量统计报表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsStatisticAirCompress bsStatisticAirCompress) {
        List<BsStatisticAirCompress> list = bsStatisticAirCompressService.selectBsStatisticAirCompressList(bsStatisticAirCompress);
        ExcelUtil<BsStatisticAirCompress> util = new ExcelUtil<BsStatisticAirCompress>(BsStatisticAirCompress.class);
        util.exportExcel(response, list, "压缩空气能耗及质量统计报表数据");
    }

    @ApiOperation("获取压缩空气能耗及质量统计报表详细信息")
    @PreAuthorize("@ss.hasPermi('business:statistic_air_compress:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsStatisticAirCompressService.selectBsStatisticAirCompressById(id));
    }

    @ApiOperation("新增压缩空气能耗及质量统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_air_compress:add')")
    @Log(title = "压缩空气能耗及质量统计报表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsStatisticAirCompress bsStatisticAirCompress) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsStatisticAirCompress.setCreateBy(username);
        bsStatisticAirCompress.setCreateTime(nowDate);
        bsStatisticAirCompress.setUpdateBy(username);
        bsStatisticAirCompress.setUpdateTime(nowDate);
        return toAjax(bsStatisticAirCompressService.insertBsStatisticAirCompress(bsStatisticAirCompress));
    }

    @ApiOperation("批量新增压缩空气能耗及质量统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_air_compress:add')")
    @Log(title = "压缩空气能耗及质量统计报表", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsStatisticAirCompress> bsStatisticAirCompressList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsStatisticAirCompressList).forEach(bsStatisticAirCompress -> {
            bsStatisticAirCompress.setCreateBy(username);
            bsStatisticAirCompress.setCreateTime(nowDate);
            bsStatisticAirCompress.setUpdateBy(username);
            bsStatisticAirCompress.setUpdateTime(nowDate);
        });
        return toAjax(bsStatisticAirCompressService.insertBsStatisticAirCompressBatch(bsStatisticAirCompressList));
    }

    @ApiOperation("修改压缩空气能耗及质量统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_air_compress:edit')")
    @Log(title = "压缩空气能耗及质量统计报表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsStatisticAirCompress bsStatisticAirCompress) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsStatisticAirCompress.setUpdateBy(username);
        bsStatisticAirCompress.setUpdateTime(nowDate);
        return toAjax(bsStatisticAirCompressService.updateBsStatisticAirCompress(bsStatisticAirCompress));
    }

    @ApiOperation("批量修改压缩空气能耗及质量统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_air_compress:edit')")
    @Log(title = "压缩空气能耗及质量统计报表", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsStatisticAirCompress> bsStatisticAirCompressList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsStatisticAirCompressList).forEach(bsStatisticAirCompress -> {
            bsStatisticAirCompress.setUpdateBy(username);
            bsStatisticAirCompress.setUpdateTime(nowDate);
        });
        return toAjax(bsStatisticAirCompressService.updateBsStatisticAirCompressBatch(bsStatisticAirCompressList));
    }

    @ApiOperation("删除压缩空气能耗及质量统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_air_compress:remove')")
    @Log(title = "压缩空气能耗及质量统计报表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsStatisticAirCompressService.deleteBsStatisticAirCompressByIds(ids));
    }
}
