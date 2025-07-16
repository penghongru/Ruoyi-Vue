package com.subei.subei_iot.SubeiSocket.message;


import com.subei.subei_tools.commonDate.SubeiDateUtils;

/**
 * 发送的日志
 */

public class SendMessage implements IMessage {

    private String command;
    private String message;

    public SendMessage(String command) {
        this.command = command;
        this.message = SubeiDateUtils.getStringDate() + "    发送命令：" + command;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public boolean isToSend() {
        return true;
    }
}
