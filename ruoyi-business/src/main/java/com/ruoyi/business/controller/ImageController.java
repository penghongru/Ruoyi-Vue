package com.ruoyi.business.controller;

import com.ruoyi.business.servince.IImageService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;

@Api("图片功能")
@RestController
@RequestMapping("/image")
public class ImageController {

    @Resource
    private IImageService imageService;

    @ApiOperation("识别图片中的文字")
    @PostMapping("/recognize/text")
    public AjaxResult recognizeImageText(
            @ApiParam(value = "待识别的图片文件",required = true) @RequestPart MultipartFile file) throws TesseractException, IOException {
        return AjaxResult.success(imageService.recognizeText(file));
    }

}
