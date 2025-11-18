package com.subei.subei_iot.SubeiSocket.SocketTcp;

import android.content.Context;
import android.util.Log;
import com.subei.bt.data.EntityIot.DeviceGatways;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.SubeiDeviceIotTcp;
import com.subei.subei_iot.SubeiSocket.SocketServer.SocketServer;
import com.subei.tools.common.SubeiCommon;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 云端TCP客户端
 * 功能:
 * 1. 连接到云端TCP服务器
 * 2. 发送注册包
 * 3. 定时发送心跳包(60秒间隔)
 * 4. 自动重连机制(5秒间隔)
 * 5. 接收Modbus响应数据
 */
public class CloudTcpClient {

    private static final String TAG = "CloudTcpClient";

    // TCP服务器配置
    private String serverIp = SubeiCommon.TCP_SERVER_IP;
    private int serverPort = Integer.parseInt(SubeiCommon.TCP_SERVER_PORT);

    // Socket客户端
    private SocketClient socketClient;

    // 线程池
    private ScheduledExecutorService reconnectPool;  // 重连线程池
    private ScheduledExecutorService heartbeatPool;  // 心跳线程池

    // 状态标志
    private boolean isConnected = false;
    private boolean isRegistered = false;
    private boolean isDeviceListInitialized = false;  // 设备列表是否已初始化

    // 回调接口
    private Callback callback;

    // Context
    private Context mContext;

    /**
     * 回调接口
     */
    public interface Callback {
        void onConnected();

        void onDisconnected();

        void onMessageReceived(String message);
    }

    public CloudTcpClient(Context context) {
        this.mContext = context;
    }

    /**
     * 连接TCP服务器
     */
    public void connect(Callback callback) {
        this.callback = callback;
        doConnect();
    }

    /**
     * 断开连接
     */
    public void disconnect() {
        stopHeartbeat();
        stopReconnect();

        if (socketClient != null) {
            socketClient.disconnect();
            socketClient = null;
        }

        isConnected = false;
        isRegistered = false;
        isDeviceListInitialized = false;  // 重置设备列表初始化标志
    }

    /**
     * 发送字符串消息
     */
    public void send(String message) {
        if (socketClient != null && isConnected) {
            Log.i(TAG, "【发送数据】字符串: " + message);
            socketClient.Send(message);
        } else {
            Log.w(TAG, "【发送失败】未连接到服务器,无法发送: " + message);
        }
    }

    /**
     * 发送字节数组
     */
    public void send(byte[] data) {
        if (socketClient != null && isConnected) {
            // 将字节数组转换为十六进制字符串用于日志
            String hexString = bytesToHex(data);
            Log.i(TAG, "【发送数据】字节数组: " + hexString + " (" + data.length + " bytes)");
            socketClient.Send(data);
        } else {
            Log.w(TAG, "【发送失败】未连接到服务器,无法发送字节数组 (" + data.length + " bytes)");
        }
    }

