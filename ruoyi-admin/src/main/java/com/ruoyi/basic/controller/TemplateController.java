package com.ruoyi.basic.controller;

import com.ruoyi.common.core.controller.BaseController;
import org.apache.commons.compress.utils.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ResourceLoader;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 附件Controller
 * 
 * @author hongru
 * @date 2023-12-06
 */
@RestController
@RequestMapping("/basic/template")
public class TemplateController extends BaseController {

    private static final Logger LOGGER = LoggerFactory.getLogger(TemplateController.class);

    @Resource
    private ResourceLoader resourceLoader;

    /**
     * 下载导入模版
     */
    @PostMapping("/download/{type}")
    public void downloadTemplate(HttpServletResponse response, HttpServletRequest request, @PathVariable("type") String type) {
        InputStream inputStream = null;
        ServletOutputStream servletOutputStream = null;
        try {
            String filename ;
            String path;
            switch (type) {
                case "storage":
                    filename = "入库模板.xlsx";
                    path = "template/入库模板.xlsx";
                    break;
                case "outbound":
                    filename = "出库模板.xlsx";
                    path = "template/出库模板.xlsx";
                    break;
                case "container":
                    filename = "集装箱导入模板.xlsx";
                    path = "template/集装箱导入模板.xlsx";
                    break;
                case "sales":
                    filename = "销售提货模版.xlsx";
                    path = "template/销售提货模板.xlsx";
                    break;
                default:
                    return;
            }
            org.springframework.core.io.Resource resource = resourceLoader.getResource("classpath:"+path);

            response.setContentType("application/vnd.ms-excel");
            response.addHeader("Cache-Control", "no-cache, no-store, must-revalidate");
            response.addHeader("charset", "utf-8");
            response.addHeader("Pragma", "no-cache");
            String encodeName = URLEncoder.encode(filename, StandardCharsets.UTF_8.toString());
            response.setHeader("Content-Disposition", "attachment; filename=\"" + encodeName + "\"; filename*=utf-8''" + encodeName);

            inputStream = resource.getInputStream();
            servletOutputStream = response.getOutputStream();
            IOUtils.copy(inputStream, servletOutputStream);
            response.flushBuffer();
        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage());
            e.printStackTrace();
        } finally {
            try {
                if (servletOutputStream != null) {
                    servletOutputStream.close();
                    servletOutputStream = null;
                }
                if (inputStream != null) {
                    inputStream.close();
                    inputStream = null;
                }
                // 召唤jvm的垃圾回收器
                System.gc();
            } catch (Exception e) {
                LOGGER.error(e.getLocalizedMessage());
            }
        }
    }

}
