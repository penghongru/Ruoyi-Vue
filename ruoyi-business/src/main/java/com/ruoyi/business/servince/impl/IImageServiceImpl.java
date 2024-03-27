package com.ruoyi.business.servince.impl;

import com.ruoyi.business.servince.IImageService;
import jakarta.annotation.Resource;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;

@Service
public class IImageServiceImpl implements IImageService {

    @Resource(name = "sim")
    private Tesseract tesseractSim;
    @Resource(name = "tra")
    private Tesseract tesseractTra;

    @Override
    public String recognizeSimText(BufferedImage bufferedImage) throws TesseractException {
        return tesseractSim.doOCR(bufferedImage);
    }

    @Override
    public String recognizeTraText(BufferedImage bufferedImage) throws TesseractException {
        return tesseractTra.doOCR(bufferedImage);
    }
}
