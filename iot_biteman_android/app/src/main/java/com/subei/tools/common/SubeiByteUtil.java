package com.subei.tools.common;

import java.math.BigInteger;

public class SubeiByteUtil {

    public static String GetHex(String hexData, int length) {
        return GetHex(hexData, 0, length);
    }

    public static String GetHex(String hexData, int start, int length) {
        String str = "";
        if (hexData.length() >= start + length) {
            str = hexData.substring(start, start + length);
        }
        return AddZeroForNum(str, length);
    }

    //小端模式
    public static String ConverToLB(String hex) {
        return ConverToLB(hex, 2);
    }

    //小端模式
    public static String ConverToLB(String hex, int length) {
        String data = "";
        while (hex.length() >= length) {
            data += hex.substring(hex.length() - length);
            hex = hex.substring(0, hex.length() - length);
        }
        return data;
    }

    //添加crc
    public static String AddCrc_ModBus(String hex) {

        hex = hex.replace(" ", "");
        int len = hex.length();
        if (!(len % 2 == 0)) {
            return "0000";
        }
        int num = len / 2;
        byte[] para = new byte[num];
        for (int i = 0; i < num; i++) {
            int value = Integer.valueOf(hex.substring(i * 2, 2 * (i + 1)), 16);
            para[i] = (byte) value;
        }
        return getCRC(para);
    }

    //计算CRC16校验码
    private static String getCRC(byte[] bytes) {
        // CRC寄存器全为1
        int CRC = 0x0000ffff;
        // 多项式校验值
        int POLYNOMIAL = 0x0000a001;
        int i, j;
        for (i = 0; i < bytes.length; i++) {
            CRC ^= ((int) bytes[i] & 0x000000ff);
            for (j = 0; j < 8; j++) {
                if ((CRC & 0x00000001) != 0) {
                    CRC >>= 1;
                    CRC ^= POLYNOMIAL;
                } else {
                    CRC >>= 1;
                }
            }
        }
        // 结果转换为16进制
        String result = Integer.toHexString(CRC).toUpperCase();
        if (result.length() != 4) {
            StringBuffer sb = new StringBuffer("0000");
            result = sb.replace(4 - result.length(), 4, result).toString();
        }
        //高位在前地位在后
        //return result.substring(2, 4) + " " + result.substring(0, 2);
        // 交换高低位，低位在前高位在后
        return result.substring(2, 4) + result.substring(0, 2);
    }

    //给字符串前面补0
    public static String AddZeroForNum(String str, int strLength) {
        int strLen = str.length();
        if (strLen < strLength) {
            while (strLen < strLength) {
                StringBuffer sb = new StringBuffer();
                sb.append("0").append(str);// 左补0
                // sb.append(str).append("0");//右补0
                str = sb.toString();
                strLen = str.length();
            }
        }

        return str;
    }

    private static byte char2Byte(char c) {
        return (byte) "0123456789ABCDEF".indexOf(c);
    }

    //2进制转16进制制
    public static String str2ToHex(String str2) {
        String hex = "";
        while (str2.length() >= 8) {
            Integer i = Integer.valueOf(str2.substring(0, 8), 2);
            hex += AddZeroForNum(Integer.toHexString(i), 2);
            str2 = str2.substring(8);
        }
        return hex;
    }

    /**
     * convert hex char to byte
     *
     * @param high
     * @param low
     * @return
     */
    public static byte hex2Byte(char high, char low) {
        return (byte) ((char2Byte(high >= 'a' ? (char) (high - 32) : high) << 4 | char2Byte(low >= 'a' ? (char) (low - 32) : low)));
    }

    public static String byte2Hex(byte[] bytes, int start, int len) {
        if (bytes.length < len) len = bytes.length;
        StringBuilder sb = new StringBuilder(len * 2);
        for (int i = start; i < len + start; i++) {
            sb.append(byte2Hex(bytes[i]));
        }
        return sb.toString();
    }

    public static String byte2Hex(byte[] bytes, int len) {
        if (bytes.length < len) len = bytes.length;
        StringBuilder sb = new StringBuilder(len * 2);
        for (int i = 0; i < len; i++) {
            sb.append(byte2Hex(bytes[i]));
        }
        return sb.toString();
    }

    /**
     * convert byte to Hex String
     *
     * @param b
     * @return
     */
    public static String byte2Hex(byte b) {
        String v = Integer.toHexString(b & 0xff).toUpperCase();
        if (v.length() == 1) {
            v = '0' + v;
        }
        return v;
    }

