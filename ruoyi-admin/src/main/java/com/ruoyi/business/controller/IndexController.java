package com.ruoyi.business.controller;

import com.ruoyi.business.service.IndexService;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RequestMapping("/index")
@RestController
public class IndexController {
    @Resource
    private IndexService indexService;

    @GetMapping("/info")
    public AjaxResult info() {
        AjaxResult result = AjaxResult.success();
        result.put("totalReceive", indexService.statisticTotalReceive());
        result.put("todayReceive", indexService.statisticTodayReceive());
        result.put("businessData", indexService.statisticBusiness());
        result.put("recordData", indexService.statisticRecord());
        return result;
    }
}
