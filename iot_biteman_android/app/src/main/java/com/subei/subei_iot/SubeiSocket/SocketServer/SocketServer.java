package com.subei.subei_iot.SubeiSocket.SocketServer;

import android.os.SystemClock;

import com.subei.tools.commonLog.SubeiLogs;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.tools.common.SubeiByteUtil;
import com.subei.tools.common.SubeiCommon;
import com.subei.tools.common.SubeiReturnMessage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class SocketServer {

    public static String TAG = "本地Socket";
    int port = 6001;
    boolean isHex = true;
    public Map<String, Socket> clients = new HashMap<>();
    public Map<String, String> Ats = new HashMap<>();
    public Map<String, String> Ats_Rx = new HashMap<>();

    public ServerThread serverThread = null;
    public SocketServerCallback serverCallback = null;

    public void StardServer(SocketServerCallback callback) {

        SubeiLogs.d(TAG, "服务开启准备");
        serverCallback = callback;

        if (serverThread == null) {
            start();
        } else {
            SubeiLogs.d(TAG, "服务已经开启");
        }

    }

    private class ServerThread implements Runnable {

        private ServerSocket server;
        private boolean isExit = false;

        ServerThread() throws IOException {
            server = new ServerSocket(port);
            SubeiLogs.w(TAG, "服务创建成功---" + SubeiCommon.GetLocalIPAddress() + "---" + port);
        }

        @Override
        public void run() {
            while (!isExit) {
                try {

                    if (server.isClosed()) {
                        SubeiLogs.e(TAG, "服务已经关闭---" + server.toString());
                    } else {

                        final Socket socket = server.accept();
                        if (socket != null) {

                            final String address = socket.getRemoteSocketAddress().toString();
                            SubeiLogs.w(TAG, "成功连接设备---" + address);

                            synchronized (this) {
                                clients.put(address, socket);
                                SubeiLogs.i(TAG, "【设备连接】当前连接设备数: " + clients.size());
                            }

                            new Thread(new Runnable() {
                                @Override
                                public void run() {
                                    try {

                                        InputStream inputStream = socket.getInputStream();
                                        byte[] bytes = new byte[1024];
                                        int len;

                                        while ((len = inputStream.read(bytes)) != -1) {

                                            String text = "";
                                            if (isHex) {
                                                byte[] bs = new byte[len];
                                                System.arraycopy(bytes, 0, bs, 0, len);
                                                text = SubeiByteUtil.byte2Hex(bs);
                                            } else {
                                                text = new String(bytes, 0, len);
                                            }

                                            //判断是否发送的指令
                                            if (Ats.containsKey(address)) {

                                                /////////////////////////////////////////////////////
                                                SubeiLogs.i(TAG, "【设备响应】收到设备响应: " + address + " -> " + text);
                                                Ats_Rx.put(address, text);

                                            } else {

                                                /////////////////////////////////////////////////////

                                                SubeiLogs.w(TAG, "收到指令数据：" + text);

                                                String textTo = serverCallback.onReceive(address, text);
                                                if (textTo.equals("")) textTo = text;
                                                returnMessage(socket, textTo);

                                                SubeiLogs.w(TAG, "回复指令数据：" + textTo);
                                            }

                                        }

                                    } catch (IOException e) {
                                        SubeiLogs.e(TAG, "出现异常错误：" + e.getMessage());
                                        e.printStackTrace();
                                    }
                                }
                            }).start();

                        }

                    }


                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        private void stop() {
            isExit = false;
            if (server != null) {
                try {
                    server.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    //////////////////////////////////////////////////////////////////

    public void sendMessage(String AtName, String AtText) {
        try {
            for (Socket socket : clients.values()) {
                sendMessage(socket, AtName, AtText);
            }
        } catch (Exception ex) {
        }
    }

    public String sendMessage(String ip, String AtName, String AtText) {
        Socket socket = GetSocket(ip);
        if (socket == null) {
            SubeiLogs.e(TAG, "【发送失败】未找到设备: " + ip + ", 当前连接设备数: " + clients.size());
            return "err:无连接";
        }

        // 检查socket连接状态
        boolean isConnected = socket.isConnected();
        boolean isClosed = socket.isClosed();
        SubeiLogs.i(TAG, "【设备状态】IP: " + ip + ", isConnected: " + isConnected + ", isClosed: " + isClosed);

        return sendMessage(socket, AtName, AtText);
    }

    public String sendMessage(Socket socket, String AtName, String AtText) {

        String ip = "";
        String hexRx = "";
        SubeiLogs.w(TAG, "指令发送开始：" + AtName + "---" + AtText);

        try {

            ip = socket.getRemoteSocketAddress().toString();
            if (Ats.containsKey(ip)) return "err:发送中";

            Ats.put(ip, AtName + "," + AtText);
            Ats_Rx.remove(ip);

            /////////////////////////////////////////////////

            byte[] tx;
            if (isHex) {
                tx = SubeiByteUtil.hex2Byte(AtText);
            } else {
                tx = AtText.getBytes("utf-8");
            }

            new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                @Override
                public SubeiReturnMessage onTask() {
                    try {
                        OutputStream outputStream = socket.getOutputStream();
                        outputStream.write(tx);
                        outputStream.flush();
                    } catch (Exception ex) {
                    }
                    return null;
                }

                @Override
                public void onFinish(SubeiReturnMessage result) {

                }
            });

            /////////////////////////////////////////////////

            int timeout = 3000;  // 增加超时时间到3秒
            while (timeout > 0) {
                if (Ats_Rx.containsKey(ip)) {
                    hexRx = Ats_Rx.get(ip);
                    SubeiLogs.i(TAG, "【设备响应】收到响应,耗时: " + (3000 - timeout) + "ms");
                    break;
                }
                timeout -= 10;
                SystemClock.sleep(10);
            }

            if (hexRx.equals("")) hexRx = "err:回复超时";
            SubeiLogs.w(TAG, "指令发送回复：" + AtName + "---" + hexRx);

        } catch (Exception ex) {
            SubeiLogs.e(TAG, "指令发送出错：" + AtName + "---" + ex.getMessage());
        } finally {
            Ats.remove(ip);
            Ats_Rx.remove(ip);
        }

        return hexRx;
    }

    public void returnMessage(Socket socket, String AtText) {
        try {

            byte[] rx;
            if (isHex) {
                rx = SubeiByteUtil.hex2Byte(AtText);
            } else {
                rx = AtText.getBytes("utf-8");
            }

            OutputStream outputStream = socket.getOutputStream();
            outputStream.write(rx);
            outputStream.flush();

        } catch (Exception ex) {

        }
    }

    //////////////////////////////////////////////////////////////////

    public Socket GetSocket(String ip) {
        return clients.get(ip);
    }

    private void start() {
        try {
            new Thread(serverThread = new ServerThread()).start();
            SubeiLogs.d(TAG, "服务开启成功");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void close() {
        for (Socket socket : clients.values()) {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        serverThread.stop();
        serverThread = null;
        clients.clear();
    }


}