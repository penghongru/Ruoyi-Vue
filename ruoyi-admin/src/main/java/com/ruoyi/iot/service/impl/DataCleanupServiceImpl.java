package com.ruoyi.iot.service.impl;

import com.ruoyi.business.iot.util.TDengineBizJdbcUtil;
import com.ruoyi.business.iot.util.TDengineCollectorJdbcUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.iot.service.IDataCleanupService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Calendar;
import java.util.Date;

/**
 * 数据清理服务实现类
 * 负责清理业务数据源和采集数据源中的过期数据
 *
 * @author ruoyi
 */
@Service
public class DataCleanupServiceImpl implements IDataCleanupService {
    private static final Logger log = LoggerFactory.getLogger(DataCleanupServiceImpl.class);

    @Resource
    private TDengineBizJdbcUtil tdengineBizJdbcUtil;

    @Resource
    private TDengineCollectorJdbcUtil tdengineCollectorJdbcUtil;

    /**
     * 清理指定日期之前的过期数据
     * 同时清理业务数据源和采集数据源
     *
     * @param date 截止日期，该日期之前的数据将被清理
     * @return 清理结果信息
     */
    @Override
    public String cleanExpireData(Date date) {
        if (date == null) {
            return "清理失败：日期参数为空";
        }

        log.info("开始清理 {} 之前的过期数据", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", date));

        // 清理业务数据源
        boolean bizResult = false;
        try {
            bizResult = tdengineBizJdbcUtil.deleteDataBefore(date);
            log.info("业务数据源清理结果：{}", bizResult ? "成功" : "失败");
        } catch (Exception e) {
            log.error("清理业务数据源失败：{}", e.getMessage(), e);
        }

        // 清理采集数据源
        boolean collectorResult = false;
        try {
            collectorResult = tdengineCollectorJdbcUtil.deleteDataBefore(date);
            log.info("采集数据源清理结果：{}", collectorResult ? "成功" : "失败");
        } catch (Exception e) {
            log.error("清理采集数据源失败：{}", e.getMessage(), e);
        }

        // 构建结果信息
        StringBuilder resultBuilder = new StringBuilder();
        resultBuilder.append("数据清理完成。");
        resultBuilder.append("业务数据源：").append(bizResult ? "成功" : "失败").append("；");
        resultBuilder.append("采集数据源：").append(collectorResult ? "成功" : "失败");

        String result = resultBuilder.toString();
        log.info(result);
        return result;
    }

    /**
     * 清理指定天数之前的过期数据
     *
     * @param dayOffset 天数偏移量，dayOffset天前的数据将被清理
     * @return 清理结果信息
     */
    @Override
    public String cleanExpireData(Integer dayOffset) {
        if (dayOffset == null || dayOffset <= 0) {
            return "清理失败：天数偏移量参数无效";
        }

        // 计算截止日期
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.DATE, -dayOffset);
        Date flagDate = cal.getTime();

        log.info("清理 {} 天前（即 {} 之前）的过期数据", dayOffset, 
                DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", flagDate));

        return cleanExpireData(flagDate);
    }
} 