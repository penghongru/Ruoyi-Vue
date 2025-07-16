package com.subei.tools.commonDate;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ConvertDateToStringUtils {


    private static SimpleDateFormat simpleDateFormat;

    /**
     * Date类型转为指定格式的String类型
     *
     * @param source
     * @param pattern
     * @return
     */
    public static String dateToString(Date source, String pattern) {

        if (source == null) {
            return "";
        }

        try {
            simpleDateFormat = new SimpleDateFormat(pattern);
            return simpleDateFormat.format(source);
        } catch (Exception ex) {
            return "";
        }
    }

    /**
     * 将短时间格式时间转换为字符串 HH:mm:ss
     *
     * @param dateDate
     * @return
     */
    public static String dateToStrTime(Date dateDate) {
        return dateToString(dateDate, "HH:mm:ss");
    }

    /**
     * 将短时间格式时间转换为字符串 yyyy-MM-dd
     *
     * @param dateDate
     * @return
     */
    public static String dateToStrDate(Date dateDate) {
        return dateToString(dateDate, "yyyy-MM-dd");
    }

    /**
     * 将长时间格式时间转换为字符串 yyyy-MM-dd HH:mm:ss  *   * @param dateDate  * @return
     */
    public static String dateToStrDateTime(Date dateDate) {
        return dateToString(dateDate, "yyyy-MM-dd HH:mm:ss");
    }

    /**
     * 将长时间格式时间转换为字符串 yyyy-MM-dd HH:mm:ss  *   * @param dateDate  * @return
     */
    public static String dateToStrDateTime_TZ(Date dateDate) {
        return dateToString(dateDate, "yyyy-MM-dd'T'hh:mm:ss'Z'");
    }

    /**
     * 获取现在时间
     *
     * @return返回字符串格式 yyyy-MM-dd HH:mm:ss
     */
    public static String getStringDateTime() {
        return dateToString(new Date(), "yyyy-MM-dd HH:mm:ss");
    }

    /**
     * 获取现在时间
     *
     * @return 返回短时间字符串格式yyyy-MM-dd
     */
    public static String getStringDate() {
        return dateToString(new Date(), "yyyy-MM-dd");
    }

    /**
     * 获取时间 小时:分;秒 HH:mm:ss
     *
     * @return
     */
    public static String getStringTime() {
        return dateToString(new Date(), "HH:mm:ss");
    }


}
