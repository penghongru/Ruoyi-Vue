package com.ruoyi.web.controller.monitor;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysOperLog;
import com.ruoyi.system.service.ISysOperLogService;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.List;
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
    public AjaxResult getErrorLog(@RequestBody Map<String,String> requestBody) throws IOException {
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
