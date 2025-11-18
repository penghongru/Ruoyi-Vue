package com.subei.subei_iot.SubeiIotAliyun;

import android.content.Context;
import android.util.Log;

import org.eclipse.paho.android.service.MqttAndroidClient;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class AliyunIotMqtt {


    private String TAG = "阿里IOT";

    public interface Callback {
        String onSubscribe(String info);
    }

    private Callback mCallback;


    private Context mContext;
    private MqttAndroidClient mqttAndroidClient;
    private MqttConnectOptions mqttConnectOptions;
    private ScheduledExecutorService reconnectPool;//重连线程池

    // 设备三元组信息
    public String productKey = "";
    public String deviceName = "";
    public String deviceSecret = "";
    public String regionId = "cn-shanghai";

    public AliyunIotMqtt(Context mContext) {
        this.mContext = mContext;
    }

    public void buildClient(String _productKey, String _deviceName, String _deviceSecret, Callback callback) {

        productKey = _productKey;
        deviceName = _deviceName;
        deviceSecret = _deviceSecret;
        mCallback = callback;

        closeMQTT();//先关闭上一个连接
        buildMQTTClient();
    }

    private IMqttActionListener iMqttActionListener = new IMqttActionListener() {
        @Override
        public void onSuccess(IMqttToken asyncActionToken) {
            Log.i(TAG, "connect-" + "onSuccess");
            closeReconnectTask();
            subscribeToTopic();
        }

        @Override
        public void onFailure(IMqttToken asyncActionToken, Throwable exception) {
            //connect-onFailure-MqttException (0) - java.net.UnknownHostException
            Log.i(TAG, "connect-" + "onFailure-" + exception);
            startReconnectTask();
        }
    };

    private MqttCallback mqttCallback = new MqttCallback() {
        @Override
        public void connectionLost(Throwable cause) {

            //close-connectionLost-等待来自服务器的响应时超时 (32000)
            //close-connectionLost-已断开连接 (32109)
            Log.d(TAG, "连接失败,原因:" + cause);

            if (cause != null) {//null表示被关闭
                startReconnectTask();
            }

        }

        @Override
        public void messageArrived(String topic, MqttMessage message) throws Exception {

            String info = new String(message.getPayload(), "GBK").replace("\r\n", "");
            Log.d(TAG, "---");
            Log.d(TAG, "接收消息,来至Topic [" + topic + "] , 内容是:[" + info + "],  ");

            // 根据RRPC请求消息Topic，构建RRPC响应消息Topic
            String responseTopic = topic.replace("request", "response");
            String info_To = mCallback.onSubscribe(info);

            MqttMessage messageTo = new MqttMessage(info_To.getBytes("GBK"));
            mqttAndroidClient.publish(responseTopic, messageTo);

            Log.d(TAG, "回复消息,来至Topic [" + responseTopic + "] , 内容是:[" + info_To+ "],  ");
        }

        @Override
        public void deliveryComplete(IMqttDeliveryToken token) {
            Log.i(TAG, ("消息发送成功! " + ((token == null || token.getResponse() == null) ? "null" : token.getResponse().getKey())));
        }
    };

    private void buildMQTTClient() {

        String clientId = "subei" + System.currentTimeMillis();

        Map<String, String> params = new HashMap<>(16);
        params.put("productKey", productKey);
        params.put("deviceName", deviceName);
        params.put("clientId", clientId);
        String timestamp = String.valueOf(System.currentTimeMillis());
        params.put("timestamp", timestamp);

        // cn-shanghai
        String targetServer = "tcp://" + productKey + ".iot-as-mqtt." + regionId + ".aliyuncs.com:1883";
        String mqttclientId = clientId + "|securemode=3,signmethod=hmacsha1,timestamp=" + timestamp + "|";
        String mqttUsername = deviceName + "&" + productKey;
        String mqttPassword = AliyunIoTSignUtil.sign(params, deviceSecret, "hmacsha1");

        Log.i(TAG, "targetServer-" + targetServer);
        Log.i(TAG, "mqttclientId-" + mqttclientId);
        Log.i(TAG, "mqttUsername-" + mqttUsername);

        mqttAndroidClient = new MqttAndroidClient(mContext, targetServer, mqttclientId);
        mqttAndroidClient.setCallback(mqttCallback);

        mqttConnectOptions = new MqttConnectOptions();
        mqttConnectOptions.setConnectionTimeout(10);
        mqttConnectOptions.setKeepAliveInterval(60);
        mqttConnectOptions.setCleanSession(true);

        try {
            mqttConnectOptions.setUserName(mqttUsername);
            mqttConnectOptions.setPassword(mqttPassword.toCharArray());
        } catch (Exception e) {
        }

        doClientConnection();
    }

    private synchronized void startReconnectTask() {
        if (reconnectPool != null) return;
        reconnectPool = Executors.newScheduledThreadPool(1);
        reconnectPool.scheduleAtFixedRate(new Runnable() {
            @Override
            public void run() {
                doClientConnection();
            }
        }, 0, 5 * 1000, TimeUnit.MILLISECONDS);
    }

    private synchronized void closeReconnectTask() {
        if (reconnectPool != null) {
            reconnectPool.shutdownNow();
            reconnectPool = null;
        }
    }

    /**
     * 连接MQTT服务器
     */
    private synchronized void doClientConnection() {
        if (!mqttAndroidClient.isConnected()) {
            try {
                mqttAndroidClient.connect(mqttConnectOptions, null, iMqttActionListener);
                Log.i(TAG, "mqttAndroidClient-connecting-" + mqttAndroidClient.getClientId());
            } catch (MqttException e) {
                e.printStackTrace();
            }
        }
    }

    private void subscribeToTopic() {//订阅之前会取消订阅，避免重连导致重复订阅
        try {

            String TopicRrpc = "/sys/" + productKey + "/" + deviceName + "/rrpc/request/+";
            String[] topicFilter = new String[]{TopicRrpc};
            int[] qos = {0};

            mqttAndroidClient.unsubscribe(topicFilter, null, new IMqttActionListener() {
                @Override
                public void onSuccess(IMqttToken asyncActionToken) {
                    Log.i(TAG, "unsubscribe-" + "success");
                }

                @Override
                public void onFailure(IMqttToken asyncActionToken, Throwable exception) {
                    Log.i(TAG, "unsubscribe-" + "failed-" + exception);
                }
            });
            mqttAndroidClient.subscribe(topicFilter, qos, null, new IMqttActionListener() {
                @Override
                public void onSuccess(IMqttToken asyncActionToken) {//订阅成功
                    Log.i(TAG, "subscribe-" + "success");
                }

                @Override
                public void onFailure(IMqttToken asyncActionToken, Throwable exception) {
//                    startReconnectTask();
                    Log.i(TAG, "subscribe-" + "failed-" + exception);
                }
            });

        } catch (MqttException ex) {
        }
    }

    public void sendMQTT(String topicSep, String msg) {

        try {
            if (mqttAndroidClient == null) return;
            MqttMessage message = new MqttMessage();
            message.setPayload(msg.getBytes());
            String topic = "";//自定义
            mqttAndroidClient.publish(topic, message, null, new IMqttActionListener() {
                @Override
                public void onSuccess(IMqttToken asyncActionToken) {
//                    TVLog.i("sendMQTT-"+"success:" + msg);
                }

                @Override
                public void onFailure(IMqttToken asyncActionToken, Throwable exception) {
//                    startReconnectTask();
                    Log.i(TAG, "sendMQTT-" + "failed:" );
                }
            });
        } catch (MqttException e) {
        }

    }

    public void closeMQTT() {
        closeReconnectTask();
        if (mqttAndroidClient != null) {
            try {
                mqttAndroidClient.unregisterResources();
                mqttAndroidClient.disconnect();
                Log.i(TAG, "closeMQTT-" + mqttAndroidClient.getClientId());
                mqttAndroidClient = null;
            } catch (MqttException e) {
                e.printStackTrace();
            }
        }
    }

}