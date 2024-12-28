package com.ruoyi.device.rsport;

import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import gnu.io.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@SuppressWarnings("all")
public class RS485Util {
    private static final Logger LOGGER = LoggerFactory.getLogger(RS485Util.class);

    private static String currentWeight = "0.0";
    private static String currentUnit = "kg";

    public static void main(String[] args) {
        parseIncome("02   2D  30  20  20  20  38  33  34  B6  20  20  30  30  30  30  0D  ");
    }

    public static String getCurrentWeight() {
        return currentWeight;
    }

    public static String getCurrentUnit() {
        return currentUnit;
    }

    public static boolean parseIncome(String income) {
        boolean result = false;
        String[] split = income.split("02");
        for (String common : split) {
            List<String> codes = StreamUtil.of(Arrays.asList(common.split("  ")))
                    .filter(StringUtils::isNotEmpty)
                    .limit(15)
                    .collect(Collectors.toList());
            if (codes.size() < 15) {
                continue;
            }
            StringBuilder weightBuilder = new StringBuilder();
            weightBuilder.append(hex2Char(codes.get(3)));
            weightBuilder.append(hex2Char(codes.get(4)));
            weightBuilder.append(hex2Char(codes.get(5)));
            weightBuilder.append(hex2Char(codes.get(6)));
            weightBuilder.append(hex2Char(codes.get(7)));
            weightBuilder.append(hex2Char(codes.get(8)));
            String weightStr = null;
            String statusA = hexStr2BinStr(codes.get(0));
            switch (statusA.substring(statusA.length() - 3, statusA.length())) {
                case "001":
                    weightStr = weightBuilder.append("0").toString();
                    break;
                case "010":
                    weightStr = weightBuilder.toString();
                    break;
                case "011":
                    weightStr = weightBuilder.insert(weightBuilder.length() - 1, ".").toString();
                    break;
                case "100":
                    weightStr = weightBuilder.insert(weightBuilder.length() - 2, ".").toString();
                    break;
                case "101":
                    weightStr = weightBuilder.insert(weightBuilder.length() - 3, ".").toString();
                    break;
                case "110":
                    weightStr = weightBuilder.insert(weightBuilder.length() - 4, ".").toString();
                    break;
                default:
                    break;

            }
            if (weightStr == null) {
                continue;
            }
            try {
                currentUnit = "吨";
                String statusB = hexStr2BinStr(codes.get(1));
                if ("0".equals(statusB.charAt(3))) {
                    BigDecimal b = new BigDecimal((Double.parseDouble(weightStr) / 2.2046f / 1000.0));
                    currentWeight = String.valueOf(b.setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue());
                } else {
                    BigDecimal b = new BigDecimal((Double.parseDouble(weightStr)  / 1000.0));
                    currentWeight = String.valueOf(b.setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue());
                }
                result = true;
            } catch (Exception e) {

            }
        }
        return result;
    }

    public static String hex2Char(String hexStr) {
        int ascii = Integer.parseInt(hexStr, 16);
        char c = (char) ascii;
        return String.valueOf(c);
    }