    /**
     * 执行连接
     */
    private void doConnect() {
        if (socketClient != null && isConnected) {
            return;
        }

        socketClient = new SocketClient(serverIp, serverPort, new SocketCallBack() {
            @Override
            public void onSocketConnSuccess() {
                Log.i(TAG, "TCP连接成功");
                isConnected = true;
                stopReconnect();

                // 发送注册包
                sendRegisterPacket();

                // 获取设备列表并初始化DeviceGatways
                initDeviceListAndGatways();

                // 启动心跳
                startHeartbeat();

                if (callback != null) {
                    callback.onConnected();
                }
            }

            @Override
            public void onSocketConnFail(String info) {
                Log.e(TAG, "TCP连接失败: " + info);
                isConnected = false;
                isRegistered = false;

                // 启动重连
                startReconnect();
            }

            @Override
            public void onSocketDisconnect() {
                Log.w(TAG, "TCP连接断开");
                isConnected = false;
                isRegistered = false;
                isDeviceListInitialized = false;  // 重置设备列表初始化标志

                stopHeartbeat();

                if (callback != null) {
                    callback.onDisconnected();
                }

                // 启动重连
                startReconnect();
            }

            @Override
            public void onSocketResponse(String data) {
                // 详细记录接收到的数据
                Log.i(TAG, "【接收数据】字符串: " + data);
                Log.i(TAG, "【接收数据】长度: " + data.length() + " 字符");

                // 检查是否包含子网关编码前缀 (格式: {子网关编码}|{指令})
                String subGatewayCode = null;
                String actualCommand = data;

                if (data.contains("|")) {
                    String[] parts = data.split("\\|", 2);
                    if (parts.length == 2) {
                        subGatewayCode = parts[0];
                        actualCommand = parts[1];
                        Log.i(TAG, "【子网关指令】子网关编码: " + subGatewayCode);
                        Log.i(TAG, "【子网关指令】实际指令: " + actualCommand);
                    }
                }

                // 判断是否是Modbus指令
                if (isModbusCommand(actualCommand)) {
                    Log.i(TAG, "【接收数据】识别为Modbus指令");

                    // 解析Modbus数据（记录详细日志）
                    parseModbusData(actualCommand);

                    // 转发到本地设备或子网关
                    String deviceResponse;
                    if (subGatewayCode != null) {
                        // 转发到子网关
                        deviceResponse = forwardToSubGateway(subGatewayCode, actualCommand);
                    } else {
                        // 转发到本地设备
                        deviceResponse = forwardModbusToDevice(actualCommand);
                    }

                    // 只有成功响应才发送回云端
                    if (!deviceResponse.startsWith("err:")) {
                        Log.i(TAG, "【发送响应】发送设备响应到云端: " + deviceResponse);
                        send(deviceResponse);
                    } else {
                        // 错误响应：只记录日志，不发送给云端
                        Log.e(TAG, "【转发失败】设备响应错误，不发送给云端: " + deviceResponse);
                    }

                    // 不再调用callback,因为这是内部转发逻辑
                    return;
                }

                // 其他数据类型(注册响应、心跳响应等)
                if (data.matches("[0-9A-Fa-f]+")) {
                    Log.i(TAG, "【接收数据】十六进制数据: " + data);
                    parseModbusData(data);
                }

                // 通知上层回调
                if (callback != null) {
                    callback.onMessageReceived(data);
                }
            }

            @Override
            public void Print(String info) {
                Log.d(TAG, info);
            }
        });

        socketClient.start();
    }

    /**
     * 发送注册包
     * 格式: 8000041000|{网关编号}|{CCID}|{IMSI}|{坐标}|{DTU版本号}
     */
    private void sendRegisterPacket() {
        try {
            // 网关编号 = BT + IMEI
            String gatewayNumber = "BT" + SubeiDeviceInfo.getInstance().DeviceImei;

            // 版本号编码
            String version = SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceVersion;
            String hexVersion = encodeVersion(version);

            // 构建注册包
            String registerPacket = String.format(
                    "8000041000|%s|%s|%s|%s|%s",
                    gatewayNumber,  // 使用带BT前缀的网关编号
                    SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceCcid,
                    "", // IMSI留空
                    SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceLocation,
                    hexVersion
            );

            Log.i(TAG, "发送注册包: " + registerPacket);
            send(registerPacket);
            isRegistered = true;

        } catch (Exception e) {
            Log.e(TAG, "发送注册包失败: " + e.getMessage());
        }
    }

    /**
     * 启动心跳
     */
    private synchronized void startHeartbeat() {
        if (heartbeatPool != null) {
            return;
        }

        heartbeatPool = Executors.newScheduledThreadPool(1);
        heartbeatPool.scheduleAtFixedRate(new Runnable() {
            @Override
            public void run() {
                sendHeartbeat();
            }
        }, 60, 60, TimeUnit.SECONDS); // 60秒间隔

        Log.i(TAG, "心跳定时器已启动");
    }

    /**
     * 停止心跳
     */
    private synchronized void stopHeartbeat() {
        if (heartbeatPool != null) {
            heartbeatPool.shutdownNow();
            heartbeatPool = null;
            Log.i(TAG, "心跳定时器已停止");
        }
    }

    /**
     * 发送心跳包
     * 格式: 4000041000|{坐标}|{信号强度}
     */
    private void sendHeartbeat() {
        if (!isConnected || !isRegistered) {
            return;
        }

        try {
            // 信号强度编码
            String rssi = SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRssi;
            String hexStrength = encodeSignalStrength(rssi);

            // 构建心跳包
            String heartbeatPacket = String.format(
                    "4000041000|%s|%s",
                    SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceLocation,
                    hexStrength
            );

            Log.i(TAG, "发送心跳包: " + heartbeatPacket);
            send(heartbeatPacket);

        } catch (Exception e) {
            Log.e(TAG, "发送心跳包失败: " + e.getMessage());
        }
    }

