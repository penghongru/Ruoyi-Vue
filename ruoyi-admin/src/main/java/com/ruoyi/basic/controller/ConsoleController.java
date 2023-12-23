package com.ruoyi.basic.controller;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.basic.service.IConsoleService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.swing.*;
import java.util.List;

/**
 * 附件Controller
 * 
 * @author hongru
 * @date 2023-12-06
 */
@RestController
@RequestMapping("/basic/console")
public class ConsoleController extends BaseController {

    @Resource
    private IConsoleService consoleService;

    /**
     * 查询附件列表
     */
    @GetMapping("/info")
    public AjaxResult info() {
        return AjaxResult.success(consoleService.info());
    }
    /**
     * 查询附件列表
     */
    @GetMapping("/profit/{year}")
    public AjaxResult profit(@PathVariable("year") String year) {
        return AjaxResult.success(consoleService.profit(year));
    }

}
