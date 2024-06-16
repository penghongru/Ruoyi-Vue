package com.ruoyi.common.utils;

import java.util.List;
import java.util.stream.Stream;

public class StreamUtil {
    public static <T> Stream<T> of(List<T> list) {
        if (list == null || list.isEmpty()) {
            return Stream.empty();
        } else {
            return list.stream();
        }
    }
}
