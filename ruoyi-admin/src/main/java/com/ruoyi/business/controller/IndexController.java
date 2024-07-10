package com.ruoyi.business.controller;

import com.ruoyi.business.service.IndexService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
