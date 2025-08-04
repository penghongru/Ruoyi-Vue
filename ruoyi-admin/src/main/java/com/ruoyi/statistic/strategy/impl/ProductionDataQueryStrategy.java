package com.ruoyi.statistic.strategy.impl;

import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.service.IBsProductionRecordService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.NumberFormatUtils;
import com.ruoyi.statistic.domain.DataAnalysisRequest;
import com.ruoyi.statistic.domain.TimeSeriesData;
import com.ruoyi.statistic.strategy.DataQueryStrategy;
import com.ruoyi.utils.BelongUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 产值数据查询策略
 *
 * @author system
 * @date 2025-01-20
 */
@Component
public class ProductionDataQueryStrategy implements DataQueryStrategy {

    private static final Logger log = LoggerFactory.getLogger(ProductionDataQueryStrategy.class);
    
    @Autowired
    private IBsProductionRecordService productionRecordService;
    
    @Autowired
    private BelongUtil belongUtil;
    
    @Override
    public Set<String> getSupportedDataTypes() {
        return Set.of("产值");
    }
    
    @Override
    public List<TimeSeriesData> queryData(DataAnalysisRequest request, String dataType) {
        try {
            // 构建查询条件
            BsProductionRecord query = new BsProductionRecord();
            BelongUtil.belongSet(query, belongUtil.getBelong());
            
            String timeStart = DateUtils.parseDateToStr("yyyy-MM-dd", request.getStartDate());
            String timeEnd = DateUtils.parseDateToStr("yyyy-MM-dd", request.getEndDate());
            
            query.setParams(Map.of(
                "beginRecordDay", timeStart + " 00:00:00",
                "endRecordDay", timeEnd + " 23:59:59"
            ));
            query.setApprovalStatus("审批通过");
            
            // 查询生产记录
            List<BsProductionRecord> productionRecords = productionRecordService.selectBsProductionRecordList(query);
            
            // 转换为时间序列数据
            return convertToTimeSeriesData(productionRecords, request);
            
        } catch (Exception e) {
            log.error("查询产值数据失败", e);
            return Collections.emptyList();
        }
    }
    
    /**
     * 转换为时间序列数据
     */
    private List<TimeSeriesData> convertToTimeSeriesData(List<BsProductionRecord> records, DataAnalysisRequest request) {
        // 生成完整的时间序列
        List<String> timePoints = generateTimePoints(request.getStartDate(), request.getEndDate(), request.getGroupOption());
        
        // 将记录按时间分组
        Map<String, Double> productionMap = new HashMap<>();
        if (records != null) {
            for (BsProductionRecord record : records) {
                String timeKey = DateUtils.parseDateToStr("yyyy-MM-dd", record.getRecordDay());
                Double value = Optional.ofNullable(record.getProductionValue())
                    .map(Number::doubleValue)
                    .orElse(0.0);
                // 使用工具类格式化数值（保留2位小数）
                value = NumberFormatUtils.formatDouble(value);
                productionMap.put(timeKey, value);
            }
        }
        
        // 构建完整的时间序列数据
        return timePoints.stream()
            .map(timePoint -> {
                Double value = productionMap.getOrDefault(timePoint, 0.0);
                // 使用工具类确保返回值保留2位小数
                value = NumberFormatUtils.formatDouble(value);

                // 创建包含原始数据的时间序列
                Map<String, Object> metadata = new HashMap<>();
                metadata.put("dataType", "production");
                metadata.put("unit", "元");

                return TimeSeriesData.withMetadata(timePoint, value, metadata);
            })
            .collect(Collectors.toList());
    }
    
    /**
     * 生成时间点列表
     */
    private List<String> generateTimePoints(Date startDate, Date endDate, String groupOption) {
        List<String> timePoints = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startDate);
        
        while (!calendar.getTime().after(endDate)) {
            String timePoint;
            switch (groupOption.toLowerCase()) {
                case "hour":
                    timePoint = DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", calendar.getTime());
                    calendar.add(Calendar.HOUR_OF_DAY, 1);
                    break;
                case "month":
                    timePoint = DateUtils.parseDateToStr("yyyy-MM", calendar.getTime());
                    calendar.add(Calendar.MONTH, 1);
                    break;
                default: // day
                    timePoint = DateUtils.parseDateToStr("yyyy-MM-dd", calendar.getTime());
                    calendar.add(Calendar.DAY_OF_MONTH, 1);
                    break;
            }
            timePoints.add(timePoint);
        }
        
        return timePoints;
    }
    
    @Override
    public int getPriority() {
        return 30; // 中等优先级
    }
    
    @Override
    public boolean supportsParallelQuery() {
        return true;
    }
    
    @Override
    public int getCacheExpireSeconds() {
        return 900; // 15分钟，产值数据变化较少
    }
}
