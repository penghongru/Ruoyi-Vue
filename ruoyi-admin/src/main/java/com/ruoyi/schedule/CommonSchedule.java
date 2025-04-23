package com.ruoyi.schedule;

import com.ruoyi.quartz.service.ISysJobLogService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component("commonSchedule")
public class CommonSchedule {
    @Resource
    private ISysJobLogService sysJobLogService;


    public void cleanJobLog() {
        sysJobLogService.cleanJobLog();
    }


}
