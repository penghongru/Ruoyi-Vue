package com.ruoyi.business.servince.impl;

import com.ruoyi.business.servince.IImageService;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.awt.image.BufferedImage;

@Service
public class IImageServiceImpl implements IImageService {

    @Resource
    private Tesseract tesseract;

    @Override
    public String recognizeText(BufferedImage bufferedImage) throws TesseractException {
        return tesseract.doOCR(bufferedImage);
    }
}
