package com.ruoyi.app.controller;


import com.ruoyi.app.service.IUserService;
import com.ruoyi.app.utils.WxAuthLoginUtils;
import com.ruoyi.business.domain.Customer;
import com.ruoyi.business.mapper.CustomerMapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.framework.web.service.TokenService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/app/user")
public class UserController {

    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private IUserService userService;

    @Resource
    private TokenService tokenService;

    @GetMapping("/wxLogin/{code}")
    public AjaxResult wxLogin(@PathVariable("code") String code) {
        String phone = userService.getWxUserPhone(code);
        Customer customer = customerMapper.selectCustomerByPhone(phone);
        if (customer == null) {
            customer = new Customer();
            customer.setPhone(phone);
            customer.setCustomerName("客户" + (int) (Math.random() * 100000));
            customerMapper.insertCustomer(customer);
        }
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(customer.getCustomerId());
        String token = tokenService.createToken(loginUser);
        return AjaxResult.success("登录成功", token);
    }

}
