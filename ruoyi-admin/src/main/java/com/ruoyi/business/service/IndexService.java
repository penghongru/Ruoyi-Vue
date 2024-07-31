package com.ruoyi.business.service;

import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Optional;

@Service
public class IndexService {
    @Resource
    private NoteRecordMapper noteRecordMapper;
    public double statisticTotalReceive() {
        return Optional.ofNullable(noteRecordMapper.statisticTotalReceive()).orElse(0.0);
    }

    public double statisticTodayReceive() {
        String todayStr = DateUtils.parseDateToStr("YYYY-MM-dd", DateUtils.getNowDate());
        String start = todayStr + " 00:00:00";
        String end = todayStr + " 23:59:59";
        return Optional.ofNullable(noteRecordMapper.statisticTodayReceive(start,end)).orElse(0.0);
    }
}
