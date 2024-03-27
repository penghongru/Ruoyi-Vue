package com.ruoyi.business.servince;


import net.sourceforge.tess4j.TesseractException;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public interface IImageService {
    String recognizeSimText(BufferedImage bufferedImage) throws TesseractException;

    default String recognizeSimText(InputStream is) throws IOException, TesseractException {
        return recognizeSimText(ImageIO.read(is));
    }

    default String recognizeSimText(MultipartFile multipartFile) throws IOException, TesseractException {
        return recognizeSimText(new ByteArrayInputStream(multipartFile.getBytes()));
    }

    String recognizeTraText(BufferedImage bufferedImage) throws TesseractException;

    default String recognizeTraText(InputStream is) throws IOException, TesseractException {
        return recognizeTraText(ImageIO.read(is));
    }

    default String recognizeTraText(MultipartFile multipartFile) throws IOException, TesseractException {
        return recognizeTraText(new ByteArrayInputStream(multipartFile.getBytes()));
    }

}
