package com.subei.subei_iot.SubeiSocket.SocketTcp;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.Executors;

public class SocketClient {

    private String ipString = "127.0.0.1";   // 服务器端ip
    private int port = 37280;                // 服务器端口

    public Socket socket;
    public SocketCallBack call;                // 数据接收回调方法

    public SocketClient(String ipString, int port, SocketCallBack socketCallBack) {
        this.call = socketCallBack;
        if (ipString != null) this.ipString = ipString;
        if (port >= 0) this.port = port;
    }

    /**
     * 创建Socket并连接
     */
    public void start() {

        if (socket != null && socket.isConnected()) return;

        Executors.newCachedThreadPool().execute(new Runnable() {
            @Override
            public void run() {

                try {
                    // 先清理旧的socket(如果存在但已断开)
                    if (socket != null && !socket.isConnected()) {
                        try {
                            socket.close();
                        } catch (Exception e) {
                            // 忽略关闭异常
                        }
                        socket = null;
                    }

                    // 创建新连接
                    if (socket == null) {
                        InetAddress ip = InetAddress.getByName(ipString);
                        socket = new Socket(ip, port);

                        if (call != null) {
                            call.Print("服务器已连接 -> " + ip + ":" + port);
                            call.onSocketConnSuccess();
                        }

                    }
                } catch (Exception ex) {
                    if (call != null) {

                        call.Print("连接服务器失败 " + ex.toString()); // 连接失败
                        call.onSocketConnFail(ex.toString());

                        try {
                            //Thread.sleep(3000);
                            //start();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                // Socket接收数据
                try {
                    if (socket != null) {

                        InputStream inputStream = socket.getInputStream();

                        int len = -1;
                        int length = 1024 * 1000;
                        byte[] buffer = new byte[length];        // 3M缓存

                        while (socket.isConnected() && (len = inputStream.read(buffer)) != -1) {

                            // 将接收到的字节数组转换为数据
                            byte[] receivedBytes = new byte[len];
                            System.arraycopy(buffer, 0, receivedBytes, 0, len);

                            // 尝试判断是文本数据还是二进制数据
                            String data = convertBytesToString(receivedBytes);

                            //call.Print("机器接收部分信息 -> " + "【" + data.length() + "】" + data);
                            call.onSocketResponse(data);

//                            // 通过回调接口将获取到的数据推送出去
//                            if (call != null && (data.indexOf("\n") > -1 || data.indexOf("\r") > -1 || readCount >= length)) {
//
//                                String jsonData = "";
//
//                                try {
//
//                                    String[] jsons = readData.split("\r");
//                                    for (int i = 0; i < jsons.length - 1; i++) {
//                                        if (i < jsons.length - 1) {
//                                            jsonData = jsons[i];
//                                            call.Print("----");
//                                            call.Print("----");
//                                            call.Print("机器接收完整信息 -> " + jsonData);
//                                            //call.onSocketResponse(jsonData);
//                                        }
//                                    }
//
//                                    if (jsons.length > 1) {
//                                        jsonData = jsons[jsons.length - 1];
//                                        if (jsonData.trim().endsWith("}")) {
//
//                                            call.Print("----");
//                                            call.Print("----");
//                                            call.Print("机器接收完整信息 -> " + jsonData);
//                                            //call.onSocketResponse(jsonData);
//                                            readData = "";
//
//                                        } else {
//                                            readData = jsonData;
//                                        }
//                                    }
//
//                                } catch (Exception ex) {
//                                    SubeiLogs.e("机器人通讯", "严重错误----" + jsonData + "-----" + ex.getMessage());
//                                }
//
//
//                            }

                        }

                        // 循环结束,说明连接已断开
                        if (call != null) {
                            call.Print("连接已断开");
                            call.onSocketDisconnect();
                        }

                    }
                } catch (Exception ex) {
                    if (call != null) {
                        call.Print("接收socket信息失败-----" + ex.toString());
                        // 发生异常也认为是断开连接
                        call.onSocketDisconnect();
                    }
                }
            }
        });

    }

    /**
     * 发送信息
     */
    public void Send(String data) {
        try {
            if (socket != null && socket.isConnected()) {

                byte[] bytes = data.getBytes();
                OutputStream outputStream = socket.getOutputStream();
                outputStream.write(bytes);

                if (call != null) call.Print("发送信息 -> " + data);

            } else {
                if (call != null) call.Print("未连接服务器！清先连接后，再发送。");
            }
        } catch (Exception ex) {
            if (call != null) call.Print("发送socket信息失败！----"+ex.getMessage());
        }
    }

    /**
     * 发送字节数组
     */
    public void Send(byte[] data) {
        try {
            if (socket != null && socket.isConnected()) {

                OutputStream outputStream = socket.getOutputStream();
                outputStream.write(data);

                if (call != null) call.Print("发送字节数据 -> " + data.length + " bytes");

            } else {
                if (call != null) call.Print("未连接服务器！清先连接后，再发送。");
            }
        } catch (Exception ex) {
            if (call != null) call.Print("发送socket字节数据失败！----"+ex.getMessage());
        }
    }

    /**
     * 断开Socket
     */
    public void disconnect() {
        try {
            if (socket != null) {
                // 无论socket是否连接,都尝试关闭
                try {
                    if (!socket.isClosed()) {
                        socket.close();
                    }
                } catch (Exception e) {
                    // 忽略关闭异常
                }
                socket = null;

                if (call != null) call.Print("服务器已断开！ ");
            }
        } catch (Exception ex) {
            if (call != null) call.Print("断开socket失败!");
        }
    }

    /**
     * 将字节数组转换为字符串
     * 智能判断是文本数据还是二进制数据
     * - 如果是可打印的ASCII字符,则转换为字符串
     * - 如果包含不可打印字符,则转换为十六进制字符串
     */
    private String convertBytesToString(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }

        // 检查是否所有字节都是可打印的ASCII字符或常见的文本字符
        boolean isText = true;
        for (byte b : bytes) {
            // 可打印ASCII字符范围: 32-126
            // 常见控制字符: \t(9), \n(10), \r(13)
            if (!((b >= 32 && b <= 126) || b == 9 || b == 10 || b == 13)) {
                isText = false;
                break;
            }
        }

        if (isText) {
            // 文本数据,直接转换为字符串
            return new String(bytes);
        } else {
            // 二进制数据,转换为十六进制字符串
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02X", b));
            }
            return sb.toString();
        }
    }
}
