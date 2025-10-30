package com.ruoyi.adapter.controller;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.adapter.domail.ah.StorageImport;
import com.ruoyi.adapter.domail.ah.WasteImport;
import com.ruoyi.adapter.domail.ah.WasteSourceImport;
import com.ruoyi.adapter.service.SDPlatformService;
import com.ruoyi.business.domain.Storage;
import com.ruoyi.business.domain.Waste;
import com.ruoyi.business.domain.WasteSource;
import com.ruoyi.business.service.IStorageService;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.File;
import java.nio.file.Files;
import java.util.stream.Collectors;

@Api(tags = "山东平台")
@RestController
@RequestMapping("/platform/sd")
public class SDPlatformController {
    @Resource
    private SDPlatformService sdPlatformService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IWasteSourceService wasteSourceService;
    @Resource
    private IStorageService storageService;


    @ApiOperation("导入危废列表")
    @PostMapping("/waste/import")
    public AjaxResult importWaste(@RequestBody String filePath) throws Exception {
        JSONObject jsonObject = JSONObject.parseObject(filePath);
        String path = jsonObject.getString("filePath");
        String fileUrl = RuoYiConfig.getProfile() + path.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<WasteImport> util = new ExcelUtil<>(WasteImport.class);
        return AjaxResult.success(wasteService.insertWasteBatch(
                StreamUtil.of(util.importExcel(Files.newInputStream(file.toPath())))
                        .map(data -> {
                            Waste target = new Waste();
                            BeanUtils.copyProperties(data, target);
                            target.setFlag("山东");
                            return target;
                        })
                        .collect(Collectors.toList())));
    }


    @ApiOperation("导入产废设施列表")
    @PostMapping("/waste_source/import")
    public AjaxResult importWasteSource(@RequestBody String filePath) throws Exception {
        JSONObject jsonObject = JSONObject.parseObject(filePath);
        String path = jsonObject.getString("filePath");
        String fileUrl = RuoYiConfig.getProfile() + path.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<WasteSourceImport> util = new ExcelUtil<>(WasteSourceImport.class);
        return AjaxResult.success(wasteSourceService.insertWasteSourceBatch(
                StreamUtil.of(util.importExcel(Files.newInputStream(file.toPath())))
                        .map(data -> {
                            WasteSource target = new WasteSource();
                            BeanUtils.copyProperties(data, target);
                            target.setFlag("山东");
                            return target;
                        })
                        .collect(Collectors.toList())));
    }


    @ApiOperation("导入贮存设备列表")
    @PostMapping("/storage/import")
    public AjaxResult importStorage(@RequestBody String filePath) throws Exception {
        JSONObject jsonObject = JSONObject.parseObject(filePath);
        String path = jsonObject.getString("filePath");
        String fileUrl = RuoYiConfig.getProfile() + path.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<StorageImport> util = new ExcelUtil<>(StorageImport.class);
        return AjaxResult.success(storageService.insertStorageBatch(
                StreamUtil.of(util.importExcel(Files.newInputStream(file.toPath())))
                        .map(data -> {
                            Storage target = new Storage();
                            BeanUtils.copyProperties(data, target);
                            target.setFlag("山东");
                            return target;
                        })
                        .collect(Collectors.toList())));
    }


    @ApiOperation("刷新平台配置")
    @GetMapping("/refresh")
    public AjaxResult refreshConfig() {
        sdPlatformService.init();
        return AjaxResult.success();
    }


    @ApiOperation("获取危废列表")
    @GetMapping("/waste/list")
    public AjaxResult wasteList() {
        return AjaxResult.success(sdPlatformService.wasteList());
    }

    @ApiOperation("贮存设施列表")
    @GetMapping("/storage/list")
    public AjaxResult storageList() {
        return AjaxResult.success(sdPlatformService.storageList());
    }

    @ApiOperation("产废设施列表")
    @GetMapping("/facility/list")
    public AjaxResult facilityList() {
        return AjaxResult.success(sdPlatformService.facilityList());
    }

}
