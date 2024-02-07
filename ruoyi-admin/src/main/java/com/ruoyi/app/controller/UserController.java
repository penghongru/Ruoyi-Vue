package com.ruoyi.app.controller;


import com.ruoyi.business.domain.Customer;
import com.ruoyi.business.mapper.CustomerMapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.framework.web.service.TokenService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/app/user")
public class UserController {

    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private TokenService tokenService;

    @GetMapping("/wxLogin/{phone}")
    public AjaxResult wxLogin(@PathVariable("phone") String phone) {
        Customer customer = customerMapper.selectCustomerByPhone(phone);
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(customer.getCustomerId());
        String token = tokenService.createToken(loginUser);
        return AjaxResult.success("登录成功",token);
    }

}
