package com.ruoyi.device.service;

import com.ruoyi.common.config.RuoYiConfig;
import org.springframework.stereotype.Service;

import javax.print.*;
import javax.print.attribute.DocAttributeSet;
import javax.print.attribute.HashDocAttributeSet;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.MediaPrintableArea;
import javax.print.attribute.standard.MediaSize;
import javax.print.attribute.standard.Sides;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

@Service
public class PrintService {

    public void print(String type, String path) throws IOException, PrintException {
        String imagePath = RuoYiConfig.getUploadPath() + path.replaceAll("/profile/upload", "");
        File file = new File(imagePath);
        javax.print.PrintService printService = PrintServiceLookup.lookupDefaultPrintService();
        DocPrintJob printJob = printService.createPrintJob();
        DocFlavor.INPUT_STREAM flavor = DocFlavor.INPUT_STREAM.PNG;
        PrintRequestAttributeSet paras = new HashPrintRequestAttributeSet();
        switch (type) {
            case "0":
                paras.add(MediaSize.findMedia(100, 100, MediaPrintableArea.MM));
                break;
            case "1":
                paras.add(MediaSize.findMedia(150, 150, MediaPrintableArea.MM));
                break;
            case "2":
                paras.add(MediaSize.findMedia(200, 200, MediaPrintableArea.MM));
                break;
        }
        DocAttributeSet das = new HashDocAttributeSet();
        FileInputStream fis = new FileInputStream(file);
        SimpleDoc doc = new SimpleDoc(fis, flavor, das);
        printJob.print(doc, paras);
    }
}
