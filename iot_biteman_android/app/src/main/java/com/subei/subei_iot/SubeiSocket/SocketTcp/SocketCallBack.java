package com.subei.subei_iot.SubeiSocket.SocketTcp;


public abstract class SocketCallBack
{

    public abstract void onSocketConnSuccess() throws InterruptedException;
    public abstract void onSocketConnFail(String info);
    public abstract void onSocketDisconnect();
    public abstract void onSocketResponse(String data);
    public abstract void Print(String info);

}