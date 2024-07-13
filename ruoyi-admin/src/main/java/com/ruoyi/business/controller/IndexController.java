package com.ruoyi.business.controller;

import com.ruoyi.business.domain.GwCustomerIncrease;
import com.ruoyi.business.domain.query.IndexQuery;
import com.ruoyi.business.service.IGwCustomerIncreaseService;
import com.ruoyi.business.service.IndexService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;

/**
 * 首页
 *
 * @author hongru
 * @date 2024-07-08
 */
@Api(tags = "首页")
@RestController
@RequestMapping("/business/index")
public class IndexController extends BaseController {
    @Resource
    private IndexService indexService;

    @PostMapping("/info")
    public AjaxResult info(@RequestBody IndexQuery query) {
        return AjaxResult.success(indexService.info(query));
    }

}
