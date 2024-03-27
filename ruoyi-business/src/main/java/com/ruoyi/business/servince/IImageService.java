package com.ruoyi.business.servince;


import net.sourceforge.tess4j.TesseractException;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public interface IImageService {
    String recognizeText(BufferedImage bufferedImage) throws TesseractException;

    default String recognizeText(InputStream is) throws IOException, TesseractException {
        return recognizeText(ImageIO.read(is));
    }

    default String recognizeText(MultipartFile multipartFile) throws IOException, TesseractException {
        return recognizeText(new ByteArrayInputStream(multipartFile.getBytes()));
    }
}
