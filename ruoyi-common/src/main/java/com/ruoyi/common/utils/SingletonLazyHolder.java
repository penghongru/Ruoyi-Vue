package com.ruoyi.common.utils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SingletonLazyHolder {

    private static volatile Map<String, Object> singletonMap = new ConcurrentHashMap<>();

    private static Map<String, InitAction> singletonInitActionMap = new ConcurrentHashMap<>();

    public static <T> void addSingleton(String key, InitAction<T> initAction) {
        singletonInitActionMap.put(key, initAction);
    }

    public static <T> T getSingleton(String key) {
        if (!singletonMap.containsKey(key)) {
            synchronized (SingletonLazyHolder.class) {
                if (!singletonMap.containsKey(key)) {
                    singletonMap.put(key, singletonInitActionMap.get(key).init());
                }
            }
        }
        return (T) singletonMap.get(key);
    }

    @FunctionalInterface
    public interface InitAction<T> {
        T init();
    }
}
