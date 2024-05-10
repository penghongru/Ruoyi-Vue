package com.ruoyi.business.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.business.domain.request.body.ContainerStatusBatch;
import com.ruoyi.business.utils.FeeTemplateLoader;
import com.ruoyi.business.domain.*;
import com.ruoyi.business.domain.request.body.ContainerQuery;
import com.ruoyi.business.domain.request.body.ContainerWrapper;
import com.ruoyi.business.service.IContainerService;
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
 * 集装箱Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "集装箱")
@RestController
@RequestMapping("/business/container")
public class ContainerController extends BaseController {
    @Resource
    private IContainerService containerService;

    @ApiOperation("批量修改集装箱状态")
    @PostMapping("/status/batch")
    public AjaxResult updateContainerStatusBatch(@RequestBody ContainerStatusBatch status) {
        return AjaxResult.success(containerService.updateContainerStatusBatch(status));
    }

    @ApiOperation("获取运输费用模版")
    @GetMapping("/feeInfo/template")
    public AjaxResult getFeeInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateLoader.containerTemplate(), new TypeReference<Map>() {
        }));
    }

    @ApiOperation("获取集装箱关联的采购单信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/purchase/{containerId}")
    public TableDataInfo getPurchase(@PathVariable("containerId") Long containerId) {
        startPage();
        List<PurchaseOrder> list = containerService.selectPurchaseOrderByContainerId(containerId);
        return getDataTable(list);
    }

    @ApiOperation("获取集装箱关联的运输信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/transport/{containerId}")
    public TableDataInfo getTransport(@PathVariable("containerId") Long containerId) {
        startPage();
        List<Transport> list = containerService.selectTransportByContainerId(containerId);
        return getDataTable(list);
    }

    @ApiOperation("获取集装箱关联的质量信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/quality/{containerId}")
    public TableDataInfo getQuality(@PathVariable("containerId") Long containerId) {
        startPage();
        List<Quality> list = containerService.selectQualityByContainerId(containerId);
        return getDataTable(list);
    }

    @ApiOperation("获取集装箱关联的磅重信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/pound/{containerId}")
    public TableDataInfo getPound(@PathVariable("containerId") Long containerId) {
        startPage();
        List<Pound> list = containerService.selectPoundByContainerId(containerId);
        return getDataTable(list);
    }

    @ApiOperation("获取集装箱关联的入库单信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/storage/{containerId}")
    public TableDataInfo getStorageOrder(@PathVariable("containerId") Long containerId) {
        startPage();
        List<StorageOrder> list = containerService.selectStorageOrderByContainerId(containerId);
        return getDataTable(list);
    }

    @ApiOperation("获取集装箱关联的出库单信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/outbound/{containerId}")
    public TableDataInfo getOutbound(@PathVariable("containerId") Long containerId) {
        startPage();
        List<OutboundOrder> list = containerService.selectOutboundOrderByContainerId(containerId);
        return getDataTable(list);
    }

    @ApiOperation("获取集装箱关联的销售订单信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/sales/{containerId}")
    public TableDataInfo getSalesOrder(@PathVariable("containerId") Long containerId) {
        startPage();
        List<SalesOrder> list = containerService.selectSalesOrderByContainerId(containerId);
        return getDataTable(list);
    }

    /**
     * 查询集装箱列表
     */
    @ApiOperation("查询集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:container:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContainerQuery container) {
        startPage();
        List<Container> list = containerService.selectContainerList(container);
        return getDataTable(list);
    }

    @ApiOperation("导出集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:container:export')")
    @Log(title = "集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContainerQuery container) {
        List<Container> list = containerService.selectContainerList(container);
        ExcelUtil<Container> util = new ExcelUtil<>(Container.class);
        util.exportExcel(response, list, "集装箱数据");
    }

    @ApiOperation("获取集装箱详细信息")
    @PreAuthorize("@ss.hasPermi('business:container:query')")
    @GetMapping(value = "/{containerId}")
    public AjaxResult getInfo(@PathVariable("containerId") Long containerId) {
        return success(containerService.selectContainerByContainerId(containerId));
    }

    @ApiOperation("新增集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:add')")
    @Log(title = "集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContainerWrapper container) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        container.setCreateBy(username);
        container.setCreateTime(nowDate);
        container.setUpdateBy(username);
        container.setUpdateTime(nowDate);
        return toAjax(containerService.insertContainer(container));
    }

    @ApiOperation("批量新增集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:add')")
    @Log(title = "集装箱", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ContainerWrapper> containerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerList).forEach(container -> {
            container.setCreateBy(username);
            container.setCreateTime(nowDate);
            container.setUpdateBy(username);
            container.setUpdateTime(nowDate);
        });
        return toAjax(containerService.insertContainerBatch(containerList));
    }

    @ApiOperation("修改集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:edit')")
    @Log(title = "集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContainerWrapper container) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        container.setUpdateBy(username);
        container.setUpdateTime(nowDate);
        return toAjax(containerService.updateContainer(container));
    }

    @ApiOperation("批量修改集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:edit')")
    @Log(title = "集装箱", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ContainerWrapper> containerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerList).forEach(container -> {
            container.setUpdateBy(username);
            container.setUpdateTime(nowDate);
        });
        return toAjax(containerService.updateContainerBatch(containerList));
    }

    @ApiOperation("删除集装箱")
    @PreAuthorize("@ss.hasPermi('business:container:remove')")
    @Log(title = "集装箱", businessType = BusinessType.DELETE)
    @DeleteMapping("/{containerIds}")
    public AjaxResult remove(@PathVariable Long[] containerIds) {
        return toAjax(containerService.deleteContainerByContainerIds(containerIds));
    }
}
