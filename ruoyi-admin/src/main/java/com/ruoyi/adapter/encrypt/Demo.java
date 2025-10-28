package com.ruoyi.adapter.encrypt;

import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;

import java.util.HashMap;
import java.util.Map;

public class Demo {

    /**
     * SM4加密
     *
     * @param content 待加密内容
     * @param sm4Key  SM4密钥
     * @return 加密后的字符串
     */
    public static String encrypt(String content, String sm4Key) {
        SM4 sm4 = new SM4(HexUtil.decodeHex(sm4Key));
        return sm4.encryptHex(content);
    }

    /**
     * 生成签名
     *
     * @param data      加密后的请求数据
     * @param nonce     随机字符串（最大不超过36位）
     * @param timestamp 当前时间戳（10位整数；单位：秒）
     * @return 签名字符串
     */
    public static String createOpenSign(String data, String nonce, String timestamp) {
        StringBuilder sb = new StringBuilder();
        sb.append("data=").append(data)
                .append("&").append("nonce=").append(nonce)
                .append("&").append("timestamp=").append(timestamp);
        String signStr = sb.toString();
        return SmUtil.sm3(signStr).toUpperCase();
    }

    public static void main(String[] args) {
        // 第一步：获取token凭证
        // token凭证（此为示例，需替换为实际凭证）
        String token = "741bdc36b76c6d8a4173fff120cb7b6b";
        // 接口入参
        Map map = new HashMap<>();
        // 使用SM4加密请求数据
        String data = encrypt(JSONUtil.toJsonStr(map), token);

        // 第二步：生成签名
        // 随机字符串（最大不超过36位）
        String nonce = "b25dbab578604610971e3e1a5e9129c7";
        // 当前时间戳（10位整数；单位：秒）
        String timestamp = "1761203265";

        // 生成签名
        String sign = createOpenSign(data, nonce, timestamp);

        // 第三步：调用请求体
        // 调用请求体
        Map param = new HashMap<>();
        param.put("data", data);
        param.put("nonce", nonce);
        param.put("timestamp", timestamp);
        param.put("sign", sign);

        // 接口地址
        String url = "xxxxxx";
        String interfacePath = "/iot/entInfo";
        String actualUrl = url + interfacePath;

        // 发送POST请求
        Map headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("token", token);
        String jsonBody = JSONUtil.toJsonStr(param);

        try {
            String response = HttpUtil.createPost(actualUrl)
                    .addHeaders(headers)
                    .body(jsonBody)
                    .execute()
                    .body();
            System.out.println("接口响应结果: " + response);
        } catch (Exception e) {
            System.err.println("请求发送失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
