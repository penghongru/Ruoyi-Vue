package com.ruoyi.business.controller;

import com.ruoyi.business.domain.OrderStatisticsQuery;
import com.ruoyi.business.domain.ProductBusinessQuery;
import com.ruoyi.business.service.IndexService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "首页")
@RestController
@RequestMapping("/index")
public class IndexController {
    @Resource
    private IndexService indexService;

    @GetMapping("/statistics")
    public AjaxResult getStatistics() {
        return AjaxResult.success(indexService.statistics());
    }

    @PostMapping("/business/statistics")
    public AjaxResult getBusinessStatistics(@RequestBody ProductBusinessQuery query) {
        return AjaxResult.success(indexService.businessStatistics(query));
    }

    @PostMapping("/order/statistics")
    public AjaxResult getOrderStatistics(@RequestBody OrderStatisticsQuery query) {
        return AjaxResult.success(indexService.orderStatistics(query));
    }

}