    public static String byte2Hex(byte[] bytes) {
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < bytes.length; i++) {
            String hex = Integer.toHexString(bytes[i] & 0xFF);
            if (hex.length() == 1) {
                hex = '0' + hex;
            }
            sbf.append(hex.toUpperCase() + "  ");
        }
        return sbf.toString().trim();
    }


    /**
     * 查找所有可用端口
     *
     * @return 可用端口名称列表
     */
    public static final List<String> findPort() {
        // 获得当前所有可用串口
        Enumeration<CommPortIdentifier> portList = CommPortIdentifier.getPortIdentifiers();
        List<String> portNameList = new ArrayList<>();
        // 将可用串口名添加到List并返回该List
        while (portList.hasMoreElements()) {
            Optional.of(portList)
                    .map(Enumeration::nextElement)
                    .map(CommPortIdentifier::getName)
                    .ifPresent(portNameList::add);
        }
        return portNameList;
    }

    /**
     * 打开串口
     *
     * @param portName 端口名称
     * @param baudrate 波特率
     * @return 串口对象
     */
    public static final SerialPort openPort(String portName, int baudrate) throws PortInUseException {
        try {
            // 通过端口名识别端口
            CommPortIdentifier portIdentifier = CommPortIdentifier.getPortIdentifier(portName);
            // 打开端口，并给端口名字和一个timeout（打开操作的超时时间）
            CommPort commPort = portIdentifier.open(portName, 2000);
            // 判断是不是串口
            if (commPort instanceof SerialPort) {
                SerialPort serialPort = (SerialPort) commPort;
                try {
                    // 设置一下串口的波特率等参数
                    // 数据位：8
                    // 停止位：1
                    // 校验位：None
                    serialPort.setSerialPortParams(baudrate, SerialPort.DATABITS_8, SerialPort.STOPBITS_1,
                            SerialPort.PARITY_NONE);
                } catch (UnsupportedCommOperationException e) {
                    e.printStackTrace();
                }
                return serialPort;
            }
        } catch (NoSuchPortException e1) {
            e1.printStackTrace();
        }
        return null;
    }

    /**
     * 关闭串口
     *
     * @param serialPort 待关闭的串口对象
     */
    public static void closePort(SerialPort serialPort) {
        if (serialPort != null) {
            serialPort.close();
        }
    }

    /**
     * 向串口发送数据
     *
     * @param serialPort 串口对象
     * @param order      待发送数据
     */
    public static void sendToPort(SerialPort serialPort, byte[] order) {
        OutputStream out = null;
        try {
            out = serialPort.getOutputStream();
            out.write(order);
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (out != null) {
                    out.close();
                    out = null;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 从串口读取数据
     *
     * @param serialPort 当前已建立连接的SerialPort对象
     * @return 读取到的数据
     */
    public static byte[] readFromPort(SerialPort serialPort) {
        InputStream in = null;
        byte[] bytes = {};
        try {
            in = serialPort.getInputStream();
            // 缓冲区大小为一个字节
            byte[] readBuffer = new byte[1];
            int bytesNum = in.read(readBuffer);
            while (bytesNum > 0) {
                bytes = byteMerger(bytes, readBuffer);
                bytesNum = in.read(readBuffer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (in != null) {
                    in.close();
                    in = null;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return bytes;
    }

    /**
     * 添加监听器
     *
     * @param port     串口对象
     * @param listener 串口监听器
     */
    public static void addListener(SerialPort serialPort, DataAvailableListener listener) {
        try {
            // 给串口添加监听器
            serialPort.addEventListener(new SerialPortListener(listener));
            // 设置当有数据到达时唤醒监听接收线程
            serialPort.notifyOnDataAvailable(true);
            // 设置当通信中断时唤醒中断线程
            serialPort.notifyOnBreakInterrupt(true);
        } catch (TooManyListenersException e) {
            LOGGER.error("TooManyListenersException", e);
        }
    }

    public static class SerialPortListener implements SerialPortEventListener {

        private DataAvailableListener mDataAvailableListener;

        public SerialPortListener(DataAvailableListener mDataAvailableListener) {
            this.mDataAvailableListener = mDataAvailableListener;
        }

        public void serialEvent(SerialPortEvent serialPortEvent) {
            switch (serialPortEvent.getEventType()) {
                case SerialPortEvent.DATA_AVAILABLE: // 1.串口存在有效数据
                    if (mDataAvailableListener != null) {
                        mDataAvailableListener.dataAvailable();
                    }
                    break;

                case SerialPortEvent.OUTPUT_BUFFER_EMPTY: // 2.输出缓冲区已清空
                    break;

                case SerialPortEvent.CTS: // 3.清除待发送数据
                    break;

                case SerialPortEvent.DSR: // 4.待发送数据准备好了
                    break;

                case SerialPortEvent.RI: // 5.振铃指示
                    break;

                case SerialPortEvent.CD: // 6.载波检测
                    break;

                case SerialPortEvent.OE: // 7.溢位（溢出）错误
                    break;

                case SerialPortEvent.PE: // 8.奇偶校验错误
                    break;

                case SerialPortEvent.FE: // 9.帧错误
                    break;

                case SerialPortEvent.BI: // 10.通讯中断
                    LOGGER.error("与串口设备通讯中断");
                    break;

                default:
                    break;
            }
        }
    }

    /**
     * 串口存在有效数据监听
     */
    public interface DataAvailableListener {
        /**
         * 串口存在有效数据
         */
        void dataAvailable();
    }

    public static byte[] byteMerger(byte[] bt1, byte[] bt2) {
        byte[] bt3 = new byte[bt1.length + bt2.length];
        int i = 0;
        for (byte bt : bt1) {
            bt3[i] = bt;
            i++;
        }

        for (byte bt : bt2) {
            bt3[i] = bt;
            i++;
        }
        return bt3;
    }

    private static String hexStr = "0123456789ABCDEF";
    private static String[] binaryArray =
            {"0000", "0001", "0010", "0011",
                    "0100", "0101", "0110", "0111",
                    "1000", "1001", "1010", "1011",
                    "1100", "1101", "1110", "1111"};

    /**
     * @param str
     * @return 二进制数组转换为二进制字符串   2-2
     */
    public static String bytes2BinStr(byte[] bArray) {

        String outStr = "";
        int pos = 0;
        for (byte b : bArray) {
            //高四位
            pos = (b & 0xF0) >> 4;
            outStr += binaryArray[pos];
            //低四位
            pos = b & 0x0F;
            outStr += binaryArray[pos];
        }
        return outStr;
    }

    /**
     * @param bytes
     * @return 将二进制数组转换为十六进制字符串  2-16
     */
    public static String bin2HexStr(byte[] bytes) {

        String result = "";
        String hex = "";
        for (int i = 0; i < bytes.length; i++) {
            //字节高4位
            hex = String.valueOf(hexStr.charAt((bytes[i] & 0xF0) >> 4));
            //字节低4位
            hex += String.valueOf(hexStr.charAt(bytes[i] & 0x0F));
            result += hex;  //+" "
        }
        return result;
    }

    /**
     * @param hexString
     * @return 将十六进制转换为二进制字节数组   16-2
     */
    public static byte[] hexStr2BinArr(String hexString) {
        //hexString的长度对2取整，作为bytes的长度
        int len = hexString.length() / 2;
        byte[] bytes = new byte[len];
        byte high = 0;//字节高四位
        byte low = 0;//字节低四位
        for (int i = 0; i < len; i++) {
            //右移四位得到高位
            high = (byte) ((hexStr.indexOf(hexString.charAt(2 * i))) << 4);
            low = (byte) hexStr.indexOf(hexString.charAt(2 * i + 1));
            bytes[i] = (byte) (high | low);//高地位做或运算
        }
        return bytes;
    }

    /**
     * @param hexString
     * @return 将十六进制转换为二进制字符串   16-2
     */
    public static String hexStr2BinStr(String hexString) {
        return bytes2BinStr(hexStr2BinArr(hexString));
    }

}
