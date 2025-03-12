package com.ruoyi.web.controller.monitor;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/**
 * 操作日志记录
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/monitor/error")
public class SysErrorLogController extends BaseController {

    @PostMapping("/content")
    public AjaxResult getErrorLog(@RequestBody Map<String, String> requestBody) throws IOException {
        StringBuilder sb = new StringBuilder();
        File file = new File(requestBody.get("logPath")); // 要读取以上路径的input。txt文件
        byte[] bytes = new byte[1024];
        try (FileInputStream in = new FileInputStream(file)) {
            int len;
            while ((len = in.read(bytes)) != -1) {
                sb.append(new String(bytes, 0, len));
            }
            return AjaxResult.success(sb.toString());
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }

}
