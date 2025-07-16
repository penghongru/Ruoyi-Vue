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

                // Socket接收数据(本读取方法要求数据必须有换行符)
                try {
                    if (socket != null) {

                        InputStream inputStream = socket.getInputStream();

                        int len = -1;
                        int length = 1024 * 1000;
                        byte[] buffer = new byte[length];        // 3M缓存

                        while (socket.isConnected() && (len = inputStream.read(buffer)) != -1) {

                            String data = new String(buffer, 0, len);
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

                    }
                } catch (Exception ex) {
                    if (call != null) call.Print("接收socket信息失败-----" + ex.toString()); // 连接失败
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
     * 断开Socket
     */
    public void disconnect() {
        try {
            if (socket != null && socket.isConnected()) {

                socket.close();
                socket = null;

                if (call != null) call.Print("服务器已断开！ ");
            }
        } catch (Exception ex) {
            if (call != null) call.Print("断开socket失败!");
        }
    }
}
