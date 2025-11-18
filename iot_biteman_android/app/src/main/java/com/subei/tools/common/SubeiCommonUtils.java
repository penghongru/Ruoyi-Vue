package com.subei.tools.common;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SubeiCommonUtils {

    static Random random = new Random();

    //产生随机数
    public static int getRandom(int startNum, int endNum) {
        if (endNum > startNum) {
            return random.nextInt(endNum - startNum) + startNum;
        }
        return 0;
    }


    //获得字段
    public static List<String> getStrs(String info, String word) {

        List<String> strs = new ArrayList<>();

        int i = info.indexOf("|");
        if (i == -1) return strs;

        strs.add(info.substring(0, i));
        strs.add(info.substring(i + 1));
        return strs;
    }

}
