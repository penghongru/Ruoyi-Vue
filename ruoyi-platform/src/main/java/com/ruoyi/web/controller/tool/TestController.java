package com.ruoyi.web.controller.tool;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.framework.web.domain.Server;

import io.swagger.annotations.*;
import org.springframework.web.bind.annotation.*;

/**
 * swagger 用户测试方法
 *
 * @author ruoyi
 */
@Api(tags = "测试控制器", description = "用户提供一些用于测试功能的接口")
@RestController
@RequestMapping("/test")
public class TestController extends BaseController {

    @ApiOperation("获取当前系统运行环境信息")
    @GetMapping("/systemInfo")
    public AjaxResult systemInfo() throws Exception {
        Server server = new Server();
        server.copyTo();
        return AjaxResult.success(server);
    }

}
