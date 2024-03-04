package com.ruoyi.app.controller;

import com.ruoyi.app.service.IIndexService;
import com.ruoyi.business.domain.Entry;
import com.ruoyi.business.domain.PolicyPdfImport;
import com.ruoyi.business.service.IPolicyService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.framework.web.service.TokenService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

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
    public AjaxResult importPdf(@RequestParam("pdfFile")List<MultipartFile> files) throws IOException {
        return AjaxResult.success(policyService.importPdf(files));
    }

    @GetMapping("/policy/list")
    public AjaxResult policyList(HttpServletRequest request) {
        LoginUser loginUser = tokenService.getLoginUser(request);
        return AjaxResult.success(policyService.customerPolicyList(loginUser.getUserId()));
    }

    @PostMapping("/entry/save")
    public AjaxResult saveEntryInfo(HttpServletRequest request, @RequestBody Entry entry) {
        LoginUser loginUser = tokenService.getLoginUser(request);
        entry.setCustomerId(loginUser.getUserId());
        return AjaxResult.success(indexService.saveEntry(entry));
    }


}
