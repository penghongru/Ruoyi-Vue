package com.ruoyi.basic.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.basic.domain.DeliveryArea;
import com.ruoyi.basic.service.IDeliveryAreaService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 送货区域Controller
 * 
 * @author hongru
 * @date 2023-11-30
 */
@RestController
@RequestMapping("/basic/delivery_area")
public class DeliveryAreaController extends BaseController {
    @Resource
    private IDeliveryAreaService deliveryAreaService;

    /**
     * 查询送货区域列表
     */
    @PreAuthorize("@ss.hasPermi('basic:delivery_area:list')")
    @GetMapping("/list")
    public TableDataInfo list(DeliveryArea deliveryArea) {
        startPage();
        List<DeliveryArea> list = deliveryAreaService.selectDeliveryAreaList(deliveryArea);
        return getDataTable(list);
    }

    /**
     * 导出送货区域列表
     */
    @PreAuthorize("@ss.hasPermi('basic:delivery_area:export')")
    @Log(title = "送货区域", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DeliveryArea deliveryArea) {
        List<DeliveryArea> list = deliveryAreaService.selectDeliveryAreaList(deliveryArea);
        ExcelUtil<DeliveryArea> util = new ExcelUtil<DeliveryArea>(DeliveryArea.class);
        util.exportExcel(response, list, "送货区域数据");
    }

    /**
     * 获取送货区域详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:delivery_area:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(deliveryAreaService.selectDeliveryAreaById(id));
    }

    /**
     * 新增送货区域
     */
    @PreAuthorize("@ss.hasPermi('basic:delivery_area:add')")
    @Log(title = "送货区域", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DeliveryArea deliveryArea) {
        return toAjax(deliveryAreaService.insertDeliveryArea(deliveryArea));
    }

    /**
     * 修改送货区域
     */
    @PreAuthorize("@ss.hasPermi('basic:delivery_area:edit')")
    @Log(title = "送货区域", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DeliveryArea deliveryArea) {
        return toAjax(deliveryAreaService.updateDeliveryArea(deliveryArea));
    }

    /**
     * 删除送货区域
     */
    @PreAuthorize("@ss.hasPermi('basic:delivery_area:remove')")
    @Log(title = "送货区域", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(deliveryAreaService.deleteDeliveryAreaByIds(ids));
    }
}
