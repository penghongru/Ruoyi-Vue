package com.ruoyi.common.service.impl;

import com.ruoyi.common.service.IStatisticService;
import com.ruoyi.project.mapper.ProjectMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Service
public class IStatisticServiceImpl implements IStatisticService {
    @Resource
    private ProjectMapper projectMapper;

    @Override
    public Map<String, Object> queryIndexStatistic() {
        Map<String, Object> result = new HashMap<>();
        result.put("totalAmount", projectMapper.sumTotalAmount());
        result.put("totalReceive", projectMapper.sumTotalReceive());
        result.put("totalUnReceive", projectMapper.sumTotalUnReceive());
        return result;
    }
}
