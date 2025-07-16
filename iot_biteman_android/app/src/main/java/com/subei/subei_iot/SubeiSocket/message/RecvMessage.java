package com.subei.subei_iot.SubeiSocket.message;


import com.subei.subei_tools.commonDate.SubeiDateUtils;

public class RecvMessage implements IMessage {
    
    private String command;
    private String message;

    public RecvMessage(String command) {
        this.command = command;
        this.message = SubeiDateUtils.getStringDate() + "    收到命令：" + command;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public boolean isToSend() {
        return false;
    }
}