    /**
     * 启动重连
     */
    private synchronized void startReconnect() {
        if (reconnectPool != null) {
            return;
        }

        reconnectPool = Executors.newScheduledThreadPool(1);
        reconnectPool.scheduleAtFixedRate(new Runnable() {
            @Override
            public void run() {
                Log.i(TAG, "尝试重连...");
                doConnect();
            }
        }, 0, 5, TimeUnit.SECONDS); // 5秒间隔

        Log.i(TAG, "重连定时器已启动");
    }

    /**
     * 停止重连
     */
    private synchronized void stopReconnect() {
        if (reconnectPool != null) {
            reconnectPool.shutdownNow();
            reconnectPool = null;
            Log.i(TAG, "重连定时器已停止");
        }
    }

    /**
     * 版本号编码: "3.0" → "030000"
     */
    private String encodeVersion(String version) {
        try {
            String[] parts = version.split("\\.");
            return String.format("%02X%02X%02X",
                    Integer.parseInt(parts.length > 0 ? parts[0] : "0"),
                    Integer.parseInt(parts.length > 1 ? parts[1] : "0"),
                    0
            );
        } catch (Exception e) {
            return "030000"; // 默认值
        }
    }

    /**
     * 信号强度编码: dBm值 → 0-32 → 十六进制
     */
    private String encodeSignalStrength(String rssiDbm) {
        try {
            int dbm = Integer.parseInt(rssiDbm);
            // dBm范围 -113 ~ -51 映射到 0 ~ 32
            int level = Math.max(0, Math.min(32, (dbm + 113) / 2));
            return String.format("%02X", level);
        } catch (Exception e) {
            return "00"; // 默认值
        }
    }

    /**
     * 字节数组转十六进制字符串(用于日志)
     */
    private String bytesToHex(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }

    /**
     * 解析Modbus数据
     * Modbus请求格式(16个十六进制字符,8字节):
     * - 0-1位: 站号 (1字节)
     * - 2-3位: 功能码 (1字节)
     * - 4-7位: 起始地址 (2字节)
     * - 8-11位: 寄存器数量 (2字节)
     * - 12-15位: CRC校验 (2字节)
     * <p>
     * Modbus响应格式(可变长度):
     * - 0-1位: 站号 (1字节)
     * - 2-3位: 功能码 (1字节)
     * - 4-5位: 字节数 (1字节)
     * - 6-(N-4)位: 数据 (N字节)
     * - 最后4位: CRC校验 (2字节)
     */
    private void parseModbusData(String hexData) {
        try {
            int length = hexData.length();

            if (length < 8) {
                Log.w(TAG, "【Modbus解析】数据长度不足: " + length + " 字符");
                return;
            }

            // 解析站号
            String stationId = hexData.substring(0, 2);
            Log.i(TAG, "【Modbus解析】站号: " + stationId);

            // 解析功能码
            String functionCode = hexData.substring(2, 4);
            String functionName = getModbusFunctionName(functionCode);
            Log.i(TAG, "【Modbus解析】功能码: " + functionCode + " (" + functionName + ")");

            // 根据长度判断是请求还是响应
            if (length == 16) {
                // Modbus请求 (8字节 = 16个十六进制字符)
                String startAddress = hexData.substring(4, 8);
                String quantity = hexData.substring(8, 12);
                String crc = hexData.substring(12, 16);

                Log.i(TAG, "【Modbus解析】类型: 请求");
                Log.i(TAG, "【Modbus解析】起始地址: 0x" + startAddress + " (" + Integer.parseInt(startAddress, 16) + ")");
                Log.i(TAG, "【Modbus解析】数量: 0x" + quantity + " (" + Integer.parseInt(quantity, 16) + ")");
                Log.i(TAG, "【Modbus解析】CRC: " + crc);

            } else {
                // Modbus响应 (可变长度)
                String byteCount = hexData.substring(4, 6);
                int dataByteCount = Integer.parseInt(byteCount, 16);

                Log.i(TAG, "【Modbus解析】类型: 响应");
                Log.i(TAG, "【Modbus解析】字节数: 0x" + byteCount + " (" + dataByteCount + ")");

                // 解析数据部分
                int dataEndIndex = 6 + dataByteCount * 2;
                if (dataEndIndex <= length - 4) {
                    String data = hexData.substring(6, dataEndIndex);
                    String crc = hexData.substring(dataEndIndex, dataEndIndex + 4);

                    Log.i(TAG, "【Modbus解析】数据: " + data);
                    Log.i(TAG, "【Modbus解析】CRC: " + crc);

                    // 如果是读寄存器响应,解析寄存器值
                    if (functionCode.equals("03") || functionCode.equals("04")) {
                        parseRegisterValues(data);
                    }
                } else {
                    Log.w(TAG, "【Modbus解析】数据长度异常");
                }
            }

        } catch (Exception e) {
            Log.e(TAG, "【Modbus解析】解析失败: " + e.getMessage());
        }
    }

