package com.ruoyi.order.service;

import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class CommonService {

    public String generateSerial() {
        Date date = new Date();
        return DateUtils.parseDateToStr("YYYYMMddHHmmss", date);
    }

    public String getOrderNo() {
        return "O" + generateSerial();
    }

    public String getPurchaseNo() {
        return "P" + generateSerial();
    }
}
