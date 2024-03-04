package com.ruoyi.app.service.impl;

import com.ruoyi.app.service.IIndexService;
import com.ruoyi.business.domain.Customer;
import com.ruoyi.business.domain.Entry;
import com.ruoyi.business.mapper.CustomerMapper;
import com.ruoyi.business.mapper.EntryMapper;
import com.ruoyi.system.service.impl.SysConfigServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class IndexServiceImpl implements IIndexService {

    @Resource
    private SysConfigServiceImpl sysConfigService;

    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private EntryMapper entryMapper;

    @Override
    public Map<String, Object> info(Long userId) {
        Map<String, Object> result = new HashMap<>();
        result.put("servicePhone", sysConfigService.selectConfigByKey("hki_customer_phone"));
        Customer customer = customerMapper.selectCustomerByCustomerId(userId);
        if (customer != null) {
            Entry entry = entryMapper.selectEntryByCustomerId(customer.getCustomerId());
            result.put("entry", entry);
        }
        return result;
    }

    @Override
    public int saveEntry(Entry entry) {
        Customer customer = customerMapper.selectCustomerByCustomerId(entry.getCustomerId());
        entry.setCustomerName(customer.getCustomerName());
        entry.setCustomerPhone(customer.getPhone());
        entry.setCreateBy(customer.getCustomerName());
        entry.setCreateTime(new Date());
        return entryMapper.insertEntry(entry);
    }
}
