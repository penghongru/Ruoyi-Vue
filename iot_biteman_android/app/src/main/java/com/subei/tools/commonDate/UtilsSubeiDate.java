package com.subei.tools.commonDate;

import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class UtilsSubeiDate {

    public static String getStringFile() {
        return SubeiDateUtils.getStringDate().replace("-", "").replace(" ", "").replace(":", "") + getRandom(4);
    }

    /**
     * 得到现在时间
     *
     * @return
     */
    public static Date getNow() {
        Date currentTime = new Date(System.currentTimeMillis());
        return currentTime;
    }

    /**
     * 返回一个随机数
     *
     * @param i
     * @return
     */
    public static String getRandom(int i) {
        Random jjj = new Random();
        if (i == 0)
            return "";
        String jj = "";
        for (int k = 0; k < i; k++) {
            jj = jj + jjj.nextInt(9);
        }
        return jj;
    }

    //获取一个月天数
    public static int GetDaysOfMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    private static Date DateAdd(Date d, int delay) {
        try {
            long myTime = (d.getTime()) + delay;
            return new Date(myTime);
        } catch (Exception e) {
            return d;
        }
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static Date DateAdd_Sec(Date d, int delay) {
        return DateAdd(d, delay * 1000);
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的分钟
     */
    public static Date DateAdd_Min(Date d, int delay) {
        return DateAdd(d, delay * 1000 * 60);
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static Date DateAdd_Hour(Date d, int delay) {
        return DateAdd(d, delay * 1000 * 60 * 60);
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static Date DateAdd_Day(Date d, int delay) {
        return DateAdd(d, delay * 1000 * 60 * 60 * 24);
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static Date DateAdd_Moth(Date d, int delay) {
        Calendar calendar = Calendar.getInstance();//日历对象
        calendar.setTime(d);//设置当前日期
        calendar.add(Calendar.MONTH, delay);//月份减一为-1，加一为1
        return new Date(calendar.getTime().getTime());
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static long GetDateDiff(Date d_start, Date d_end) {
        try {
            return (d_end.getTime() - d_start.getTime());
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static long GetDateDiff_BySec(Date d_start, Date d_end) {
        long time = GetDateDiff(d_start, d_end) / 1000;
        return time;
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static int GetDateDiff_ByMin(Date d_start, Date d_end) {
        long time = GetDateDiff(d_start, d_end) / 1000 / 60;
        return (int) time;
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static int GetDateDiff_ByHour(Date d_start, Date d_end) {
        long time = GetDateDiff(d_start, d_end) / 1000 / 60 / 60;
        return (int) time;
    }

    /**
     * 得到一个时间延后或前移几天的时间,nowdate为时间,delay为前移或后延的天数
     */
    public static int GetDateDiff_ByDay(Date d_start, Date d_end) {
        long time = GetDateDiff(d_start, d_end) / 1000 / 60 / 60 / 24;
        return (int) time;
    }


}