    /**
     * 获取Modbus功能码名称
     */
    private String getModbusFunctionName(String functionCode) {
        switch (functionCode.toUpperCase()) {
            case "01":
                return "读线圈";
            case "02":
                return "读离散输入";
            case "03":
                return "读保持寄存器";
            case "04":
                return "读输入寄存器";
            case "05":
                return "写单个线圈";
            case "06":
                return "写单个寄存器";
            case "0F":
                return "写多个线圈";
            case "10":
                return "写多个寄存器";
            default:
                return "未知";
        }
    }

    /**
     * 解析寄存器值
     */
    private void parseRegisterValues(String data) {
        try {
            int registerCount = data.length() / 4;
            Log.i(TAG, "【Modbus解析】寄存器数量: " + registerCount);

            for (int i = 0; i < registerCount; i++) {
                String registerHex = data.substring(i * 4, (i + 1) * 4);
                int registerValue = Integer.parseInt(registerHex, 16);
                Log.i(TAG, "【Modbus解析】寄存器[" + i + "]: 0x" + registerHex + " (" + registerValue + ")");
            }
        } catch (Exception e) {
            Log.e(TAG, "【Modbus解析】解析寄存器值失败: " + e.getMessage());
        }
    }

    /**
     * 判断是否是Modbus指令
     * Modbus指令特征:
     * 1. 长度为16个十六进制字符(8字节)
     * 2. 全部是十六进制字符
     * 3. 不包含分隔符 |
     */
    private boolean isModbusCommand(String data) {
        if (data == null || data.length() != 16) {
            return false;
        }

        // 检查是否全部是十六进制字符
        if (!data.matches("[0-9A-Fa-f]{16}")) {
            return false;
        }

        // 排除注册包和心跳包(它们包含|分隔符)
        if (data.contains("|")) {
            return false;
        }

        return true;
    }

    /**
     * 转发Modbus指令到本地TCP Server设备
     * @param modbusCommand Modbus指令(16个十六进制字符,含CRC)
     * @return 设备响应数据
     */
    private String forwardModbusToDevice(String modbusCommand) {
        try {
            Log.i(TAG, "========================================");
            Log.i(TAG, "【转发指令】收到云端Modbus指令");
            Log.i(TAG, "【转发指令】指令内容: " + modbusCommand);

            // 获取SocketServer实例
            SocketServer socketServer = getSocketServer();
            if (socketServer == null) {
                Log.e(TAG, "【转发失败】本地TCP Server未初始化");
                return "err:本地服务器未启动";
            }

            // 获取连接的设备列表
            if (socketServer.clients.isEmpty()) {
                Log.w(TAG, "【转发失败】没有连接的设备");
                return "err:无设备连接";
            }

            // 转发到第一个连接的设备（网关设备）
            String deviceIp = socketServer.clients.keySet().iterator().next();
            Log.i(TAG, "【转发指令】目标设备: " + deviceIp);

            // 发送指令并等待响应（最多1秒）
            String response = socketServer.sendMessage(deviceIp, "Modbus", modbusCommand);

            Log.i(TAG, "【转发指令】设备响应: " + response);
            Log.i(TAG, "========================================");

            return response;

        } catch (Exception e) {
            Log.e(TAG, "【转发失败】转发Modbus指令失败: " + e.getMessage());
            e.printStackTrace();
            return "err:转发异常-" + e.getMessage();
        }
    }

    /**
     * 转发Modbus指令到子网关
     * @param subGatewayCode 子网关编码
     * @param modbusCommand Modbus指令(16个十六进制字符,含CRC)
     * @return 设备响应数据
     */
    private String forwardToSubGateway(String subGatewayCode, String modbusCommand) {
        try {
            Log.i(TAG, "========================================");
            Log.i(TAG, "【转发子网关】收到云端Modbus指令");
            Log.i(TAG, "【转发子网关】子网关编码: " + subGatewayCode);
            Log.i(TAG, "【转发子网关】指令内容: " + modbusCommand);

            // 获取SocketServer实例
            SocketServer socketServer = getSocketServer();
            if (socketServer == null) {
                Log.e(TAG, "【转发失败】本地TCP Server未初始化");
                return "err:本地服务器未启动";
            }

            // 通过子网关编码查找子网关IP
            String subGatewayIp = findSubGatewayIp(subGatewayCode);
            if (subGatewayIp == null) {
                Log.w(TAG, "【转发失败】子网关未连接: " + subGatewayCode);
                return "err:子网关未连接";
            }

            Log.i(TAG, "【转发子网关】目标子网关IP: " + subGatewayIp);

            // 发送指令并等待响应
            String response = socketServer.sendMessage(subGatewayIp, "Modbus", modbusCommand);

            Log.i(TAG, "【转发子网关】子网关响应: " + response);
            Log.i(TAG, "========================================");

            return response;

        } catch (Exception e) {
            Log.e(TAG, "【转发失败】转发到子网关失败: " + e.getMessage());
            e.printStackTrace();
            return "err:转发异常-" + e.getMessage();
        }
    }

