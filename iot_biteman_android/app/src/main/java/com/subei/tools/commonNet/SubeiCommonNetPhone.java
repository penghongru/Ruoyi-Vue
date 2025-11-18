package com.subei.tools.commonNet;

import android.content.Context;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.util.Log;

import androidx.annotation.RequiresApi;

import com.subei.tools.common.SubeiCommon;
import com.subei.bt.data.SubeiDeviceInfo;


public class SubeiCommonNetPhone {

    static boolean isListen = false;

    /**
     * 判断是否包含SIM卡
     *
     * @return 状态
     */
    public static boolean hasSimCard(Context context) {
        try {
            TelephonyManager telMgr = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            int simState = telMgr.getSimState();
            boolean result = true;
            switch (simState) {
                case TelephonyManager.SIM_STATE_ABSENT:
                case TelephonyManager.SIM_STATE_UNKNOWN:
                    result = false; // 没有SIM卡
                    break;
            }
            return result;
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * 获取运营商名字
     *
     * @param context context
     * @return int
     */
    public static String getOperatorName(Context context) {
        /*
         * getSimOperatorName()就可以直接获取到运营商的名字
         * 也可以使用IMSI获取，getSimOperator()，然后根据返回值判断，例如"46000"为移动
         * IMSI相关链接：http://baike.baidu.com/item/imsi
         */
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            // getSimOperatorName就可以直接获取到运营商的名字
            return telephonyManager.getSimOperatorName();
        } catch (Exception ex) {
            return "";
        }
    }

    /**
     * 监听手机信号变化
     */
    public static void listenSignalStrengths(Context context) {

        if (!hasSimCard(context)) {
            return;
        }

        if (SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceCcid.equals("")) {
            SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceCname = getOperatorName(context);
            SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceCcid = SubeiCommon.Setting.GetDeviceCCID(context);
        }

        if (isListen) return;
        isListen = true;

        final TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
        if (telephonyManager == null) {
            return;
        }
        PhoneStateListener MyPhoneListener = new PhoneStateListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            public void onSignalStrengthsChanged(SignalStrength signalStrength) {
                try {
                    int level = signalStrength.getLevel();
                    int asu = signalStrength.getGsmSignalStrength();
                    SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRssi = (-113 + 2 * asu) + "";
                    Log.i(SubeiNetUtils.TAG, "4G信号1---" + SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRssi);
                } catch (Exception ex) {
                }
            }
        };
        telephonyManager.listen(MyPhoneListener, PhoneStateListener.LISTEN_SIGNAL_STRENGTHS);
    }

}
