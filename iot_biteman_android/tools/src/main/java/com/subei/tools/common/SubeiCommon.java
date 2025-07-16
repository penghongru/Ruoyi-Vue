package com.subei.tools.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.EntityRun.SubeiDeviceRunInfoData;
import com.subei.bt.R;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import static android.content.Context.TELEPHONY_SERVICE;

public class SubeiCommon {

    static String TAG = "设备信息";


    static Toast toast;

    //提示消息
    public static void Toast(final Context mContext, final String Info) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                Looper.prepare();
                Message message = new Message();
                Bundle bundle = new Bundle();
                Handler handler = new Handler() {
                    @Override
                    public void handleMessage(Message message) {

                        super.handleMessage(message);
                        Bundle bundle = message.getData();
                        String msg = bundle.getString("msg");
                        ToastInfo(mContext, msg);

                    }
                };
                bundle.putString("msg", Info);
                message.setData(bundle);
                handler.sendMessage(message);
                Looper.loop();
            }
        }).start();
    }

    //显示文本的Toast
    public static void ToastInfo(Context context, String message) {

        View toastview = LayoutInflater.from(context).inflate(R.layout.common_toast_text_layout, null);
        TextView text = (TextView) toastview.findViewById(R.id.tv_message);
        text.setText(message);
        text.setTextSize(25);

        if (toast != null) {
            toast.cancel();
        }

        toast = new Toast(context);
        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(toastview);
        toast.show();
    }

    //基本设置
    public static class Setting {

        @SuppressLint("MissingPermission")
        public static String GetDeviceCCID(Context mContext) {
            TelephonyManager tm = (TelephonyManager) mContext.getSystemService(Context.TELEPHONY_SERVICE);
            if (tm != null) {
                return tm.getSimSerialNumber() == null ? "" : tm.getSimSerialNumber();
            }
            return "";
        }

        public static String GetDeviceNo() {

            String imei = "";

            try {

                imei = SubeiDeviceRunInfoData.read();
                Log.d(TAG, "读取DeviceNo---3本地--" + imei);

                if (imei.equals("")) {
                    imei = "80" + new Date().getTime();
                    Log.d(TAG, "读取DeviceNo---4创建--" + imei);
                    SubeiDeviceRunInfoData.write(imei);
                }

            } catch (Exception ex) {
            }

            return imei;
        }

        public static String GetDeviceImei(Context mContext) {

            String imei = "";

            try {

                int androidVersion = android.os.Build.VERSION.SDK_INT;
                // 21版本是5.0，判断是否是5.0以上的系统  5.0系统直接获取IMEI1,IMEI2,MEID
                if (androidVersion >= 21) {
                    TelephonyManager TelephonyMgr = (TelephonyManager) mContext.getSystemService(TELEPHONY_SERVICE);
                    imei = TelephonyMgr.getDeviceId(0);
                    if (imei == null) imei = "";
                    else SubeiDeviceRunInfoData.write(imei);
                    Log.d(TAG, "读取IMEI 1双卡--" + imei);
                } else {
                    TelephonyManager TelephonyMgr = (TelephonyManager) mContext.getSystemService(TELEPHONY_SERVICE);
                    imei = TelephonyMgr.getDeviceId();
                    if (imei == null) imei = "";
                    else SubeiDeviceRunInfoData.write(imei);
                    Log.d(TAG, "读取IMEI 2单卡-" + imei);
                }

                return imei;

            } catch (Exception ex) {
                Log.d(TAG, "读取IMEI获取失败---" + ex.getMessage());
                return imei;
            }

        }

        public static String GetLocalIpAddress() {
            try {
                for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements(); ) {
                    NetworkInterface intf = en.nextElement();
                    for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements(); ) {
                        InetAddress inetAddress = enumIpAddr.nextElement();
                        if (!inetAddress.isLoopbackAddress()) {
                            return inetAddress.getHostAddress().toString();
                        }
                    }
                }
            } catch (SocketException ex) {
                Log.e(TAG, "WifiPreference IpAddress---" + ex.toString());
            }
            return "";
        }

    }

    //转换
    public static class Convert {

        //16进制小端模式
        public static String HexToLb(String hex) {
            try {
                String str = "";
                while (hex.length() >= 2) {
                    str = hex.substring(0, 2) + str;
                    hex = hex.substring(2);
                }
                return str;
            } catch (Exception ex) {
                return "";
            }
        }

        //16进制转10进制
        public static long HexToInt(String hex) {
            try {
                BigInteger bi = new BigInteger(hex, 16);
                return bi.intValue();
            } catch (Exception ex) {
                return 0;
            }
        }

        //16进制直接转换成为字符串
        public static String HexToStr(String hex) {
            String str = "0123456789ABCDEF";
            char[] hexs = hex.toCharArray();
            byte[] bytes = new byte[hex.length() / 2];
            int n;
            for (int i = 0; i < bytes.length; i++) {
                n = str.indexOf(hexs[2 * i]) * 16;
                n += str.indexOf(hexs[2 * i + 1]);
                bytes[i] = (byte) (n & 0xff);
            }
            return new String(bytes);
        }

        //hex转byte数组
        public static byte[] HexToByte(String hex) {
            int m = 0, n = 0;
            int byteLen = hex.length() / 2; // 每两个字符描述一个字节
            byte[] ret = new byte[byteLen];
            for (int i = 0; i < byteLen; i++) {
                m = i * 2 + 1;
                n = m + 1;
                int intVal = Integer.decode("0x" + hex.substring(i * 2, m) + hex.substring(m, n));
                ret[i] = Byte.valueOf((byte) intVal);
            }
            return ret;
        }

        //字符串转换成为16进制
        public static String StrToHex(String str) {
            char[] chars = "0123456789ABCDEF".toCharArray();
            StringBuilder sb = new StringBuilder("");
            byte[] bs = str.getBytes();
            int bit;
            for (int i = 0; i < bs.length; i++) {
                bit = (bs[i] & 0x0f0) >> 4;
                sb.append(chars[bit]);
                bit = bs[i] & 0x0f;
                sb.append(chars[bit]);
                // sb.append(' ');
            }
            return sb.toString().trim();
        }

        //byte数组转hex
        public static String ByteToHex(byte[] bytes) {
            String strHex = "";
            StringBuilder sb = new StringBuilder("");
            for (int n = 0; n < bytes.length; n++) {
                strHex = Integer.toHexString(bytes[n] & 0xFF);
                sb.append((strHex.length() == 1) ? "0" + strHex : strHex); // 每个字节由两个字符表示，位数不够，高位补0
            }
            return sb.toString().trim();
        }

    }

    //获得本地ip
    public static String GetLocalIPAddress() {
        String ip = "";
        try {
            for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements(); ) {
                NetworkInterface intf = en.nextElement();
                for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements(); ) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress() && inetAddress instanceof Inet4Address) {
                        ip = inetAddress.getHostAddress() + "";
                        break;
                    }
                }
                if (!TextUtils.isEmpty(ip)) break;
            }
        } catch (Exception e) {
            ip = "";
        }

        Log.d(TAG, "模式切换---得到IP---" + ip);

        SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceIP = ip;
        return ip == null ? "" : (ip.toLowerCase().indexOf("null") > -1 ? "" : ip);
    }

    /**
     * Checks device switch files to see if an HDMI device/MHL device is plugged in, returning true if so.
     */
    public static boolean isHdmiSwitchSet() {

        // The file '/sys/devices/virtual/switch/hdmi/state' holds an int -- if it's 1 then an HDMI device is connected.
        // An alternative file to check is '/sys/class/switch/hdmi/state' which exists instead on certain devices.
        File switchFile = new File("/sys/devices/virtual/switch/hdmi/state");
        if (!switchFile.exists()) {
            switchFile = new File("/sys/class/switch/hdmi/state");
        }
        try {
            Scanner switchFileScanner = new Scanner(switchFile);
            int switchValue = switchFileScanner.nextInt();
            switchFileScanner.close();
            return switchValue > 0;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get image from newwork
     *
     * @param path The path of image
     * @return
     * @throws Exception
     */
    public static byte[] getImage(String path) throws Exception {
        URL url = new URL(path);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(5 * 1000);
        conn.setRequestMethod("GET");
        InputStream inStream = conn.getInputStream();
        if (conn.getResponseCode() == 200) {
            return readStream(inStream);
        }
        return null;
    }

    /**
     * Get data from stream
     *
     * @param inStream
     * @return
     * @throws Exception
     */
    public static byte[] readStream(InputStream inStream) throws Exception {
        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len = 0;
        while ((len = inStream.read(buffer)) != -1) {
            outStream.write(buffer, 0, len);
        }
        outStream.close();
        inStream.close();
        return outStream.toByteArray();
    }


}
