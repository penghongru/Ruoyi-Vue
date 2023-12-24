package com.ruoyi.transport.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.domain.ContainerExport;
import com.ruoyi.transport.service.IContainerService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 集装箱Controller
 *
 * @author hongru
 * @date 2023-12-21
 */
@RestController
@RequestMapping("/transport/package")
public class ContainerController extends BaseController {
    @Resource
    private IContainerService containerService;

    /**
     * 查询集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('transport:package:list')")
    @GetMapping("/list")
    public TableDataInfo list(Container container) {
        startPage();
        List<Container> list = containerService.selectContainerList(container);
        return getDataTableWrapper(list, v -> containerService.wrapper(v));
    }

    /**
     * 导出集装箱列表
     */
    @PreAuthorize("@ss.hasPermi('transport:package:export')")
    @Log(title = "集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Container container) {
        List<ContainerExport> exports = StreamUtil.listStream(containerService.selectContainerList(container))
                .map(containerService::wrapper)
                .map(wrapper -> {
                    ContainerExport export = new ContainerExport();
                    BeanUtils.copyBeanProp(export,wrapper);
                    if (Objects.nonNull(wrapper.getParentContainerInfo())) {
                        export.setParent(wrapper.getParentContainerInfo().getNum());
                    }
                    if (Objects.nonNull(wrapper.getSeaTransportInfo())) {
                        export.setSeatTransport(wrapper.getSeaTransportInfo().getVoyage());
                    }
                    if (Objects.nonNull(wrapper.getProductInfo())) {
                        export.setProduct(wrapper.getProductInfo().getName());
                    }
                    if (Objects.nonNull(wrapper.getOutboundInfo())) {
                        export.setOutbound(wrapper.getOutboundInfo().getNum());
                    }
                    if (Objects.nonNull(wrapper.getPackagePrincipalInfo())) {
                        export.setPackagePrincipalName(wrapper.getPackagePrincipalInfo().getUserName());
                    }
                    if (Objects.nonNull(wrapper.getInspectPrincipalInfo())) {
                        export.setInspectPrincipalName(wrapper.getInspectPrincipalInfo().getUserName());
                    }
                    if (Objects.nonNull(wrapper.getStartStoreInfo())) {
                        export.setStartStore(wrapper.getStartStoreInfo().getName());
                    }
                    if (Objects.nonNull(wrapper.getStartLandTransportInfo())) {
                        export.setStartLandTransport(wrapper.getStartLandTransportInfo().getNum());
                    }
                    if (Objects.nonNull(wrapper.getStartPortPoundPrincipalInfo())) {
                        export.setStartPortPoundPrincipalName(wrapper.getStartPortPoundPrincipalInfo().getUserName());
                    }
                    if (Objects.nonNull(wrapper.getStartPortInfo())) {
                        export.setStartPort(wrapper.getStartPortInfo().getName());
                    }
                    if (Objects.nonNull(wrapper.getTargetPortInfo())) {
                        export.setTargetPort(wrapper.getTargetPortInfo().getName());
                    }
                    if (Objects.nonNull(wrapper.getTargetPortPoundPrincipalInfo())) {
                        export.setTargetPortPoundPrincipalName(wrapper.getTargetPortPoundPrincipalInfo().getUserName());
                    }
                    if (Objects.nonNull(wrapper.getUnloadPrincipalInfo())) {
                        export.setUnloadPrincipalName(wrapper.getUnloadPrincipalInfo().getUserName());
                    }
                    if (Objects.nonNull(wrapper.getTargetStoreInfo())) {
                        export.setTargetStore(wrapper.getTargetStoreInfo().getName());
                    }
                    if (Objects.nonNull(wrapper.getTargetLandTransportInfo())) {
                        export.setTargetLandTransport(wrapper.getTargetLandTransportInfo().getNum());
                    }
                    if (Objects.nonNull(wrapper.getStorageInfo())) {
                        export.setStorage(wrapper.getStorageInfo().getNum());
                    }
                    return export;
                }).collect(Collectors.toList());
        ExcelUtil<ContainerExport> util = new ExcelUtil<>(ContainerExport.class);
        util.exportExcel(response, exports, "集装箱数据");
    }

    /**
     * 获取集装箱详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:package:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(containerService.wrapper(containerService.selectContainerById(id)));
    }

    /**
     * 导入
     */
    @PreAuthorize("@ss.hasPermi('store:storage:add')")
    @Log(title = "导入", businessType = BusinessType.INSERT)
    @PostMapping("/import")
    public AjaxResult importInfo(@RequestBody List<Map<String,String>> importInfo) {
        return AjaxResult.success(containerService.importContainer(importInfo));
    }

    /**
     * 新增集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:package:add')")
    @Log(title = "集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Container container) {
        return AjaxResult.success(containerService.insertContainer(container));
    }

    /**
     * 修改集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:package:edit')")
    @Log(title = "集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Container container) {
        return AjaxResult.success(containerService.updateContainer(container));
    }

    /**
     * 删除集装箱
     */
    @PreAuthorize("@ss.hasPermi('transport:package:remove')")
    @Log(title = "集装箱", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(containerService.deleteContainerByIds(ids));
    }
}
