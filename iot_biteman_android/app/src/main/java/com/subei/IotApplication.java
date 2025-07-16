package com.subei;


import android.app.Application;
import android.content.Context;


import com.subei.tools.System.SubeiCrashHandler;
import com.subei.subei_tools.commonCache.AsyncImageLoader;

// Demo 使用注意事项：
// 1.属性上报等与云端的操作 必须在初始化完成onInitDone之后执行；
// 2.初始化的时候请确保网络是OK的，如果初始化失败了，可以在网络连接再次初始化；
//
public class IotApplication extends Application {

    public static Context mContext;
    public static AsyncImageLoader asyncImageLoader;

    @Override
    public void onCreate() {

        super.onCreate();

        mContext = this.getApplicationContext();
        SubeiCrashHandler.getInstance().init(mContext);

        asyncImageLoader = new AsyncImageLoader(mContext);
        asyncImageLoader.setCache2File(true);

    }


    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
//        MultiDex.install(base);
    }


}