    /**
     * convert Hex String to bytes
     *
     * @param hexString
     * @return
     */
    public static byte[] hex2Byte(String hexString) {

        if (hexString == null || hexString.length() == 0) return new byte[]{};

        if (hexString.length() % 2 != 0)
            return new byte[]{};

        char[] hexCharArrays = hexString.toCharArray();

        byte[] bytes = new byte[hexCharArrays.length / 2];

        for (int i = 0; i < hexCharArrays.length / 2; i++) {
            bytes[i] = hex2Byte(hexCharArrays[i * 2], hexCharArrays[i * 2 + 1]);
        }

        return bytes;
    }

    public static String intToHex(int n) {
        StringBuffer s = new StringBuffer();
        String a;
        char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        while (n != 0) {
            s = s.append(b[n % 16]);
            n = n / 16;
        }
        a = s.reverse().toString();
        return a;
    }

    /**
     * 字节数组转换成对应的16进制表示的字符串
     *
     * @param src
     * @return
     */
    public static String bytes2HexStr(byte[] src) {
        StringBuilder builder = new StringBuilder();
        if (src == null || src.length <= 0) {
            return "";
        }
        char[] buffer = new char[2];
        for (int i = 0; i < src.length; i++) {
            buffer[0] = Character.forDigit((src[i] >>> 4) & 0x0F, 16);
            buffer[1] = Character.forDigit(src[i] & 0x0F, 16);
            builder.append(buffer);
        }
        return builder.toString().toUpperCase();
    }

