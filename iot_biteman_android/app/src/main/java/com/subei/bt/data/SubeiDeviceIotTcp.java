package com.subei.bt.data;

import android.content.Context;
import android.util.Log;

import com.subei.subei_iot.SubeiSocket.SocketTcp.CloudTcpClient;
import com.subei.tools.common.SubeiByteUtil;

/**
 * TCP设备IoT管理类
 * 功能:
 * 1. 管理TCP连接生命周期
 * 2. 处理Modbus数据收发
 * 3. 提供统一的TCP接口
 */
public class SubeiDeviceIotTcp {

    private static final String TAG = "SubeiDeviceIotTcp";

    private volatile static SubeiDeviceIotTcp uniqueInstance;

    private Context mContext;
    private CloudTcpClient tcpClient;

    /**
     * SocketServer实例(本地TCP Server)
     */
    private com.subei.subei_iot.SubeiSocket.SocketServer.SocketServer socketServer;

    /**
     * 单例模式
     */
    public static SubeiDeviceIotTcp getInstance() {
        if (uniqueInstance == null) {
            synchronized (SubeiDeviceIotTcp.class) {
                if (uniqueInstance == null) {
                    uniqueInstance = new SubeiDeviceIotTcp();
                }
            }
        }
        return uniqueInstance;
    }

    /**
     * 设置Context
     */
    public void SetContext(Context context) {
        this.mContext = context;
    }

    /**
     * 连接TCP服务器
     */
    public void TaskDeviceTcpConnect() {
        if (tcpClient != null) {
            Log.w(TAG, "TCP客户端已存在,先断开");
            tcpClient.disconnect();
        }

        tcpClient = new CloudTcpClient(mContext);
        tcpClient.connect(new CloudTcpClient.Callback() {
            @Override
            public void onConnected() {
                Log.i(TAG, "========================================");
                Log.i(TAG, "【TCP连接】连接成功");
                Log.i(TAG, "========================================");
            }

            @Override
            public void onDisconnected() {
                Log.w(TAG, "========================================");
                Log.w(TAG, "【TCP连接】连接断开");
                Log.w(TAG, "========================================");
            }

            @Override
            public void onMessageReceived(String message) {
                Log.i(TAG, "========================================");
                Log.i(TAG, "【接收消息】收到服务器数据");
                Log.i(TAG, "【接收消息】内容: " + message);
                Log.i(TAG, "【接收消息】长度: " + message.length() + " 字符");
                Log.i(TAG, "========================================");

                // 这里可以处理服务器返回的Modbus响应数据
                if (tcpMessageCallback != null) {
                    tcpMessageCallback.onMessageReceived(message);
                }
            }
        });
    }

    /**
     * 断开TCP连接
     */
    public void TaskDeviceTcpDisconnect() {
        if (tcpClient != null) {
            tcpClient.disconnect();
            tcpClient = null;
        }
    }

    /**
     * 发送Modbus指令
     * @param command Modbus指令(十六进制字符串,不含CRC)
     */
    public void sendModbusCommand(String command) {
        if (tcpClient == null) {
            Log.e(TAG, "【发送失败】TCP客户端未初始化");
            return;
        }

        try {
            Log.i(TAG, "========================================");
            Log.i(TAG, "【发送Modbus】原始指令(不含CRC): " + command);

            // 添加CRC校验
            String crc = SubeiByteUtil.AddCrc_ModBus(command);
            String fullCommand = command + crc;

            Log.i(TAG, "【发送Modbus】CRC校验码: " + crc);
            Log.i(TAG, "【发送Modbus】完整指令(含CRC): " + fullCommand);

            // 转换为字节数组
            byte[] commandBytes = SubeiByteUtil.hex2Byte(fullCommand);
            Log.i(TAG, "【发送Modbus】字节长度: " + commandBytes.length + " bytes");

            // 发送
            tcpClient.send(commandBytes);

            Log.i(TAG, "【发送Modbus】发送成功");
            Log.i(TAG, "========================================");

        } catch (Exception e) {
            Log.e(TAG, "========================================");
            Log.e(TAG, "【发送失败】发送Modbus指令失败: " + e.getMessage());
            Log.e(TAG, "========================================");
            e.printStackTrace();
        }
    }

    /**
     * 发送字符串消息
     * @param message 字符串消息
     */
    public void sendMessage(String message) {
        if (tcpClient == null) {
            Log.e(TAG, "【发送失败】TCP客户端未初始化");
            return;
        }

        try {
            Log.i(TAG, "========================================");
            Log.i(TAG, "【发送消息】内容: " + message);
            Log.i(TAG, "【发送消息】长度: " + message.length() + " 字符");

            tcpClient.send(message);

            Log.i(TAG, "【发送消息】发送成功");
            Log.i(TAG, "========================================");
        } catch (Exception e) {
            Log.e(TAG, "========================================");
            Log.e(TAG, "【发送失败】发送消息失败: " + e.getMessage());
            Log.e(TAG, "========================================");
            e.printStackTrace();
        }
    }

    /**
     * 消息回调接口(可选)
     */
    public TcpMessageCallback tcpMessageCallback = null;

    public interface TcpMessageCallback {
        void onMessageReceived(String message);
    }

    /**
     * 设置SocketServer实例
     * @param server SocketServer实例
     */
    public void setSocketServer(com.subei.subei_iot.SubeiSocket.SocketServer.SocketServer server) {
        this.socketServer = server;
        Log.i(TAG, "【SocketServer】已设置本地TCP Server实例");
    }

    /**
     * 获取SocketServer实例
     * @return SocketServer实例
     */
    public com.subei.subei_iot.SubeiSocket.SocketServer.SocketServer getSocketServer() {
        return socketServer;
    }
}

