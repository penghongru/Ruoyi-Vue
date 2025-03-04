package com.ruoyi.transport.controller;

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
import com.ruoyi.transport.domain.Port;
import com.ruoyi.transport.service.IPortService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 港口管理Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "港口管理")
@RestController
@RequestMapping("/transport/port")
public class PortController extends BaseController {
    @Resource
    private IPortService portService;

    @ApiOperation("查询港口管理列表")
    @PreAuthorize("@ss.hasPermi('transport:port:list')")
    @GetMapping("/list")
    public TableDataInfo list(Port port) {
        startPage();
        List<Port> list = portService.selectPortList(port);
        return getDataTable(list);
    }

    @ApiOperation("导出港口管理列表")
    @PreAuthorize("@ss.hasPermi('transport:port:export')")
    @Log(title = "港口管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Port port) {
        List<Port> list = portService.selectPortList(port);
        ExcelUtil<Port> util = new ExcelUtil<Port>(Port.class);
        util.exportExcel(response, list, "港口管理数据");
    }

    @ApiOperation("获取港口管理详细信息")
    @PreAuthorize("@ss.hasPermi('transport:port:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(portService.selectPortById(id));
    }

    @ApiOperation("新增港口管理")
    @PreAuthorize("@ss.hasPermi('transport:port:add')")
    @Log(title = "港口管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Port port) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        port.setCreateBy(username);
        port.setCreateTime(nowDate);
        port.setUpdateBy(username);
        port.setUpdateTime(nowDate);
        return toAjax(portService.insertPort(port));
    }

    @ApiOperation("批量新增港口管理")
    @PreAuthorize("@ss.hasPermi('transport:port:add')")
    @Log(title = "港口管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Port> portList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(portList).forEach(port -> {
            port.setCreateBy(username);
            port.setCreateTime(nowDate);
            port.setUpdateBy(username);
            port.setUpdateTime(nowDate);
        });
        return toAjax(portService.insertPortBatch(portList));
    }

    @ApiOperation("修改港口管理")
    @PreAuthorize("@ss.hasPermi('transport:port:edit')")
    @Log(title = "港口管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Port port) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        port.setUpdateBy(username);
        port.setUpdateTime(nowDate);
        return toAjax(portService.updatePort(port));
    }

    @ApiOperation("批量修改港口管理")
    @PreAuthorize("@ss.hasPermi('transport:port:edit')")
    @Log(title = "港口管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Port> portList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(portList).forEach(port -> {
            port.setUpdateBy(username);
            port.setUpdateTime(nowDate);
        });
        return toAjax(portService.updatePortBatch(portList));
    }

    @ApiOperation("删除港口管理")
    @PreAuthorize("@ss.hasPermi('transport:port:remove')")
    @Log(title = "港口管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(portService.deletePortByIds(ids));
    }
}
