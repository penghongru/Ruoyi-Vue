package com.ruoyi.common.utils;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

/**
 *  流工具泪
 */
public class StreamUtil {

    /**
     *  集合判空获取流
     * @param list 集合
     * @return 流
     * @param <T> 集合类型
     */
    public static <T> Stream<T> listStream(Collection<T> list) {
        if (list == null) {
            return Stream.empty();
        } else {
            return list.stream();
        }
    }

}
