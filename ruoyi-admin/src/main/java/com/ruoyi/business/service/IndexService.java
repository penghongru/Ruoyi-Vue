package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.BusinessStatistic;
import com.ruoyi.business.domain.RecordStatistic;
import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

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
        return Optional.ofNullable(noteRecordMapper.statisticTodayReceive(start, end)).orElse(0.0);
    }

    public List<Map<String, Object>> statisticBusiness() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<BusinessStatistic> business = noteRecordMapper.statisticBusiness();
        StreamUtil.of(business)
                .filter(Objects::nonNull)
                .filter(data -> Objects.nonNull(data.getUserName()))
                .collect(Collectors.groupingBy(BusinessStatistic::getUserName)).forEach((username, noteList) -> {
                    Map<String, List<BusinessStatistic>> noteMap = StreamUtil.of(noteList)
                            .filter(data -> Objects.nonNull(data.getTitle()))
                            .collect(Collectors.groupingBy(BusinessStatistic::getTitle));
                    List<Map<String, Object>> noteInfo = new ArrayList<>();
                    noteMap.forEach((title, recordList) -> {
                        double sum = StreamUtil.of(recordList)
                                .filter(Objects::nonNull)
                                .filter(data -> "1".equals(data.getStatus()))
                                .filter(record -> Objects.nonNull(record.getDiamondCount()))
                                .mapToDouble(BusinessStatistic::getDiamondCount).sum();
                        if (!recordList.isEmpty()) {
                            noteInfo.add(ImmutableMap.of(
                                    "title", title,
                                    "endDate", StreamUtil.of(recordList)
                                            .findFirst()
                                            .map(BusinessStatistic::getEndDate)
                                            .filter(Objects::nonNull)
                                            .map(date -> DateUtils.parseDateToStr("YYYY-MM-dd", date))
                                            .orElse(""),
                                    "diamondCount", sum
                            ));
                        }
                    });
                    result.add(ImmutableMap.of(
                            "username", username,
                            "noteList", noteInfo
                    ));
                });
        return result;
    }

    public List<Map<String, Object>> statisticRecord() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<RecordStatistic> record = noteRecordMapper.statisticRecord();
        StreamUtil.of(record)
                .filter(Objects::nonNull)
                .filter(data -> Objects.nonNull(data.getUserName()))
                .collect(Collectors.groupingBy(RecordStatistic::getUserName)).forEach((username, noteList) -> {
                    Map<String, List<RecordStatistic>> noteMap = StreamUtil.of(noteList)
                            .filter(data -> Objects.nonNull(data.getTitle()))
                            .collect(Collectors.groupingBy(RecordStatistic::getTitle));
                    List<Map<String, Object>> noteInfo = new ArrayList<>();
                    noteMap.forEach((title, recordList) -> {
                        if (!recordList.isEmpty()) {
                            noteInfo.add(ImmutableMap.of(
                                    "title", title,
                                    "endDate", StreamUtil.of(recordList)
                                            .findFirst()
                                            .map(RecordStatistic::getEndDate)
                                            .filter(Objects::nonNull)
                                            .map(date -> DateUtils.parseDateToStr("YYYY-MM-dd", date))
                                            .orElse("")
                            ));
                        }
                    });
                    result.add(ImmutableMap.of(
                            "username", username,
                            "noteList", noteInfo
                    ));
                });
        return result;
    }
}
