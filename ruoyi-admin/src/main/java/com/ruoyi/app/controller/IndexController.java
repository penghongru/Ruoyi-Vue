package com.ruoyi.app.controller;

import com.ruoyi.app.service.IIndexService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/app/index")
public class IndexController extends BaseController {

    @Resource
    private IIndexService indexService;

    @GetMapping("/info")
    public AjaxResult info() {
        return AjaxResult.success(indexService.info());
    }

}
