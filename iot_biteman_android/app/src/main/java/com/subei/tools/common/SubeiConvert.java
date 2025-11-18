package com.subei.tools.common;

import java.text.DecimalFormat;

public class SubeiConvert {

    public static Integer convertStringToInt(String text, Integer defaultInt) {
        try {
            return (int) Double.parseDouble(text);
        } catch (Exception ex) {
        }
        return defaultInt;
    }

    public static double convertStringToDouble(String text, double defaultInt) {
        try {
            return Double.parseDouble(text);
        } catch (Exception ex) {
        }
        return defaultInt;
    }

    public static float convertStringToFloat(String text, float defaultInt) {
        try {
            return Float.parseFloat(text);
        } catch (Exception ex) {
        }
        return defaultInt;
    }

    public static int convertHexToInt(String hex) {

        return 0;
    }

    public static String convertHexToAscii(String hex) {

        StringBuilder sb = new StringBuilder();
        StringBuilder temp = new StringBuilder();

        // 49204c6f7665204a617661 split into two characters 49, 20, 4c...
        for (int i = 0; i < hex.length() - 1; i += 2) {

            // grab the hex in pairs
            String output = hex.substring(i, (i + 2));
            // convert hex to decimal
            int decimal = Integer.parseInt(output, 16);
            // convert the decimal to character
            sb.append((char) decimal);

            temp.append(decimal);
        }

        return sb.toString();
    }

    public static String convertIntToHex(int intValue, int length) {
        String hex= Integer.toHexString(intValue);
        return PadLeft(hex,length,"0");
    }

    public static String convertAsciiToHex(String str) {

        char[] chars = str.toCharArray();

        StringBuffer hex = new StringBuffer();
        for (int i = 0; i < chars.length; i++) {
            hex.append(Integer.toHexString((int) chars[i]));
        }

        return hex.toString();
    }

    ///////////////////////////////////////////////////////

    public static String toQty(double qty, int rate) {
        String str = String.format("%0" + rate + "d", 0);
        DecimalFormat df = new DecimalFormat("0." + str);
        return df.format(qty);
    }

    public static String PadLeft(String str, int strLength, String word) {
        int strLen = str.length();
        if (strLen < strLength) {
            while (strLen < strLength) {
                StringBuffer sb = new StringBuffer();
                sb.append(word).append(str);// 左补0
                // sb.append(str).append("0");//右补0
                str = sb.toString();
                strLen = str.length();
            }
        }
        return str;
    }

    public static String PadRight(String str, int strLength, String word) {
        int strLen = str.length();
        if (strLen < strLength) {
            while (strLen < strLength) {
                StringBuffer sb = new StringBuffer();
                sb.append(str).append("0");//右补0
                str = sb.toString();
                strLen = str.length();
            }
        }
        return str;
    }

}
