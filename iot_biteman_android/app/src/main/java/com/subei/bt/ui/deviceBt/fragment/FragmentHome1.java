package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.data.Enum.EnumDeviceStatus;
import com.subei.bt.data.EntityIot.DeviceTapField;
import com.subei.bt.data.EntityIot.DeviceTaps;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.utils.TokenManager;
import com.subei.tools.common.SubeiConvert;
import com.subei.tools.commonDate.SubeiDateUtils;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 总览Fragment - 顶部统计数据 + WebView加载PC端组态页面
 */
public class FragmentHome1 extends BaseFragment {

    private static final String TAG = "FragmentHome1";
    private static final String BASE_URL = "https://bt.ktxc.net"; // PC端地址
//    private static final String BASE_URL = "http://192.168.101.64"; // PC端地址

    private WebView webView;
    private TokenManager tokenManager;

    // 顶部统计数据控件
    private TextView txt_Device1Status1, txt_Device1Status2;
    private TextView txt_Device1Pressure, txt_Device1DewPoint;
    private TextView txt_Device1TotalElec, txt_Device1TotalFlow;

    // 定时刷新Handler
    private Handler mMainHandler = new Handler();

    // 定时刷新任务 - 每秒更新顶部统计数据
    private Runnable refreshRunnable = new Runnable() {
        @Override
        public void run() {
            updateTopStats();
            // 每隔1秒循环执行
            mMainHandler.postDelayed(this, 1000);
        }
    };

    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_home1;
    }

    @Override
    public void initView(View view) {
        Log.d(TAG, "========================================");
        Log.d(TAG, "🚀 FragmentHome1 初始化开始");
        Log.d(TAG, "========================================");

        // ========== 输出详细的屏幕信息 ==========
        logScreenInfo();

        // ⭐⭐⭐ 关键: 设置Fragment状态为SUCCESS,显示内容视图
        setUpState(State.SUCCESS);
        Log.d(TAG, "✅ Fragment状态已设置为SUCCESS");

        // 初始化顶部统计数据控件
        initTopStatsViews(view);

        tokenManager = TokenManager.getInstance(getContext());
        webView = view.findViewById(R.id.webview_overview);

        if (webView == null) {
            Log.e(TAG, "❌ WebView为null! 布局文件可能有问题!");
            return;
        }

        Log.d(TAG, "✅ WebView初始化成功");

        // ⭐ 强制设置WebView可见性和层级
        webView.setVisibility(View.VISIBLE);
        webView.setAlpha(1.0f);
        webView.bringToFront();

        // ⭐ 打印WebView的布局信息
        webView.post(new Runnable() {
            @Override
            public void run() {
                Log.d(TAG, "📐 WebView宽度: " + webView.getWidth());
                Log.d(TAG, "📐 WebView高度: " + webView.getHeight());
                Log.d(TAG, "📐 WebView可见性: " + (webView.getVisibility() == View.VISIBLE ? "可见" : "不可见"));
                Log.d(TAG, "📐 WebView透明度: " + webView.getAlpha());
            }
        });

        setupWebView();
        loadPage();

        // 启动顶部统计数据定时刷新
        mMainHandler.postDelayed(refreshRunnable, 100);

        Log.d(TAG, "========================================");
        Log.d(TAG, "🚀 FragmentHome1 初始化完成");
        Log.d(TAG, "========================================");
    }

    /**
     * 初始化顶部统计数据控件
     */
    private void initTopStatsViews(View view) {
        txt_Device1Status1 = view.findViewById(R.id.txt_Device1Status1);
        txt_Device1Status2 = view.findViewById(R.id.txt_Device1Status2);
        txt_Device1Pressure = view.findViewById(R.id.txt_Device1Pressure);
        txt_Device1DewPoint = view.findViewById(R.id.txt_Device1DewPoint);
        txt_Device1TotalElec = view.findViewById(R.id.txt_Device1TotalElec);
        txt_Device1TotalFlow = view.findViewById(R.id.txt_Device1TotalFlow);
    }

    /**
     * 更新顶部统计数据
     */
    private void updateTopStats() {
        try {
            // 更新空压机状态(只更新文本，卡片背景固定为橙色)
            String status1 = SubeiDeviceInfo.getInstance().deviceTaps.GetLayoutDevice1Status();
            txt_Device1Status1.setText(status1);

            // 更新干燥机状态(只更新文本，卡片背景固定为橙色)
            String status2 = SubeiDeviceInfo.getInstance().deviceTaps.GetLayoutDevice2Status();
            txt_Device1Status2.setText(status2);

            // 更新干燥机平均工作压力
            txt_Device1Pressure.setText(SubeiConvert.toQty(
                SubeiDeviceInfo.getInstance().deviceTaps.GetDevice2Pressure(), 2) + " bar");

            // 更新干燥机平均压力露点
            txt_Device1DewPoint.setText(SubeiConvert.toQty(
                SubeiDeviceInfo.getInstance().deviceTaps.GetDevice2DewPoint(), 2) + " ℃");

            // 更新空压机总电耗
            txt_Device1TotalElec.setText(SubeiConvert.toQty(
                SubeiDeviceInfo.getInstance().deviceTaps.GetDeviceTotalElec(), 2) + " Kw.h");

            // 更新总流量
            txt_Device1TotalFlow.setText(SubeiConvert.toQty(
                SubeiDeviceInfo.getInstance().deviceTaps.GetDeviceTotalFlow(), 2) + " m³");

        } catch (Exception ex) {
            Log.e(TAG, "更新顶部统计数据失败: " + ex.getMessage());
        }
    }
    
    /**
     * 配置WebView
     */
    private void setupWebView() {
        WebSettings settings = webView.getSettings();

        // 启用JavaScript
        settings.setJavaScriptEnabled(true);

        // 启用DOM存储
        settings.setDomStorageEnabled(true);

        // 启用数据库存储
        settings.setDatabaseEnabled(true);

        // ⭐ 启用自适应屏幕宽度，让WebView自动缩放内容以适应屏幕
        settings.setUseWideViewPort(true);  // 启用viewport meta标签支持
        settings.setLoadWithOverviewMode(true);  // 页面加载时缩放到适应屏幕宽度

        // ⭐ 设置布局算法为NORMAL，让WebView自动调整内容大小
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);

        // ⭐ 禁用用户缩放功能（客户要求不允许手动缩放）
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);

        // ⭐ 设置初始缩放比例（在WebView对象上设置，不是WebSettings）
        webView.setInitialScale(0);  // 0表示自动计算

        // ⭐ 允许混合内容(HTTP和HTTPS)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            settings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        }

        // ⭐ 允许文件访问
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);

        // ⭐ 设置缓存模式
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        // ⭐ 设置User-Agent
        String userAgent = settings.getUserAgentString();
        settings.setUserAgentString(userAgent + " SubeiApp/1.0");

        // 启用Cookie
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.setAcceptThirdPartyCookies(webView, true);

        // ⭐ 启用远程调试(开发阶段)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            WebView.setWebContentsDebuggingEnabled(true);
        }

        // 添加JavaScript接口,用于PC端调用APP方法
        webView.addJavascriptInterface(new AppJSBridge(), "AppBridge");

        // ⭐ 设置WebChromeClient(处理JavaScript对话框、进度等)
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                Log.d(TAG, "页面加载进度: " + newProgress + "%");
            }

            @Override
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                Log.d(TAG, "页面标题: " + title);
            }
        });

        // 设置WebViewClient
        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Log.d(TAG, "准备加载URL: " + url);

                // ⭐ 拦截PC端首页,重定向到移动端总览页
                if (url.contains("/index") || url.endsWith("/")) {
                    Log.w(TAG, "⚠️ 检测到PC端首页跳转,重定向到移动端总览页");

                    // 从Cookie中提取token并保存
                    String cookies = CookieManager.getInstance().getCookie(BASE_URL);
                    if (cookies != null && cookies.contains("Admin-Token")) {
                        String[] cookieArray = cookies.split(";");
                        for (String cookie : cookieArray) {
                            if (cookie.trim().startsWith("Admin-Token=")) {
                                String token = cookie.trim().substring("Admin-Token=".length());
                                Log.d(TAG, "从Cookie中提取到token,准备保存");
                                tokenManager.saveToken(token);
                                break;
                            }
                        }
                    }

                    // 跳转到移动端总览页
                    loadOverviewPage();
                    return true;
                }

                view.loadUrl(url);
                return true;
            }

            @Override
            public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                Log.d(TAG, "⭐ 开始加载页面: " + url);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                Log.d(TAG, "✅ 页面加载完成: " + url);
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request,
                                       WebResourceError error) {
                super.onReceivedError(view, request, error);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    Log.e(TAG, "❌ 页面加载错误: " + error.getDescription() +
                              ", 错误代码: " + error.getErrorCode());
                } else {
                    Log.e(TAG, "❌ 页面加载错误");
                }
            }

            @Override
            public void onReceivedHttpError(WebView view, WebResourceRequest request,
                                           WebResourceResponse errorResponse) {
                super.onReceivedHttpError(view, request, errorResponse);
                Log.e(TAG, "❌ HTTP错误: " + errorResponse.getStatusCode() +
                          ", URL: " + request.getUrl());

                // 检测到401错误,token过期
                if (errorResponse.getStatusCode() == 401) {
                    Log.w(TAG, "⚠️ Token过期,清除缓存并重新加载登录页");
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            tokenManager.clearToken();
                            loadLoginPage();
                        }
                    });
                }
            }
        });
    }

    /**
     * 加载页面(根据token状态决定加载登录页还是总览页)
     */
    private void loadPage() {
        boolean hasToken = tokenManager.hasToken();
        Log.d(TAG, "📱 检查token状态: " + (hasToken ? "有token" : "无token"));

        if (hasToken) {
            Log.d(TAG, "📱 Token存在,加载总览页");
            loadOverviewPage();
        } else {
            Log.d(TAG, "📱 Token不存在,加载PC端登录页");
            loadLoginPage();
        }
    }

    /**
     * 加载登录页(使用APP专用登录页)
     */
    private void loadLoginPage() {
        String url = BASE_URL + "/app/login";  // ⭐ 使用APP专用登录页
        Log.d(TAG, "🔐 准备加载APP登录页: " + url);

        getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                webView.loadUrl(url);
                Log.d(TAG, "🔐 已调用webView.loadUrl()");
            }
        });
    }

    /**
     * 加载总览页
     */
    private void loadOverviewPage() {
        // 获取网关编号并添加BT前缀
        String gatewayCode = SubeiDeviceInfo.getInstance().DeviceImei;
        Log.d(TAG, "📱 原始网关编号: " + gatewayCode);

        if (gatewayCode == null || gatewayCode.isEmpty()) {
            Log.e(TAG, "❌ 网关编号为空!");
            gatewayCode = "BT801723777952837"; // 使用默认值
        }

        if (!gatewayCode.startsWith("BT")) {
            gatewayCode = "BT" + gatewayCode;
        }

        // 构建URL(只携带gatewayCode,不携带token,token通过JSBridge获取更安全)
        final String url = BASE_URL + "/app/overview?gatewayCode=" + gatewayCode;

        Log.d(TAG, "📊 准备加载总览页: " + url);
        Log.d(TAG, "📊 网关编号: " + gatewayCode);

        getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                webView.loadUrl(url);
                Log.d(TAG, "📊 已调用webView.loadUrl()");
            }
        });
    }

    /**
     * JSBridge - 提供给PC端调用的方法
     */
    private class AppJSBridge {

        /**
         * 保存token
         * PC端登录成功后调用此方法保存token
         */
        @JavascriptInterface
        public void saveToken(String token) {
            Log.d(TAG, "收到PC端传来的token,准备保存");

            // 保存token到SharedPreferences
            tokenManager.saveToken(token);

            // 保存成功后,跳转到总览页面
            getActivity().runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Log.d(TAG, "Token保存成功,跳转到总览页");
                    loadOverviewPage();
                }
            });
        }

        /**
         * 获取token
         * PC端总览页面初始化时调用此方法获取token
         */
        @JavascriptInterface
        public String getToken() {
            String token = tokenManager.getToken();
            Log.d(TAG, "PC端请求获取token: " + (token.isEmpty() ? "无token" : "已返回token"));
            return token;
        }

        /**
         * 清除token
         * PC端检测到token过期(401)时调用此方法
         */
        @JavascriptInterface
        public void clearToken() {
            Log.d(TAG, "收到PC端清除token请求");

            // 清除token
            tokenManager.clearToken();

            // 重新加载登录页
            getActivity().runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Log.d(TAG, "Token已清除,重新加载登录页");
                    loadLoginPage();
                }
            });
        }

        /**
         * 获取网关编号
         * PC端可以调用此方法获取网关编号
         */
        @JavascriptInterface
        public String getGatewayCode() {
            String gatewayCode = SubeiDeviceInfo.getInstance().DeviceImei;
            if (!gatewayCode.startsWith("BT")) {
                gatewayCode = "BT" + gatewayCode;
            }
            Log.d(TAG, "PC端请求获取网关编号: " + gatewayCode);
            return gatewayCode;
        }

        /**
         * 获取WebView的实际尺寸（宽度和高度）
         * 返回格式: "width,height" (单位: px)
         */
        @JavascriptInterface
        public String getWebViewSize() {
            final int[] size = new int[2];

            getActivity().runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (webView != null) {
                        size[0] = webView.getWidth();
                        size[1] = webView.getHeight();
                        Log.d(TAG, "📐 WebView实际尺寸: " + size[0] + " x " + size[1]);
                    }
                }
            });

            // 等待UI线程执行完成
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            String result = size[0] + "," + size[1];
            Log.d(TAG, "📐 返回WebView尺寸: " + result);
            return result;
        }

        /**
         * 获取设备实时数据
         * 前端组态界面调用此方法获取设备数据（安卓大屏场景）
         * @param deviceId 设备ID（后端数据库的设备ID）
         * @return JSON格式的设备数据，格式与后端API /business/device_data/realtime/{deviceId} 一致
         */
        @JavascriptInterface
        public String getDeviceData(String deviceId) {
            Log.i(TAG, "");
            Log.i(TAG, "╔══════════════════════════════════════════════════════════════════╗");
            Log.i(TAG, "║           【JSBridge-getDeviceData】开始获取设备数据              ║");
            Log.i(TAG, "╚══════════════════════════════════════════════════════════════════╝");
            Log.i(TAG, "【请求参数】设备ID: " + deviceId);

            try {
                // ==================== 步骤1: 查找设备 ====================
                Log.i(TAG, "");
                Log.i(TAG, "┌──────────────────────────────────────────────────────────────────┐");
                Log.i(TAG, "│ 步骤1: 查找设备                                                  │");
                Log.i(TAG, "└──────────────────────────────────────────────────────────────────┘");
                Log.i(TAG, "【设备列表】当前设备总数: " + SubeiDeviceInfo.getInstance().deviceTaps.Rows.size());

                // 输出所有设备的基本信息
                Log.i(TAG, "【设备列表】遍历所有设备:");
                int index = 0;
                for (DeviceTaps.Item item : SubeiDeviceInfo.getInstance().deviceTaps.Rows) {
                    Log.i(TAG, "  [" + index + "] DeviceID=" + item.DeviceID +
                               ", DeviceNo=" + item.DeviceNo +
                               ", DeviceName=" + item.DeviceName +
                               ", DeviceType=" + item.DeviceType +
                               ", DeviceGatway=" + item.DeviceGatway +
                               ", DeviceStatus=" + item.DeviceStatus);
                    index++;
                }

                DeviceTaps.Item targetDevice = null;
                for (DeviceTaps.Item item : SubeiDeviceInfo.getInstance().deviceTaps.Rows) {
                    if (item.DeviceID != null && item.DeviceID.equals(deviceId)) {
                        targetDevice = item;
                        Log.i(TAG, "【匹配成功】找到目标设备: " + item.DeviceName + " (DeviceID=" + item.DeviceID + ")");
                        break;
                    }
                }

                if (targetDevice == null) {
                    Log.w(TAG, "【匹配失败】未找到设备ID: " + deviceId);
                    Log.w(TAG, "【提示】请检查前端传递的deviceId是否与APP端的DeviceID一致");
                    JSONObject errorResult = new JSONObject();
                    errorResult.put("code", 500);
                    errorResult.put("msg", "设备不存在");
                    errorResult.put("data", new JSONArray());
                    String errorJson = errorResult.toString();
                    Log.w(TAG, "【返回错误】" + errorJson);
                    return errorJson;
                }

                // ==================== 步骤2: 输出设备详细信息 ====================
                Log.i(TAG, "");
                Log.i(TAG, "┌──────────────────────────────────────────────────────────────────┐");
                Log.i(TAG, "│ 步骤2: 设备详细信息                                              │");
                Log.i(TAG, "└──────────────────────────────────────────────────────────────────┘");
                Log.i(TAG, "【设备基本信息】");
                Log.i(TAG, "  ├─ DeviceID (数据库ID): " + targetDevice.DeviceID);
                Log.i(TAG, "  ├─ DeviceNo (设备编号): " + targetDevice.DeviceNo);
                Log.i(TAG, "  ├─ DeviceName (设备名称): " + targetDevice.DeviceName);
                Log.i(TAG, "  ├─ DeviceType (设备类型): " + targetDevice.DeviceType);
                Log.i(TAG, "  ├─ DeviceTypeName (类型名称): " + targetDevice.DeviceTypeName);
                Log.i(TAG, "  ├─ DeviceGatway (子网关编号): " + targetDevice.DeviceGatway);
                Log.i(TAG, "  ├─ DeviceGatway485No (485站号): " + targetDevice.DeviceGatway485No);
                Log.i(TAG, "  ├─ DeviceStatus (设备状态): " + targetDevice.DeviceStatus);
                Log.i(TAG, "  ├─ DeviceStatusErr (状态描述): " + targetDevice.DeviceStatusErr);
                Log.i(TAG, "  ├─ DeviceDateRead (读取时间): " + targetDevice.DeviceDateRead);
                Log.i(TAG, "  └─ 属性字段数量: " + targetDevice.detail_Fields.size());

                // ==================== 步骤3: 输出属性数据详情 ====================
                Log.i(TAG, "");
                Log.i(TAG, "┌──────────────────────────────────────────────────────────────────┐");
                Log.i(TAG, "│ 步骤3: 属性数据详情                                              │");
                Log.i(TAG, "└──────────────────────────────────────────────────────────────────┘");

                String currentTime = SubeiDateUtils.getStringDate();
                JSONArray dataArray = new JSONArray();

                Log.i(TAG, "【属性列表】共 " + targetDevice.detail_Fields.size() + " 个属性:");
                Log.i(TAG, "  ┌────────┬────────────────────┬────────────────────┬────────────┬────────┐");
                Log.i(TAG, "  │ 序号   │ Code               │ Name               │ Value      │ Unit   │");
                Log.i(TAG, "  ├────────┼────────────────────┼────────────────────┼────────────┼────────┤");

                int fieldIndex = 0;
                for (DeviceTapField field : targetDevice.detail_Fields) {
                    // 格式化输出每个属性
                    String codeStr = padRight(field.Code != null ? field.Code : "", 18);
                    String nameStr = padRight(field.Name != null ? field.Name : "", 18);
                    String valueStr = padRight(field.Value != null ? field.Value : "", 10);
                    String unitStr = padRight(field.Unit != null ? field.Unit : "", 6);

                    Log.i(TAG, "  │ " + padRight(String.valueOf(fieldIndex), 6) +
                               "│ " + codeStr +
                               "│ " + nameStr +
                               "│ " + valueStr +
                               "│ " + unitStr + "│");

                    // 构建JSON对象
                    JSONObject propertyObj = new JSONObject();
                    propertyObj.put("code", field.Code != null ? field.Code : "");
                    propertyObj.put("name", field.Name != null ? field.Name : "");
                    propertyObj.put("unit", field.Unit != null ? field.Unit : "");
                    propertyObj.put("loadDate", currentTime);

                    // 构建history数组
                    JSONArray historyArray = new JSONArray();
                    JSONObject historyItem = new JSONObject();
                    historyItem.put("value", field.Value != null ? field.Value : "");
                    historyItem.put("loadDate", currentTime);
                    historyArray.put(historyItem);
                    propertyObj.put("history", historyArray);

                    // 构建config对象
                    JSONObject configObj = new JSONObject();
                    configObj.put("valueType", field.ValueType != null ? field.ValueType : "");
                    configObj.put("valueOption", field.ValueOption != null ? field.ValueOption : "");
                    propertyObj.put("config", configObj);

                    dataArray.put(propertyObj);
                    fieldIndex++;
                }
                Log.i(TAG, "  └────────┴────────────────────┴────────────────────┴────────────┴────────┘");

                // ==================== 步骤4: 构建返回结果 ====================
                Log.i(TAG, "");
                Log.i(TAG, "┌──────────────────────────────────────────────────────────────────┐");
                Log.i(TAG, "│ 步骤4: 构建返回结果                                              │");
                Log.i(TAG, "└──────────────────────────────────────────────────────────────────┘");

                JSONObject result = new JSONObject();
                result.put("code", 200);
                result.put("msg", "操作成功");
                result.put("data", dataArray);
                String collectTime = targetDevice.DeviceDateRead != null && !targetDevice.DeviceDateRead.isEmpty()
                    ? targetDevice.DeviceDateRead : currentTime;
                result.put("collectTime", collectTime);
                result.put("deviceStatus", targetDevice.DeviceStatus != null ? targetDevice.DeviceStatus : "离线");

                String jsonResult = result.toString();

                Log.i(TAG, "【返回结果摘要】");
                Log.i(TAG, "  ├─ code: 200");
                Log.i(TAG, "  ├─ msg: 操作成功");
                Log.i(TAG, "  ├─ collectTime: " + collectTime);
                Log.i(TAG, "  ├─ deviceStatus: " + (targetDevice.DeviceStatus != null ? targetDevice.DeviceStatus : "离线"));
                Log.i(TAG, "  ├─ 属性数量: " + dataArray.length());
                Log.i(TAG, "  └─ JSON长度: " + jsonResult.length() + " 字符");

                // 输出完整的JSON数据（用于调试）
                Log.d(TAG, "【完整JSON数据】" + jsonResult);

                Log.i(TAG, "");
                Log.i(TAG, "╔══════════════════════════════════════════════════════════════════╗");
                Log.i(TAG, "║           【JSBridge-getDeviceData】获取设备数据完成              ║");
                Log.i(TAG, "╚══════════════════════════════════════════════════════════════════╝");
                Log.i(TAG, "");

                return jsonResult;

            } catch (Exception e) {
                Log.e(TAG, "");
                Log.e(TAG, "╔══════════════════════════════════════════════════════════════════╗");
                Log.e(TAG, "║           【JSBridge-getDeviceData】发生异常                      ║");
                Log.e(TAG, "╚══════════════════════════════════════════════════════════════════╝");
                Log.e(TAG, "【异常信息】" + e.getMessage());
                Log.e(TAG, "【异常堆栈】");
                e.printStackTrace();
                try {
                    JSONObject errorResult = new JSONObject();
                    errorResult.put("code", 500);
                    errorResult.put("msg", "获取数据失败: " + e.getMessage());
                    errorResult.put("data", new JSONArray());
                    String errorJson = errorResult.toString();
                    Log.e(TAG, "【返回错误】" + errorJson);
                    return errorJson;
                } catch (Exception ex) {
                    return "{\"code\": 500, \"msg\": \"获取数据失败\", \"data\": []}";
                }
            }
        }

        /**
         * 字符串右填充（用于日志格式化输出）
         */
        private String padRight(String str, int length) {
            if (str == null) str = "";
            if (str.length() >= length) {
                return str.substring(0, length);
            }
            StringBuilder sb = new StringBuilder(str);
            while (sb.length() < length) {
                sb.append(" ");
            }
            return sb.toString();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        // 停止定时刷新任务
        if (mMainHandler != null) {
            mMainHandler.removeCallbacks(refreshRunnable);
        }

        // 清理WebView
        if (webView != null) {
            webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            webView.clearHistory();
            webView.destroy();
            webView = null;
        }
    }

    /**
     * 输出详细的屏幕信息到Logcat
     * 包括：屏幕分辨率、DPR、密度、尺寸等
     */
    private void logScreenInfo() {
        Log.w(TAG, "╔══════════════════════════════════════════════════════════════════╗");
        Log.w(TAG, "║                    【设备屏幕信息详情】                           ║");
        Log.w(TAG, "╚══════════════════════════════════════════════════════════════════╝");

        try {
            // 获取WindowManager和Display
            WindowManager windowManager = (WindowManager) getActivity().getSystemService(Context.WINDOW_SERVICE);
            Display display = windowManager.getDefaultDisplay();

            // 获取DisplayMetrics
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);

            // 获取真实分辨率（包括系统栏）
            DisplayMetrics realMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                display.getRealMetrics(realMetrics);
            } else {
                display.getMetrics(realMetrics);
            }

            // 获取屏幕尺寸（Point方式）
            Point size = new Point();
            Point realSize = new Point();
            display.getSize(size);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                display.getRealSize(realSize);
            } else {
                realSize = size;
            }

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 1. 基本屏幕信息                                                  │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            Log.w(TAG, "  ├─ 屏幕宽度(可用): " + displayMetrics.widthPixels + " px");
            Log.w(TAG, "  ├─ 屏幕高度(可用): " + displayMetrics.heightPixels + " px");
            Log.w(TAG, "  ├─ 屏幕宽度(真实): " + realMetrics.widthPixels + " px");
            Log.w(TAG, "  ├─ 屏幕高度(真实): " + realMetrics.heightPixels + " px");
            Log.w(TAG, "  ├─ Point尺寸(可用): " + size.x + " x " + size.y + " px");
            Log.w(TAG, "  └─ Point尺寸(真实): " + realSize.x + " x " + realSize.y + " px");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 2. 屏幕密度信息                                                  │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            Log.w(TAG, "  ├─ 密度(density): " + displayMetrics.density);
            Log.w(TAG, "  ├─ 密度DPI(densityDpi): " + displayMetrics.densityDpi);
            Log.w(TAG, "  ├─ 缩放密度(scaledDensity): " + displayMetrics.scaledDensity);
            Log.w(TAG, "  ├─ X方向DPI(xdpi): " + displayMetrics.xdpi);
            Log.w(TAG, "  └─ Y方向DPI(ydpi): " + displayMetrics.ydpi);

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 3. DPR(设备像素比)计算                                           │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            float dpr = displayMetrics.density;
            Log.w(TAG, "  ├─ DPR(Device Pixel Ratio): " + dpr);
            Log.w(TAG, "  ├─ 说明: DPR=" + dpr + " 表示1个CSS像素=" + dpr + "个物理像素");
            Log.w(TAG, "  ├─ CSS像素宽度: " + (displayMetrics.widthPixels / dpr) + " px");
            Log.w(TAG, "  └─ CSS像素高度: " + (displayMetrics.heightPixels / dpr) + " px");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 4. DP尺寸计算                                                    │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            float widthDp = displayMetrics.widthPixels / displayMetrics.density;
            float heightDp = displayMetrics.heightPixels / displayMetrics.density;
            float realWidthDp = realMetrics.widthPixels / displayMetrics.density;
            float realHeightDp = realMetrics.heightPixels / displayMetrics.density;
            Log.w(TAG, "  ├─ 屏幕宽度(可用): " + widthDp + " dp");
            Log.w(TAG, "  ├─ 屏幕高度(可用): " + heightDp + " dp");
            Log.w(TAG, "  ├─ 屏幕宽度(真实): " + realWidthDp + " dp");
            Log.w(TAG, "  └─ 屏幕高度(真实): " + realHeightDp + " dp");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 5. WebView可用空间计算（基于当前布局）                           │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            // 根据布局文件计算WebView可用空间
            // 顶部统计区域: 80dp + 8dp(marginTop) = 88dp
            // WebView margin: 上下左右各10dp
            float topStatsHeight = 88; // dp
            float webViewMargin = 10; // dp
            float webViewWidthDp = widthDp - (webViewMargin * 2);
            float webViewHeightDp = heightDp - topStatsHeight - (webViewMargin * 2);
            float webViewWidthPx = webViewWidthDp * displayMetrics.density;
            float webViewHeightPx = webViewHeightDp * displayMetrics.density;
            Log.w(TAG, "  ├─ 顶部统计区域高度: " + topStatsHeight + " dp");
            Log.w(TAG, "  ├─ WebView边距: " + webViewMargin + " dp (上下左右)");
            Log.w(TAG, "  ├─ WebView可用宽度: " + webViewWidthDp + " dp = " + webViewWidthPx + " px");
            Log.w(TAG, "  ├─ WebView可用高度: " + webViewHeightDp + " dp = " + webViewHeightPx + " px");
            Log.w(TAG, "  ├─ WebView CSS像素宽度: " + (webViewWidthPx / dpr) + " px");
            Log.w(TAG, "  └─ WebView CSS像素高度: " + (webViewHeightPx / dpr) + " px");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 6. 组态设计尺寸建议（scale=0.5）                                 │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            // 前端使用scale=0.5，所以设计尺寸 = CSS像素 * 2
            float designWidth = (webViewWidthPx / dpr) * 2;
            float designHeight = (webViewHeightPx / dpr) * 2;
            Log.w(TAG, "  ├─ 推荐设计宽度: " + designWidth + " px");
            Log.w(TAG, "  ├─ 推荐设计高度: " + designHeight + " px");
            Log.w(TAG, "  ├─ 当前配置尺寸: 1260 x 690 px");
            Log.w(TAG, "  └─ 差异: 宽度差=" + (designWidth - 1260) + "px, 高度差=" + (designHeight - 690) + "px");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 7. 设备信息                                                      │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            Log.w(TAG, "  ├─ 设备型号: " + Build.MODEL);
            Log.w(TAG, "  ├─ 设备品牌: " + Build.BRAND);
            Log.w(TAG, "  ├─ 设备制造商: " + Build.MANUFACTURER);
            Log.w(TAG, "  ├─ Android版本: " + Build.VERSION.RELEASE);
            Log.w(TAG, "  └─ SDK版本: " + Build.VERSION.SDK_INT);

            // 计算屏幕物理尺寸（英寸）
            double widthInches = displayMetrics.widthPixels / displayMetrics.xdpi;
            double heightInches = displayMetrics.heightPixels / displayMetrics.ydpi;
            double diagonalInches = Math.sqrt(widthInches * widthInches + heightInches * heightInches);

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 8. 屏幕物理尺寸                                                  │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            Log.w(TAG, "  ├─ 屏幕宽度: " + String.format("%.2f", widthInches) + " 英寸");
            Log.w(TAG, "  ├─ 屏幕高度: " + String.format("%.2f", heightInches) + " 英寸");
            Log.w(TAG, "  └─ 屏幕对角线: " + String.format("%.2f", diagonalInches) + " 英寸");

        } catch (Exception e) {
            Log.e(TAG, "获取屏幕信息失败: " + e.getMessage(), e);
        }

        Log.w(TAG, "╔══════════════════════════════════════════════════════════════════╗");
        Log.w(TAG, "║                    【屏幕信息输出完成】                           ║");
        Log.w(TAG, "╚══════════════════════════════════════════════════════════════════╝");
    }
}
