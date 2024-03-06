package com.ruoyi.app.service.impl;

import com.ruoyi.app.service.IIndexService;
import com.ruoyi.business.domain.Customer;
import com.ruoyi.business.domain.Entry;
import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.mapper.CustomerMapper;
import com.ruoyi.business.mapper.EntryMapper;
import com.ruoyi.business.service.IPolicyService;
import com.ruoyi.system.service.impl.SysConfigServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

@Service
public class IndexServiceImpl implements IIndexService {

    @Resource
    private SysConfigServiceImpl sysConfigService;
    @Resource
    private IPolicyService policyService;

    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private EntryMapper entryMapper;

    @Override
    public Map<String, Object> info(Long userId) {
        Map<String, Object> result = new HashMap<>();
        result.put("servicePhone", sysConfigService.selectConfigByKey("hki_customer_phone"));
        Customer customer = customerMapper.selectCustomerByCustomerId(userId);
        List<Policy> policies = policyService.customerPolicyList(userId);
        result.put("customer",customer);
        Optional<Policy> compulsory = policies.stream()
                .filter(policy -> "0".equals(policy.getPolicyType()))
                .max(Comparator.comparing(Policy::getCreateTime));
        compulsory.ifPresent(policy -> result.put("compulsory", compulsory.get()));
        Optional<Policy> accident = policies.stream()
                .filter(policy -> "1".equals(policy.getPolicyType()))
                .max(Comparator.comparing(Policy::getCreateTime));
        accident.ifPresent(policy -> result.put("accident", accident.get()));
        Optional<Policy> commercial = policies.stream()
                .filter(policy -> "2".equals(policy.getPolicyType()))
                .max(Comparator.comparing(Policy::getCreateTime));
        commercial.ifPresent(policy -> result.put("commercial", commercial.get()));
        return result;
    }

    @Override
    public int saveEntry(Entry entry) {
        Customer customer = customerMapper.selectCustomerByCustomerId(entry.getCustomerId());
        customer.setNumberPlate(entry.getNumberPlate());
        return customerMapper.updateCustomer(customer);
    }
}