    /**
     * 通过子网关编码查找子网关IP
     * @param subGatewayCode 子网关编码
     * @return 子网关IP,如果未找到返回null
     */
    private String findSubGatewayIp(String subGatewayCode) {
        try {
            // 从DeviceGatways中查找子网关
            DeviceGatways.Item gateway = SubeiDeviceInfo.getInstance().deviceGatways.Get(subGatewayCode);

            if (gateway != null && gateway.GatwayStatus == 1) {
                // 子网关在线,返回IP
                Log.i(TAG, "【查找子网关】找到子网关: " + subGatewayCode + " -> " + gateway.GatwayIp);
                return gateway.GatwayIp;
            } else {
                Log.w(TAG, "【查找子网关】子网关不在线或不存在: " + subGatewayCode);
                return null;
            }
        } catch (Exception e) {
            Log.e(TAG, "【查找子网关】查找失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 获取SocketServer实例
     * @return SocketServer实例
     */
    private SocketServer getSocketServer() {
        return SubeiDeviceIotTcp.getInstance().getSocketServer();
    }

    /**
     * 获取设备列表并初始化DeviceGatways
     */
    private void initDeviceListAndGatways() {
        // 防止重复初始化
        synchronized (this) {
            if (isDeviceListInitialized) {
                Log.w(TAG, "【初始化设备】设备列表已初始化,跳过重复初始化");
                return;
            }
            isDeviceListInitialized = true;
        }

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Log.i(TAG, "========================================");
                    Log.i(TAG, "【初始化设备】开始获取设备列表");

                    // 从后端获取设备列表
                    com.subei.bt.data.EntityIot.RootDevice rootDevice = com.subei.bt.data.EntityIot.RootDevice.Get();

                    // 详细日志
                    Log.i(TAG, "【初始化设备】rootDevice是否为null: " + (rootDevice == null));
                    if (rootDevice != null) {
                        Log.i(TAG, "【初始化设备】rootDevice.success: " + rootDevice.success);
                        Log.i(TAG, "【初始化设备】rootDevice.code: " + rootDevice.code);
                        Log.i(TAG, "【初始化设备】rootDevice.message: " + rootDevice.message);
                        Log.i(TAG, "【初始化设备】rootDevice.data是否为null: " + (rootDevice.data == null));
                        if (rootDevice.data != null) {
                            Log.i(TAG, "【初始化设备】rootDevice.data.devices是否为null: " + (rootDevice.data.devices == null));
                            if (rootDevice.data.devices != null) {
                                Log.i(TAG, "【初始化设备】rootDevice.data.devices.size: " + rootDevice.data.devices.size());
                            }
                        }
                    }

                    if (rootDevice == null || !rootDevice.success) {
                        Log.e(TAG, "【初始化设备】获取设备列表失败");
                        Log.i(TAG, "========================================");
                        return;
                    }

                    if (rootDevice.data == null || rootDevice.data.devices == null) {
                        Log.w(TAG, "【初始化设备】设备列表为空");
                        Log.i(TAG, "========================================");
                        return;
                    }

                    Log.i(TAG, "【初始化设备】获取到设备数量: " + rootDevice.data.devices.size());

                    // 初始化DeviceTaps和DeviceGatways
                    com.subei.bt.data.EntityIot._task.InitTapsRows(mContext, rootDevice.data.devices);

                    Log.i(TAG, "【初始化设备】初始化完成");
                    Log.i(TAG, "========================================");

                } catch (Exception e) {
                    Log.e(TAG, "【初始化设备】初始化失败: " + e.getMessage());
                    e.printStackTrace();
                    // 初始化失败,重置标志位,允许下次重试
                    synchronized (CloudTcpClient.this) {
                        isDeviceListInitialized = false;
                    }
                }
            }
        }).start();
    }
}
