package com.subei.subei_iot.SubeiSocket.SocketServer;


public interface SocketServerCallback {
    String onReceive(String ip, String data);
    void onDisconnected(String ip);
}