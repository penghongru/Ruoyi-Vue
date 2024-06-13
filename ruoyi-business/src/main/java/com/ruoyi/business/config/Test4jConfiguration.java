package com.ruoyi.business.config;

import net.sourceforge.tess4j.Tesseract;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Test4jConfiguration {

    @Value("${tess4j.data-path}")
    private String dataPath;

    @Bean(name = "sim")
    public Tesseract tesseractSim() {
        Tesseract tesseract = new Tesseract();
        // 设置训练数据文件夹路径
        tesseract.setDatapath(dataPath);
        // 设置为中文简体
        tesseract.setLanguage("chi_sim");
        return tesseract;
    }

    @Bean("tra")
    public Tesseract tesseractTra() {
        Tesseract tesseract = new Tesseract();
        // 设置训练数据文件夹路径
        tesseract.setDatapath(dataPath);
        // 设置为繁体中文
        tesseract.setLanguage("chi_tra");
        return tesseract;
    }

}
