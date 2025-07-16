package com.subei.tools.SubeiAjax;

import android.util.Log;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;

public class SubeiHttp {

    public static String HttpGet(String strUrlPath, Map<String, String> params) {

        HttpURLConnection httpURLConnection = null;
        InputStream inptStream = null;

        try {

            StringBuffer stringBuffer = new StringBuffer();

            if (params!=null && params.size() > 0) {
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    stringBuffer.append(entry.getKey())
                            .append("=")
                            .append(URLEncoder.encode(entry.getValue(), "utf-8"))
                            .append("&");
                }
            }

            String strUrl = strUrlPath + (stringBuffer.toString().equals("") ? "" : "?") + stringBuffer.toString();
            URL url = new URL(strUrl);
            Log.d("HttpGet", strUrl);

            httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(3000);     //设置连接超时时间
            httpURLConnection.setRequestMethod("GET");     //设置以Post方式提交数据
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");   //设置请求体的类型是文本类型

            int response = httpURLConnection.getResponseCode();            //获得服务器的响应码
            if (response == HttpURLConnection.HTTP_OK) {
                inptStream = httpURLConnection.getInputStream();
                return dealResponseResult(inptStream);                     //处理服务器的响应结果
            } else {
                return "err: ?";
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            Log.e("HttpGet", ex.getMessage().toString());
            return "err: " + ex.getMessage().toString();
        } finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                httpURLConnection = null;
            }
            if (inptStream != null) {
                try {
                    inptStream.close();
                    inptStream = null;
                } catch (Exception ex) {
                }
            }
        }
    }

    public static String HttpPost(String strUrlPath, String params) {

        URL url = null;
        HttpURLConnection httpURLConnection = null;
        OutputStreamWriter writer = null;
        InputStream inptStream = null;

        try {

            url = new URL(strUrlPath);
            httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");// 提交模式
            // 发送POST请求必须设置如下两行
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);

            // 获取URLConnection对象对应的输出流
            writer = new OutputStreamWriter(httpURLConnection.getOutputStream());
            // 发送请求参数
            writer.write(params);//post的参数 xx=xx&yy=yy
            // flush输出流的缓冲
            writer.flush();

            int response = httpURLConnection.getResponseCode();            //获得服务器的响应码
            if (response == HttpURLConnection.HTTP_OK) {
                inptStream = httpURLConnection.getInputStream();
                return dealResponseResult(inptStream);                     //处理服务器的响应结果
            } else {
                return "err: ?";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "err:" + strUrlPath + "---" + e.getMessage();
        } finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                httpURLConnection = null;
            }
            if (writer != null) {
                try {
                    writer.close();
                    writer = null;
                } catch (Exception ex) {
                }
            }
            if (inptStream != null) {
                try {
                    inptStream.close();
                    inptStream = null;
                } catch (Exception ex) {
                }
            }
        }

    }

    public static String HttpPostJson(String strUrlPath, String json) {

        HttpURLConnection huc = null;
        OutputStreamWriter writer = null;
        InputStream inptStream = null;

        try {

            URL httpUrl = new URL(strUrlPath);
            huc = (HttpURLConnection) httpUrl.openConnection();
            huc.setRequestMethod("POST");
            huc.setDoInput(true);
            huc.setDoOutput(true);
            huc.setRequestProperty("Content-Type", "application/json");

            writer = new OutputStreamWriter(huc.getOutputStream());
            //发送参数
            writer.write(json);
            //清理当前编辑器的左右缓冲区，并使缓冲区数据写入基础流
            writer.flush();

            int response = huc.getResponseCode();            //获得服务器的响应码
            if (response == HttpURLConnection.HTTP_OK) {
                inptStream = huc.getInputStream();
                return dealResponseResult(inptStream);                     //处理服务器的响应结果
            } else {
                return "err: ?";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "err:" + strUrlPath + "---" + json + "---" + e.getMessage();
        } finally {
            if (huc != null) {
                huc.disconnect();
                huc = null;
            }
            if (writer != null) {
                try {
                    writer.close();
                    writer = null;
                } catch (Exception ex) {
                }
            }
            if (inptStream != null) {
                try {
                    inptStream.close();
                    inptStream = null;
                } catch (Exception ex) {
                }
            }
        }
    }

    /*
     * Function  :   处理服务器的响应结果（将输入流转化成字符串）
     * Param     :   inputStream服务器的响应输入流
     */
    public static String dealResponseResult(InputStream inputStream) {

        String resultData = null;      //存储处理结果
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] data = new byte[1024];
        int len = 0;

        try {
            while ((len = inputStream.read(data)) != -1) {
                byteArrayOutputStream.write(data, 0, len);
            }
            resultData = new String(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                byteArrayOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return resultData;
    }

}
