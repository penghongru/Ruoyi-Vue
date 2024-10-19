package com.ruoyi.business.controller;

import com.ruoyi.business.service.PrintService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Api(tags = "打印控制器")
@RequestMapping("/label/print")
@RestController
public class PrintController {
    @Resource
    private PrintService printService;

    @ApiOperation("获取入库记录标签图片")
    @GetMapping("/img/generate/{recordId}")
    public AjaxResult generateImg(@PathVariable("recordId") Long recordId) {
        return printService.generateImg(recordId);
    }




}
