package com.ruoyi.business.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.Transport;
import com.ruoyi.business.domain.request.body.TransportWrapper;
import com.ruoyi.business.service.ITransportService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 运输Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "运输")
@RestController
@RequestMapping("/business/transport")
public class TransportController extends BaseController {
    @Resource
    private ITransportService transportService;

    @ApiOperation("获取运输费用模版")
    @GetMapping("/feeInfo/template")
    public AjaxResult getFeeInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateConfig.transportTemplate(), new TypeReference<List<Map>>() {
        }));
    }

    @ApiOperation("删除运输关联的集装箱")
    @PostMapping("/container/delete/{transportId}/{containerIds}")
    public AjaxResult deleteContainer(@PathVariable("transportId") Long transportId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(transportService.deleteContainer(transportId, containerIds));
    }

    @ApiOperation("添加运输关联的集装箱")
    @PostMapping("/container/add/{transportId}/{containerIds}")
    public AjaxResult addContainer(@PathVariable("transportId") Long transportId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(transportService.addContainer(transportId, containerIds));
    }

    /**
     * 查询运输列表
     */
    @PreAuthorize("@ss.hasPermi('business:transport:list')")
    @GetMapping("/list")
    public TableDataInfo list(Transport transport) {
        startPage();
        List<Transport> list = transportService.selectTransportList(transport);
        return getDataTable(list);
    }

    @ApiOperation("导出运输列表")
    @PreAuthorize("@ss.hasPermi('business:transport:export')")
    @Log(title = "运输", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Transport transport) {
        List<Transport> list = transportService.selectTransportList(transport);
        ExcelUtil<Transport> util = new ExcelUtil<>(Transport.class);
        util.exportExcel(response, list, "运输数据");
    }

    @ApiOperation("获取运输详细信息")
    @PreAuthorize("@ss.hasPermi('business:transport:query')")
    @GetMapping(value = "/{transportId}")
    public AjaxResult getInfo(@PathVariable("transportId") Long transportId) {
        return success(transportService.selectTransportByTransportId(transportId));
    }

    @ApiOperation("新增运输")
    @PreAuthorize("@ss.hasPermi('business:transport:add')")
    @Log(title = "运输", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TransportWrapper transport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        transport.setCreateBy(username);
        transport.setCreateTime(nowDate);
        transport.setUpdateBy(username);
        transport.setUpdateTime(nowDate);
        return toAjax(transportService.insertTransport(transport));
    }

    @ApiOperation("批量新增运输")
    @PreAuthorize("@ss.hasPermi('business:transport:add')")
    @Log(title = "运输", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<TransportWrapper> transportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(transportList).forEach(transport -> {
            transport.setCreateBy(username);
            transport.setCreateTime(nowDate);
            transport.setUpdateBy(username);
            transport.setUpdateTime(nowDate);
        });
        return toAjax(transportService.insertTransportBatch(transportList));
    }

    @ApiOperation("修改运输")
    @PreAuthorize("@ss.hasPermi('business:transport:edit')")
    @Log(title = "运输", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TransportWrapper transport) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        transport.setUpdateBy(username);
        transport.setUpdateTime(nowDate);
        return toAjax(transportService.updateTransport(transport));
    }

    @ApiOperation("批量修改运输")
    @PreAuthorize("@ss.hasPermi('business:transport:edit')")
    @Log(title = "运输", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<TransportWrapper> transportList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(transportList).forEach(transport -> {
            transport.setUpdateBy(username);
            transport.setUpdateTime(nowDate);
        });
        return toAjax(transportService.updateTransportBatch(transportList));
    }

    @ApiOperation("删除运输")
    @PreAuthorize("@ss.hasPermi('business:transport:remove')")
    @Log(title = "运输", businessType = BusinessType.DELETE)
    @DeleteMapping("/{transportIds}")
    public AjaxResult remove(@PathVariable Long[] transportIds) {
        return toAjax(transportService.deleteTransportByTransportIds(transportIds));
    }
}
