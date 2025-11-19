package com.subei.bt.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/**
 * Token管理工具类
 * 负责token的存储、获取、清除
 */
public class TokenManager {
    
    private static final String PREF_NAME = "app_token_pref";
    private static final String KEY_TOKEN = "app_token";
    
    private static TokenManager instance;
    private SharedPreferences preferences;
    
    private TokenManager(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
    
    public static synchronized TokenManager getInstance(Context context) {
        if (instance == null) {
            instance = new TokenManager(context.getApplicationContext());
        }
        return instance;
    }
    
    /**
     * 保存token
     */
    public void saveToken(String token) {
        preferences.edit().putString(KEY_TOKEN, token).apply();
    }
    
    /**
     * 获取token
     */
    public String getToken() {
        return preferences.getString(KEY_TOKEN, "");
    }
    
    /**
     * 检查是否有token
     */
    public boolean hasToken() {
        return !TextUtils.isEmpty(getToken());
    }
    
    /**
     * 清除token
     */
    public void clearToken() {
        preferences.edit().remove(KEY_TOKEN).apply();
    }
}

