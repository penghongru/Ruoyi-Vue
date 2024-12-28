package com.ruoyi.system.service;

import com.ruoyi.common.config.RuoYiConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class ImageCleanService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ImageCleanService.class);

    @Scheduled(cron = "0 0 0 1 * *")
    public void cleanImage() {
        String filePath = RuoYiConfig.getUploadPath();
        boolean delete = new File(filePath).delete();
        LOGGER.info("清理图片{}", delete ? "成功" : "失败");
    }

}
