package com.ruoyi.business.controller;

import com.ruoyi.business.servince.IImageService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

import javax.annotation.Resource;

import net.sourceforge.tess4j.TesseractException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Api("图片功能")
@RestController
@RequestMapping("/image")
public class ImageController {

    @Resource
    private IImageService imageService;

    @ApiOperation("识别图片中的文字")
    @PostMapping("/recognize/text/{language}")
    public AjaxResult recognizeImageText(
            @ApiParam(value = "待识别的图片文件", required = true) @RequestPart MultipartFile file, @PathVariable("language") String language) throws TesseractException, IOException {
        String result = "空";
        switch (language) {
            case "sim":
                result = imageService.recognizeSimText(file);
                break;
            case "tra":
                result = imageService.recognizeTraText(file);
                break;
        }
        return AjaxResult.success(result);
    }

}
