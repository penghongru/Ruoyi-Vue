package com.ruoyi.schedule;

import com.ruoyi.quartz.service.ISysJobLogService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component("commonSchedule")
public class CommonSchedule {
    @Resource
    private ISysJobLogService sysJobLogService;

    @Scheduled(cron = "0 0 0 * * ?")
    public void cleanJobLog() {
        sysJobLogService.cleanJobLog();
    }


}
