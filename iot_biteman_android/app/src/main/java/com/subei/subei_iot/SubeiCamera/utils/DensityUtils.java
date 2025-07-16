package com.subei.subei_iot.SubeiCamera.utils;


import android.content.Context;

public class DensityUtils {

    public static float getDensity(Context context){
        float density = context.getResources().getDisplayMetrics().density;
        return density;
    }

    public static float getDensityDpi(Context context){
        int densityDpi = context.getResources().getDisplayMetrics().densityDpi;
        return densityDpi;
    }

    /**
     * 根据手机的分辨率从 dp 的单位 转成为 px(像素)
     */
    public static int dip2px(Context context, float dpValue) {
        return (int) (dpValue * getDensity(context));
    }

    /**
     * 根据手机的分辨率从 px(像素) 的单位 转成为 dp
     */
    public static int px2dip(Context context, float pxValue) {
        return (int) (pxValue / getDensity(context));
    }


}
