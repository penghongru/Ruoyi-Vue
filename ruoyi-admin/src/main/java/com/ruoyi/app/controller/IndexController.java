package com.ruoyi.app.controller;

import com.ruoyi.app.service.IIndexService;
import com.ruoyi.business.domain.PolicyPdfImport;
import com.ruoyi.business.service.IPolicyService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.framework.web.service.TokenService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/app/index")
public class IndexController extends BaseController {

    @Resource
    private IIndexService indexService;
    @Resource
    private IPolicyService policyService;
    @Resource
    private TokenService tokenService;

    @GetMapping("/info")
    public AjaxResult info(HttpServletRequest request) {
        LoginUser loginUser = tokenService.getLoginUser(request);
        return AjaxResult.success(indexService.info(loginUser.getUserId()));
    }


    @PostMapping("/pdf/import")
    public AjaxResult importPdf(@RequestBody PolicyPdfImport pdfImport) {
        return AjaxResult.success(policyService.importPdf(pdfImport));
    }

}
