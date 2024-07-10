package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.order.mapper.OrderMapper;
import com.ruoyi.order.mapper.PurchaseMapper;
import com.ruoyi.storage.mapper.OutboundMapper;
import com.ruoyi.storage.mapper.PackingMapper;
import com.ruoyi.storage.mapper.ReturnedMapper;
import com.ruoyi.storage.mapper.StorageMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

@Service
public class IndexService {
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private PurchaseMapper purchaseMapper;
    @Resource
    private OutboundMapper outboundMapper;
    @Resource
    private StorageMapper storageMapper;
    @Resource
    private PackingMapper packingMapper;
    @Resource
    private ReturnedMapper returnedMapper;

    public Map<String, Object> statistics() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH), 0, 0, 0);
        Date startDate = cal.getTime();
        cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH), 23, 59, 59);
        Date endDate = cal.getTime();
        return ImmutableMap.<String, Object>builder()
                .put("orderIncrease", orderMapper.countIncrease(startDate, endDate))
                .put("purchaseIncrease", purchaseMapper.countIncrease(startDate, endDate))
                .put("storageIncrease", storageMapper.countIncrease(startDate, endDate))
                .put("outboundIncrease", outboundMapper.countIncrease(startDate, endDate))
                .put("packageIncrease", packingMapper.countIncrease(startDate, endDate))
                .put("returnedIncrease", returnedMapper.countIncrease(startDate, endDate))
                .build();
    }
}
