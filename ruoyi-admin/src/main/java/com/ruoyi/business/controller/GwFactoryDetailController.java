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
import com.ruoyi.business.domain.GwFactoryDetail;
import com.ruoyi.business.service.IGwFactoryDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 工厂明细Controller
 *
 * @author hongru
 * @date 2024-12-03
 */
@Api(tags = "工厂明细")
@RestController
@RequestMapping("/business/factory_detail")
public class GwFactoryDetailController extends BaseController {
    @Resource
    private IGwFactoryDetailService gwFactoryDetailService;

    @ApiOperation("查询工厂明细列表")
    @PreAuthorize("@ss.hasPermi('business:factory_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(GwFactoryDetail gwFactoryDetail) {
        startPage();
        List<GwFactoryDetail> list = gwFactoryDetailService.selectGwFactoryDetailList(gwFactoryDetail);
        return getDataTable(list, gwFactoryDetailService.sumTotal(gwFactoryDetail));
    }

    @ApiOperation("导出工厂明细列表")
    @PreAuthorize("@ss.hasPermi('business:factory_detail:export')")
    @Log(title = "工厂明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GwFactoryDetail gwFactoryDetail) {
        List<GwFactoryDetail> list = gwFactoryDetailService.selectGwFactoryDetailList(gwFactoryDetail);
        ExcelUtil<GwFactoryDetail> util = new ExcelUtil<GwFactoryDetail>(GwFactoryDetail.class);
        util.exportExcel(response, list, "工厂明细数据");
    }

    @ApiOperation("获取工厂明细详细信息")
    @PreAuthorize("@ss.hasPermi('business:factory_detail:query')")
    @GetMapping(value = "/{storageId}")
    public AjaxResult getInfo(@PathVariable("storageId") Long storageId) {
        return success(gwFactoryDetailService.selectGwFactoryDetailByStorageId(storageId));
    }

    @ApiOperation("新增工厂明细")
    @PreAuthorize("@ss.hasPermi('business:factory_detail:add')")
    @Log(title = "工厂明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GwFactoryDetail gwFactoryDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwFactoryDetail.setCreateBy(username);
        gwFactoryDetail.setCreateTime(nowDate);
        gwFactoryDetail.setUpdateBy(username);
        gwFactoryDetail.setUpdateTime(nowDate);
        return toAjax(gwFactoryDetailService.insertGwFactoryDetail(gwFactoryDetail));
    }

    @ApiOperation("批量新增工厂明细")
    @PreAuthorize("@ss.hasPermi('business:factory_detail:add')")
    @Log(title = "工厂明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<GwFactoryDetail> gwFactoryDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwFactoryDetailList).forEach(gwFactoryDetail -> {
            gwFactoryDetail.setCreateBy(username);
            gwFactoryDetail.setCreateTime(nowDate);
            gwFactoryDetail.setUpdateBy(username);
            gwFactoryDetail.setUpdateTime(nowDate);
        });
        return toAjax(gwFactoryDetailService.insertGwFactoryDetailBatch(gwFactoryDetailList));
    }

    @ApiOperation("修改工厂明细")
    @PreAuthorize("@ss.hasPermi('business:factory_detail:edit')")
    @Log(title = "工厂明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GwFactoryDetail gwFactoryDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwFactoryDetail.setUpdateBy(username);
        gwFactoryDetail.setUpdateTime(nowDate);
        return toAjax(gwFactoryDetailService.updateGwFactoryDetail(gwFactoryDetail));
    }

    @ApiOperation("批量修改工厂明细")
    @PreAuthorize("@ss.hasPermi('business:factory_detail:edit')")
    @Log(title = "工厂明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<GwFactoryDetail> gwFactoryDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwFactoryDetailList).forEach(gwFactoryDetail -> {
            gwFactoryDetail.setUpdateBy(username);
            gwFactoryDetail.setUpdateTime(nowDate);
        });
        return toAjax(gwFactoryDetailService.updateGwFactoryDetailBatch(gwFactoryDetailList));
    }

    @ApiOperation("删除工厂明细")
    @PreAuthorize("@ss.hasPermi('business:factory_detail:remove')")
    @Log(title = "工厂明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{storageIds}")
    public AjaxResult remove(@PathVariable Long[] storageIds) {
        return toAjax(gwFactoryDetailService.deleteGwFactoryDetailByStorageIds(storageIds));
    }
}
