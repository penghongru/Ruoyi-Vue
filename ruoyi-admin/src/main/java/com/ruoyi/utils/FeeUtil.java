package com.ruoyi.utils;

import com.ruoyi.common.utils.RequestThreadLocalUtil;

public class FeeUtil {

    public static double calculate(String type, double unitPrice, double count) {
        return calculate(type, unitPrice, count, 0);
    }

    public static double calculate(String type, double unitPrice, double count,double packageCount) {
        switch (type) {
            case "固定值":
                return unitPrice;
            case "每箱":
                return unitPrice * packageCount;
            case "每吨":
            case "每单位":
            case "每单位计费":
                return unitPrice * count;
            default:
                return 0L;
        }
    }

}
