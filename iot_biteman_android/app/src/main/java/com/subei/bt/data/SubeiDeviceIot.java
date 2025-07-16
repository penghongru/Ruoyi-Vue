package com.subei.bt.data;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;

import com.subei.IotApplication;
import com.subei.bt.api.entity.Ouput.DeviceHeartRespone;
import com.subei.bt.api.SubeiAjaxIot;
import com.subei.bt.api.entity.Ouput.DeviceSignRespone;
import com.subei.bt.data.eventBus.EventBusDefault;
import com.subei.bt.data.eventBus.EventMessage;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiCommonUtils;
import com.subei.subei_tools.common.SubeiReturnMessage;
import com.subei.subei_tools.commonDate.UtilsSubeiDate;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.subei_iot.SubeiIotAliyun.AliyunIotMqtt;
import com.subei.subei_tools.commonCache.AsyncImageLoader;
import com.subei.subei_tools.commonNet.SubeiNetUtils;

import org.greenrobot.eventbus.EventBus;

public class SubeiDeviceIot {


    private volatile static SubeiDeviceIot uniqueInstance;

    //采用Double CheckLock(DCL)实现单例
    public static SubeiDeviceIot getInstance() {
        if (uniqueInstance == null) {
            synchronized (SubeiDeviceIot.class) {
                if (uniqueInstance == null) {
                    uniqueInstance = new SubeiDeviceIot();
                }
            }
        }
        return uniqueInstance;
    }


    Context mContext;

    public void SetContext(Context context) {
        mContext = context;
    }

    ///////////////////////////////////////////////////////////////

    //签到操作
    public void TaskDeviceSign() {

        if (!SubeiNetUtils.isConnected(mContext)) {
            return;
        }

        new UtilSubeiTask("iotSign").doTask(new UtilSubeiTask.Task() {
            @Override
            public SubeiReturnMessage onTask() {

                SubeiReturnMessage ret = SubeiAjaxIot.DeviceIotReg(SubeiDeviceInfo.getInstance().DeviceImei, SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceLocation, SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceVersion, "");
                Log.d("阿里IOT", "速贝注册返回--" + ret.Info);

                if (ret.Status) {

                    if (SubeiDeviceInfo.getInstance().DeviceDateSign == null) {

                        //记录签到时间
                        SubeiDeviceInfo.getInstance().DeviceDateSign = UtilsSubeiDate.getNow();

                        //开启阿里iot
                        TaskDeviceMqtt(ret.Info);
                    }

                    SubeiReturnMessage ret_DeviceSign = SubeiAjaxIot.DeviceSign(SubeiDeviceInfo.getInstance().DeviceImei, SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceVersion, SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceLocation, SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceCcid, SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceCname);
                    if (ret_DeviceSign.Status) {

                        //得到签到信息
                        DeviceSignRespone deviceSignRespone = DeviceSignRespone.JsonToEntity(ret_DeviceSign.Info);
                        if (deviceSignRespone != null) {
                            TaskDevicePhoto(deviceSignRespone.getDevicePhotoLogo(), true);
                            TaskDevicePhotoBg(deviceSignRespone.getDevicePhotoBg(), true);
                        }
                    }

                }

                return ret;
            }

            @Override
            public void onFinish(SubeiReturnMessage result) {

                if (result.Status) {
                    return;
                }

                try {
                    Thread.sleep(5000);
                } catch (Exception ex) {
                }

                //失败之后，5秒重试登录
                TaskDeviceSign();
            }
        });
    }

    //心跳操作
    public void TaskDeviceHeart(String jsonData, String jsonDataSetting, String jsonDataSwitch) {

        if (SubeiDeviceInfo.getInstance().DeviceDateSign == null) {
            return;
        }

        // 没网操作
        if (!SubeiNetUtils.isConnected(mContext)) {
            return;
        }

        //每10秒写一下最新时间
        long diff = UtilsSubeiDate.GetDateDiff_BySec(SubeiDeviceInfo.getInstance().DeviceDateHeart, UtilsSubeiDate.getNow());
        if (diff < 60) {
            return;
        }

        SubeiDeviceInfo.getInstance().DeviceDateHeart = UtilsSubeiDate.getNow();
        new UtilSubeiTask("iotHeart").doTask(new UtilSubeiTask.Task() {
            @Override
            public SubeiReturnMessage onTask() {

                //进行心跳操作
                SubeiReturnMessage ret_DeviceHeart = SubeiAjaxIot.DeviceHeart(SubeiDeviceInfo.getInstance().DeviceImei, jsonData, jsonDataSetting, jsonDataSwitch, SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceLocation);
                //得到签到信息
                DeviceHeartRespone deviceHeartRespone = DeviceHeartRespone.JsonToEntity(ret_DeviceHeart.Info);
                if (deviceHeartRespone != null) {
                    TaskDevicePhoto(deviceHeartRespone.devicePhotoLogo, false);
                    TaskDevicePhotoBg(deviceHeartRespone.devicePhotoBg, false);
                }
                return null;
            }

            @Override
            public void onFinish(SubeiReturnMessage result) {

            }
        });
    }

