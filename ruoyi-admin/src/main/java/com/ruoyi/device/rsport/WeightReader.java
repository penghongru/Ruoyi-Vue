package com.ruoyi.device.rsport;

import com.ruoyi.system.service.ISysConfigService;
import gnu.io.PortInUseException;
import gnu.io.SerialPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

@Component
public class WeightReader {
    private static final Logger LOGGER = LoggerFactory.getLogger(WeightReader.class);
    @Resource
    private ISysConfigService configService;

    private SerialPort serialPort;

    private StringBuilder income =  new StringBuilder();

    public SerialPort getSerialPort() {
        return serialPort;
    }

    public void setSerialPort(SerialPort serialPort) {
        this.serialPort = serialPort;
    }

    @PostConstruct
    public void init() throws PortInUseException {
        try {
            String portName = configService.selectConfigByKey("sys.weight.device.port");
            serialPort = RS485Util.openPort(portName, 9600);
        } catch (Exception e) {
            LOGGER.error("初始化开启端口失败",e);
        }
    }

    @Scheduled(fixedRate = 500)
    public void readWeight() {
        if (serialPort == null) {
            return;
        }
        byte[] bytes = RS485Util.readFromPort(serialPort);
        income.append(RS485Util.byte2Hex(bytes));
        boolean result = RS485Util.parseIncome(income.toString().trim());
        if (result) {
            income.delete(0, income.length());
        }
    }

}
