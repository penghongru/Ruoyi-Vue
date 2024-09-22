package com.ruoyi.business.storage.service.impl;

import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class SerialService {


    /**
     * 获取当前所有串口
     *
     * @return
     */
    public List<SerialPort> findCommPorts() {
        return Stream.of(SerialPort.getCommPorts()).collect(Collectors.toList());
    }


    /**
     * 向串口写入数据
     *
     * @param serialPort
     * @param data
     */
    public void writeData2Port(SerialPort serialPort, String data) {
        if (serialPort == null || !serialPort.isOpen() || StringUtils.isEmpty(data)) {
            return;
        }
        byte[] bytes = data.getBytes();
        serialPort.writeBytes(bytes, bytes.length);
    }

    /**
     * 读取串口数据
     *
     * @param serialPort
     * @return
     */
    public String readData4Port(SerialPort serialPort) {
        if (serialPort == null || !serialPort.isOpen() || serialPort.bytesAvailable() <= 0) {
            return "";
        }
        byte[] bytes = new byte[serialPort.bytesAvailable()];
        serialPort.readBytes(bytes, bytes.length);
        return new String(bytes);
    }

    /**
     * 添加串口监听器
     *
     * @param serialPort
     * @param serialPortDataListener
     */
    public void addPortListener(SerialPort serialPort, SerialPortDataListener serialPortDataListener) {
        if (serialPort == null || !serialPort.isOpen() || serialPortDataListener == null) {
            return;
        }
        serialPort.addDataListener(serialPortDataListener);
    }


}