    //更新图片
    public void TaskDevicePhoto(final String photo, boolean isFirst) {

        if (photo == null) {
            return;
        }

        if (photo.startsWith("http")) {
            if (isFirst || !photo.equals(SubeiDeviceInfo.getInstance().deviceInfoBase.DevicePhotoLogo)) {
                //下载图片，第二个参数是否缓存至内存中
                IotApplication.asyncImageLoader.downloadImage(photo, new AsyncImageLoader.ImageCallback() {
                    @Override
                    public void onImageLoaded(Bitmap bitmap, String imageUrl) {
                        if (bitmap != null) {
                            Log.i("图片更新", "logo图片----" + imageUrl + "---更换图片");
                            SubeiDeviceInfo.getInstance().deviceInfoBase.DevicePhotoLogo = imageUrl;
                            SubeiDeviceInfo.getInstance().deviceInfoBase.UpdateDevicePhoto();
                            EventMessage message = new EventMessage(EventBusDefault.IotUpdateInfoPhotoLogo, bitmap);
                            EventBus.getDefault().post(message);
                        }
                    }
                });
            }
        }
    }

    //更新图片
    public void TaskDevicePhotoBg(final String photo, boolean isFirst) {

        if (photo == null) {
            return;
        }

        if (photo.startsWith("http")) {
            if (isFirst || !photo.equals(SubeiDeviceInfo.getInstance().deviceInfoBase.DevicePhotoBg)) {
                //下载图片，第二个参数是否缓存至内存中
                IotApplication.asyncImageLoader.downloadImage(photo, new AsyncImageLoader.ImageCallback() {
                    @Override
                    public void onImageLoaded(Bitmap bitmap, String imageUrl) {
                        if (bitmap != null) {
                            Log.i("图片更新", "背景图片---" + imageUrl + "---" + (isFirst ? "首次加载" : "更换图片"));
                            SubeiDeviceInfo.getInstance().deviceInfoBase.DevicePhotoBg = imageUrl;
                            SubeiDeviceInfo.getInstance().deviceInfoBase.UpdateDevicePhoto();
                            EventMessage message = new EventMessage(EventBusDefault.IotUpdateInfoPhotoBg, bitmap);
                            EventBus.getDefault().post(message);
                        }
                    }
                });
            }
        }
    }

    ///////////////////////////////////////////////////////////////

    public MqttAtCallback mqttAtCallback = null;

    public interface MqttAtCallback {

        String onAt(String tx);
    }

    //Mqtt
    void TaskDeviceMqtt(String Config) {

        try {

            org.json.JSONObject reader = new org.json.JSONObject(Config);
            SubeiDeviceInfo.getInstance().deviceInfoMqtt.MqttProductKey = reader.getString("productKey");
            SubeiDeviceInfo.getInstance().deviceInfoMqtt.MqttDeviceName = reader.getString("deviceName");
            SubeiDeviceInfo.getInstance().deviceInfoMqtt.MqttDeviceSecret = reader.getString("deviceSecret");

            new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                @Override
                public SubeiReturnMessage onTask() {

                    AliyunIotMqtt mqttManager = new AliyunIotMqtt(mContext);
                    mqttManager.buildClient(SubeiDeviceInfo.getInstance().deviceInfoMqtt.MqttProductKey, SubeiDeviceInfo.getInstance().deviceInfoMqtt.MqttDeviceName, SubeiDeviceInfo.getInstance().deviceInfoMqtt.MqttDeviceSecret, new AliyunIotMqtt.Callback() {
                        @Override
                        public String onSubscribe(String info) {
                            return TaskDeviceMqttWork(info);
                        }
                    });

                    return null;
                }

                @Override
                public void onFinish(SubeiReturnMessage result) {

                }
            });

        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    //Mqtt Work
    String TaskDeviceMqttWork(String tx) {

        String TAG = "阿里IOT";
        String rx = "";

        try {

            Log.d(TAG, "接收消息---" + tx);

            org.json.JSONObject reader = new org.json.JSONObject(tx);
            String AtType = reader.getString("type");
            String AtData = reader.getString("data");

            if (AtType.toUpperCase().equals("AT")) {

                //AT
                if (AtData.equals("AT")) {
                    rx = "imei:" + SubeiDeviceInfo.getInstance().DeviceImei + "," + "code:" + SubeiCommonUtils.getRandom(1000, 9999);
                    Log.d(TAG, "回复消息---" + rx);
                    return rx;
                }

                //AT+INFO
                else if (AtData.equals("AT+INFO")) {
                    rx = SubeiDeviceInfo.getInstance().toJson();
                    Log.d(TAG, "回复消息---" + rx);
                    return rx;
                }

                //未知指令
                else {
                    return mqttAtCallback.onAt(AtData);
                }

            }
            //未知类型
            else {
                rx = "error:未知指令2---无回复";
                Log.d(TAG, "回复消息---" + rx);
                return rx;
            }

        }
        //
        catch (Exception ex) {
            rx = "error:未知错误3";
            Log.d(TAG, "回复消息---" + rx);
            return rx;
        }

    }


}
