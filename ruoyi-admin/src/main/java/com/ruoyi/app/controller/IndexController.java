package com.ruoyi.app.controller;

import com.ruoyi.app.service.IIndexService;
import com.ruoyi.business.domain.PolicyPdfImport;
import com.ruoyi.business.service.IPolicyService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/app/index")
public class IndexController extends BaseController {

    @Resource
    private IIndexService indexService;
    @Resource
    private IPolicyService policyService;

    @GetMapping("/info")
    public AjaxResult info() {
        return AjaxResult.success(indexService.info());
    }


    @PostMapping("/pdf/import")
    public AjaxResult importPdf(@RequestBody PolicyPdfImport pdfImport) {
        return AjaxResult.success(policyService.importPdf(pdfImport));
    }

}
