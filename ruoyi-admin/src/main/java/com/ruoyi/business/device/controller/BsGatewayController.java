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
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 网关管理Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "网关管理")
@RestController
@RequestMapping("/business/gateway")
public class BsGatewayController extends BaseController {
    @Resource
    private IBsGatewayService bsGatewayService;

    @ApiOperation("查询网关管理列表")
    @PreAuthorize("@ss.hasPermi('business:gateway:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsGateway bsGateway) {
        startPage();
        List<BsGateway> list = bsGatewayService.selectBsGatewayList(bsGateway);
        return getDataTable(list);
    }

    @ApiOperation("导出网关管理列表")
    @PreAuthorize("@ss.hasPermi('business:gateway:export')")
    @Log(title = "网关管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsGateway bsGateway) {
        List<BsGateway> list = bsGatewayService.selectBsGatewayList(bsGateway);
        ExcelUtil<BsGateway> util = new ExcelUtil<BsGateway>(BsGateway.class);
        util.exportExcel(response, list, "网关管理数据");
    }

    @ApiOperation("获取网关管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:gateway:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsGatewayService.selectBsGatewayById(id));
    }

    @ApiOperation("新增网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:add')")
    @Log(title = "网关管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsGateway bsGateway) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsGateway.setCreateBy(username);
        bsGateway.setCreateTime(nowDate);
        bsGateway.setUpdateBy(username);
        bsGateway.setUpdateTime(nowDate);
        return toAjax(bsGatewayService.insertBsGateway(bsGateway));
    }

    @ApiOperation("批量新增网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:add')")
    @Log(title = "网关管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsGateway> bsGatewayList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsGatewayList).forEach(bsGateway -> {
            bsGateway.setCreateBy(username);
            bsGateway.setCreateTime(nowDate);
            bsGateway.setUpdateBy(username);
            bsGateway.setUpdateTime(nowDate);
        });
        return toAjax(bsGatewayService.insertBsGatewayBatch(bsGatewayList));
    }

    @ApiOperation("修改网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:edit')")
    @Log(title = "网关管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsGateway bsGateway) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsGateway.setUpdateBy(username);
        bsGateway.setUpdateTime(nowDate);
        return toAjax(bsGatewayService.updateBsGateway(bsGateway));
    }

    @ApiOperation("批量修改网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:edit')")
    @Log(title = "网关管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsGateway> bsGatewayList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsGatewayList).forEach(bsGateway -> {
            bsGateway.setUpdateBy(username);
            bsGateway.setUpdateTime(nowDate);
        });
        return toAjax(bsGatewayService.updateBsGatewayBatch(bsGatewayList));
    }

    @ApiOperation("删除网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:remove')")
    @Log(title = "网关管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsGatewayService.deleteBsGatewayByIds(ids));
    }
}
