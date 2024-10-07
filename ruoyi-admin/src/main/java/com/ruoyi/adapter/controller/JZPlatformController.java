package com.ruoyi.adapter.controller;

import com.google.common.collect.ImmutableMap;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.ruoyi.adapter.domail.jz.GatherListQuery;
import com.ruoyi.adapter.domail.jz.WeightReportParam;
import com.ruoyi.adapter.service.JZPlatformService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

@Api(tags = "江浙平台")
@RestController
@RequestMapping("/platform/jz")
public class JZPlatformController {
    @Resource
    private JZPlatformService jzPlatformService;

    @ApiOperation("获取参数字典")
    @GetMapping("/dict/data")
    public AjaxResult getTypes() {
        return AjaxResult.success(ImmutableMap.of(
                "产生去向", ImmutableMap.of(
                        "贮存入库", "1",
                        "立产立清转移", "2",
                        "立产立清自处置", "3"
                ),
                "形态", ImmutableMap.of(
                        "半固态", "SS",
                        "气态", "G",
                        "液态", "L",
                        "固态", "S"
                ),
                "容器/包装类型", ImmutableMap.of(
                        "袋", "0",
                        "桶", "1",
                        "罐", "2",
                        "其他", "3"
                ),
                "终端类型", ImmutableMap.of(
                        "电脑端", "1",
                        "移动端", "2",
                        "电子磅秤", "3"
                )
        ));
    }

    @ApiOperation("刷新平台配置")
    @GetMapping("/refresh")
    public AjaxResult refreshConfig() {
        jzPlatformService.init();
        return AjaxResult.success();
    }

    @ApiOperation("获取台账列表")
    @PostMapping("/gather/list")
    public AjaxResult getGatherList(GatherListQuery query) throws UnirestException {
        return AjaxResult.success(jzPlatformService.getGatherList(query));
    }

    @ApiOperation("上报称重数据")
    @PostMapping("/weight/report")
    public AjaxResult reportWeight(@RequestBody WeightReportParam data) {
        return AjaxResult.success(Optional.ofNullable(data)
                .map(WeightReportParam::getReportList)
                .orElse(new ArrayList<>())
                .stream()
                .map(jzPlatformService::weightReport)
                .collect(Collectors.toList()));
    }


}
