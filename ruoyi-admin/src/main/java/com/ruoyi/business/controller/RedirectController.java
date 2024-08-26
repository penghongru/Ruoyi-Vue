package com.ruoyi.business.controller;

import com.ruoyi.system.service.ISysConfigService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RequestMapping("/redirect")
@RestController
public class RedirectController {
    @Resource
    private ISysConfigService configService;

    @GetMapping("/activity/{noteId}")
    public void activity(HttpServletResponse response, @PathVariable("noteId") Long noteId) throws IOException {
        String publicHost = configService.selectConfigByKey("tn_public_host");
        response.sendRedirect(publicHost + "/page/index/index?noteId=" + noteId);
    }
}