    public static String byte2Hex(byte[] bytes) {
        if (bytes == null) return null;
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(byte2Hex(b));
        }
        return sb.toString();
    }

    /**
     * 十六进制字节数组转字符串
     *
     * @param src    目标数组
     * @param dec    起始位置
     * @param length 长度
     * @return
     */
    public static String bytes2HexStr(byte[] src, int dec, int length) {
        byte[] temp = new byte[length];
        System.arraycopy(src, dec, temp, 0, length);
        return bytes2HexStr(temp);
    }

    public static String bytesToHexString(byte[] src) {
        StringBuilder stringBuilder = new StringBuilder("");
        if (src == null || src.length <= 0) {
            return null;
        }
        for (int i = 0; i < src.length; i++) {
            int v = src[i] & 0xFF;
            String hv = Integer.toHexString(v);
            if (hv.length() < 2) {
                stringBuilder.append(0);
            }
            stringBuilder.append(hv);
        }
        return stringBuilder.toString();
    }


    /**
     * 16进制字符串转10进制数字
     *
     * @param hex
     * @return
     */
    public static int hexStr2int(String hex) {
        try {
            return Integer.parseInt(hex, 16);
        } catch (Exception ex) {
            return 0;
        }
    }

    /**
     * 16进制字符串转10进制数字
     *
     * @param hex
     * @return
     */
    public static BigInteger hexStr2int64(String hex) {
        try {
            return new BigInteger(hex, 16);
        } catch (Exception ex) {
            return new BigInteger("0");
        }
    }

    /**
     * 16进制字符串转10进制数字
     *
     * @param hex
     * @return
     */
    public static int hexStr2int_Signed(String hex) {
        try {
            if (hex.length() == 2)
                return Integer.valueOf(hex, 16).byteValue();
            else if (hex.length() == 4)
                return Integer.valueOf(hex, 16).shortValue();
            else if (hex.length() == 8)
                return new BigInteger(hex, 16).intValue();
            else
                return 0;
        } catch (Exception ex) {
            return 0;
        }
    }

    /**
     * 16进制字符串转10进制数字
     *
     * @param hex
     * @return
     */
    public static long hexStr2decimal(String hex) {
        try {
            return Long.parseLong(hex, 16);
        } catch (Exception ex) {
            return 0;
        }
    }

    /**
     * 16进制字符串转浮点数
     *
     * @param hex
     * @return
     */
    public static float hexStr2float(String hex) {
        try {
            Integer i = Integer.parseInt(hex, 16);
            return Float.intBitsToFloat(i.intValue());
        } catch (Exception ex) {
            return 0;
        }
    }

    /**
     * 浮点数转16进制字符串
     *
     * @param num
     * @return
     */
    public static String float2hexStr(float num) {
        return SubeiByteUtil.AddZeroForNum(Integer.toHexString(Float.floatToIntBits(num)), 8);
    }

    /**
     * 把十进制数字转换成足位的十六进制字符串,并补全空位
     *
     * @param num
     * @return
     */
    public static String decimal2fitHex(long num) {
        String hex = Long.toHexString(num).toUpperCase();
        if (hex.length() % 2 != 0) {
            return "0" + hex;
        }
        return hex.toUpperCase();
    }

    /**
     * 把十进制数字转换成足位的十六进制字符串,并补全空位
     *
     * @param num
     * @param strLength 字符串的长度
     * @return
     */
    public static String decimal2fitHex(long num, int strLength) {
        String hexStr = decimal2fitHex(num);
        StringBuilder stringBuilder = new StringBuilder(hexStr);
        while (stringBuilder.length() < strLength) {
            stringBuilder.insert(0, '0');
        }
        return stringBuilder.toString();
    }

    public static String fitDecimalStr(int dicimal, int strLength) {
        StringBuilder builder = new StringBuilder(String.valueOf(dicimal));
        while (builder.length() < strLength) {
            builder.insert(0, "0");
        }
        return builder.toString();
    }

    /**
     * 字符串转十六进制字符串
     *
     * @param str
     * @return
     */
    public static String str2HexString(String str) {
        char[] chars = "0123456789ABCDEF".toCharArray();
        StringBuilder sb = new StringBuilder();
        byte[] bs = null;
        try {

            bs = str.getBytes("utf8");
        } catch (Exception e) {
            e.printStackTrace();
        }
        int bit;
        for (int i = 0; i < bs.length; i++) {
            bit = (bs[i] & 0x0f0) >> 4;
            sb.append(chars[bit]);
            bit = bs[i] & 0x0f;
            sb.append(chars[bit]);
        }
        return sb.toString();
    }

    /**
     * @功能: 10进制串转为BCD码
     * @参数: 10进制串
     * @结果: BCD码
     */
    public static byte[] str2Bcd(String asc) {
        int len = asc.length();
        int mod = len % 2;
        if (mod != 0) {
            asc = "0" + asc;
            len = asc.length();
        }
        byte abt[] = new byte[len];
        if (len >= 2) {
            len = len / 2;
        }
        byte bbt[] = new byte[len];
        abt = asc.getBytes();
        int j, k;
        for (int p = 0; p < asc.length() / 2; p++) {
            if ((abt[2 * p] >= '0') && (abt[2 * p] <= '9')) {
                j = abt[2 * p] - '0';
            } else if ((abt[2 * p] >= 'a') && (abt[2 * p] <= 'z')) {
                j = abt[2 * p] - 'a' + 0x0a;
            } else {
                j = abt[2 * p] - 'A' + 0x0a;
            }
            if ((abt[2 * p + 1] >= '0') && (abt[2 * p + 1] <= '9')) {
                k = abt[2 * p + 1] - '0';
            } else if ((abt[2 * p + 1] >= 'a') && (abt[2 * p + 1] <= 'z')) {
                k = abt[2 * p + 1] - 'a' + 0x0a;
            } else {
                k = abt[2 * p + 1] - 'A' + 0x0a;
            }
            int a = (j << 4) + k;
            byte b = (byte) a;
            bbt[p] = b;
        }
        return bbt;
    }


    /**
     * modbus crc16实现
     */
    public static int CRC16_Check(byte Pushdata[], int length) {
        int Reg_CRC = 0xffff;
        int temp;
        int i, j;

        for (i = 0; i < length; i++) {
            temp = Pushdata[i];
            if (temp < 0) temp += 256;
            temp &= 0xff;
            Reg_CRC ^= temp;

            for (j = 0; j < 8; j++) {
                if ((Reg_CRC & 0x0001) == 0x0001)
                    Reg_CRC = (Reg_CRC >> 1) ^ 0xA001;
                else
                    Reg_CRC >>= 1;
            }
        }
        return (Reg_CRC & 0xffff);
    }

    private static int toByte(char c) {
        byte b = (byte) "0123456789ABCDEF".indexOf(c);
        return b;
    }

    /**
     * 截取byte数组   不改变原数组
     *
     * @param b      原数组
     * @param off    偏差值（索引）
     * @param length 长度
     * @return 截取后的数组
     */
    public static byte[] subByte(byte[] b, int off, int length) {
        byte[] b1 = new byte[length];
        System.arraycopy(b, off, b1, 0, length);
        return b1;
    }

    /**
     * 把16进制字符串转换成字节数组
     *
     * @param hex
     * @return byte[]
     */
    public static byte[] hexStringToByte(String hex) {
        int len = (hex.length() / 2);
        byte[] result = new byte[len];
        char[] achar = hex.toCharArray();
        for (int i = 0; i < len; i++) {
            int pos = i * 2;
            result[i] = (byte) (toByte(achar[pos]) << 4 | toByte(achar[pos + 1]));
        }
        return result;
    }

    /**
     * 把十六进制表示的字节数组字符串，转换成十六进制字节数组
     *
     * @param m_crc 是否需要增加MODBUS_CRC16校验处理
     * @return byte[]
     */
    public static byte[] hexStr2bytes(String hex, boolean m_crc) {
        int h_len = (hex.length() / 2);
        int len = h_len;
        if (m_crc == true) len += 2;
        byte[] result = new byte[len];
        char[] achar = hex.toUpperCase().toCharArray();
        for (int i = 0; i < h_len; i++) {
            int pos = i * 2;
            result[i] = (byte) (hexChar2byte(achar[pos]) << 4 | hexChar2byte(achar[pos + 1]));
        }
        if (m_crc == true) {
            int m_crchex = CRC16_Check(result, h_len);
            result[len - 2] = (byte) (m_crchex & 0x000000FF);
            result[len - 1] = (byte) ((m_crchex & 0x0000FF00) >> 8);
        }
        return result;
    }


    /**
     * 把十六进制表示的字节数组字符串，转换成十六进制字节数组
     *
     * @param m_crc 是否需要增加MODBUS_CRC16校验处理
     * @return byte[]
     */
    public static byte[] AutoLenHexStr2bytes(String hex, boolean m_crc) {
        int h_len = (hex.length() / 2);
        int len = h_len;

        if (m_crc == true) len += 2;
        int start_len = len - 2;

        byte[] result = new byte[len];
        char[] achar = hex.toUpperCase().toCharArray();

        result[1] = (byte) (start_len & 0x000000FF);
        result[0] = (byte) ((start_len & 0x0000FF00) >> 8);

        for (int i = 2; i < h_len; i++) {
            int pos = i * 2;
            result[i] = (byte) (hexChar2byte(achar[pos]) << 4 | hexChar2byte(achar[pos + 1]));
        }
        if (m_crc == true) {
            int m_crchex = CRC16_Check(result, h_len);
            result[len - 2] = (byte) (m_crchex & 0x000000FF);
            result[len - 1] = (byte) ((m_crchex & 0x0000FF00) >> 8);
        }
        return result;
    }

    /**
     * 判断卡的返回是否合法，判断结束是不是9000
     */
    public static boolean CheckCardResult(String rcvhex) {
        boolean status = false;
        if (rcvhex.length() >= 4) {
            String SW = rcvhex.substring(rcvhex.length() - 4, rcvhex.length());
            //LogPlus.e("SW:【"+SW + "】");
            if (SW.equals("9000")) status = true;
            else status = false;
        }
        return status;
    }

    private static byte charToByte(char c) {
        return (byte) "0123456789ABCDEF".indexOf(c);
    }

    public static byte[] hexStringToBytes(String hexString) {
        if (hexString == null || hexString.equals("")) {
            return null;
        }
        hexString = hexString.toUpperCase();
        int length = hexString.length() / 2;
        char[] hexChars = hexString.toCharArray();
        byte[] d = new byte[length];
        for (int i = 0; i < length; i++) {
            int pos = i * 2;
            d[i] = (byte) (charToByte(hexChars[pos]) << 4 | charToByte(hexChars[pos + 1]));

        }
        return d;
    }

    /**
     * 把16进制字符[0123456789abcde]（含大小写）转成字节
     *
     * @param c
     * @return
     */
    private static int hexChar2byte(char c) {
        switch (c) {
            case '0':
                return 0;
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
                return 6;
            case '7':
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            case 'a':
            case 'A':
                return 10;
            case 'b':
            case 'B':
                return 11;
            case 'c':
            case 'C':
                return 12;
            case 'd':
            case 'D':
                return 13;
            case 'e':
            case 'E':
                return 14;
            case 'f':
            case 'F':
                return 15;
            default:
                return -1;
        }
    }

    /**
     *  * 16进制直接转换成为字符串(无需Unicode解码)
     *  * @param hexStr
     *  * @return
     *  
     */
    public static String hexStrToStr(String hexStr) {
        String str = "0123456789ABCDEF";
        char[] hexs = hexStr.toCharArray();
        byte[] bytes = new byte[hexStr.length() / 2];
        int n;
        for (int i = 0; i < bytes.length; i++) {
            n = str.indexOf(hexs[2 * i]) * 16;
            n += str.indexOf(hexs[2 * i + 1]);
            bytes[i] = (byte) (n & 0xff);
        }
        return new String(bytes);
    }

    //16进制制转2进制
    public static String hexStrToStr2(String hexStr) {
        Integer num = Integer.parseInt(hexStr, 16);
        return Integer.toBinaryString(num);
    }

    public static String hexToAscii(String hexStr) {
        StringBuilder output = new StringBuilder("");
        for (int i = 0; i < hexStr.length(); i += 2) {
            String str = hexStr.substring(i, i + 2);
            output.append((char) Integer.parseInt(str, 16));
        }
        return output.toString();
    }

    public static String asciiToHex(String asciiStr) {
        char[] chars = asciiStr.toCharArray();
        StringBuilder hex = new StringBuilder();
        for (char ch : chars) {
            hex.append(Integer.toHexString((int) ch));
        }
        return hex.toString();
    }


}
