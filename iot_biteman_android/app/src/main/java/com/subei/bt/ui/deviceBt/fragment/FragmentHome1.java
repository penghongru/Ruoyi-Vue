package com.subei.bt.ui.deviceBt.fragment;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.utils.TokenManager;

/**
 * 总览Fragment - 使用WebView加载PC端页面
 */
public class FragmentHome1 extends BaseFragment {
    
    private static final String TAG = "FragmentHome1";
    private static final String BASE_URL = "http://47.107.230.14"; // PC端地址
//    private static final String BASE_URL = "http://192.168.101.64"; // PC端地址

    private WebView webView;
    private TokenManager tokenManager;
    
    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_home1;
    }
    
    @Override
    public void initView(View view) {
        Log.d(TAG, "========================================");
        Log.d(TAG, "🚀 FragmentHome1 初始化开始");
        Log.d(TAG, "========================================");

        // ⭐⭐⭐ 关键: 设置Fragment状态为SUCCESS,显示内容视图
        setUpState(State.SUCCESS);
        Log.d(TAG, "✅ Fragment状态已设置为SUCCESS");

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

        Log.d(TAG, "========================================");
        Log.d(TAG, "🚀 FragmentHome1 初始化完成");
        Log.d(TAG, "========================================");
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
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        // 清理WebView
        if (webView != null) {
            webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            webView.clearHistory();
            webView.destroy();
            webView = null;
        }
    }
}
