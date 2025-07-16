package com.subei.tools.System;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;


import com.subei.subei_tools.common.SubeiCommon;
import com.subei.bt.data.SubeiDeviceInfo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class SubeiApp {

    static HashMap<String, Integer> filterMap;

    private static String read(String path) throws IOException {

        StringBuilder output = new StringBuilder();
        BufferedReader reader = new BufferedReader(new FileReader(path));
        output.append(reader.readLine());

        for (String line = reader.readLine(); line != null; line = reader.readLine()) {
            output.append('\n').append(line);
        }
        reader.close();
        return output.toString().trim();// 不调用trim()，包名后会带有乱码
    }

    /**
     * 初始化filter
     */
    public static void initFliter() {
        if (filterMap == null) {
            filterMap = new HashMap<String, Integer>();
        }
        if (filterMap.isEmpty() || filterMap.size() == 0) {
            filterMap.put("com.android.systemui", 0);
            filterMap.put("com.aliyun.ams.assistantservice", 0);
            filterMap.put("com.meizu.cloud", 0);
            filterMap.put("com.android.incallui", 0);
            filterMap.put("com.amap.android.location", 0);
            filterMap.put("com.android.providers.contacts", 0);
            filterMap.put("com.samsung.android.providers.context", 0);
            filterMap.put("com.android.dialer", 0);
            filterMap.put("com.waves.maxxservice", 0);
            filterMap.put("com.lge.camera", 0);
            filterMap.put("se.dirac.acs", 0);
            filterMap.put("/", 0);
        }
    }

    public static boolean isContainsFilter(String cmdline) {

        boolean flag = false;

        if (filterMap == null || filterMap.isEmpty() || filterMap.size() == 0) {
            initFliter();
        }

        if (filterMap != null) {
            for (String key : filterMap.keySet()) {
                if (cmdline.contains(key)) {
                    flag = true;
                    break;
                }
            }
        }
        return flag;
    }

    /**
     * 判断是否为第三方应用，并且有界面的应用
     *
     * @param context
     * @param packageName
     * @return true:第三方应用，并且有界面
     */
    public static boolean isUserApp(Context context, String packageName) {

        List<String> names = new ArrayList<String>();
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_HOME);

        List<ResolveInfo> list = packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY);
        for (ResolveInfo resolveInfo : list) {
            names.add(resolveInfo.activityInfo.packageName);
        }

        if (!names.contains(packageName)) {
            if (packageManager.getLaunchIntentForPackage(packageName) != null) {
                return true;
            }
        }

        return false;
    }

    /**
     * 是否为桌面应用
     *
     * @param context
     * @param packageName
     * @return
     */
    public static boolean isLauncherApp(Context context, String packageName) {

        List<String> names = new ArrayList<String>();
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_HOME);

        List<ResolveInfo> list = packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY);
        for (ResolveInfo resolveInfo : list) {
            names.add(resolveInfo.activityInfo.packageName);
        }
        if (names.contains(packageName)) {
            return true;
        }
        return false;
    }

    public static class AppInfo {

        public String Name = "";
        public Drawable icon = null;
        public String PackageName = "";
        public String VersionCode = "";
        public String VersionName = "";

    }

    public static AppInfo GetAppInfo(Context context, String packageName) {

        AppInfo appInfo = new AppInfo();
        appInfo.Name = "";
        appInfo.icon = null;
        appInfo.PackageName = "";
        appInfo.VersionCode = "";
        appInfo.VersionName = "";

        if (!isAppSetup(context, packageName)) {
            return appInfo;
        }

        try {

            PackageManager pckMan = context.getPackageManager();
            PackageInfo packinfo = pckMan.getPackageInfo(packageName, 0);

            appInfo.Name = packinfo.applicationInfo.loadLabel(pckMan).toString();
            appInfo.icon = packinfo.applicationInfo.loadIcon(pckMan);
            appInfo.PackageName = packinfo.packageName;
            appInfo.VersionCode = Integer.toString(packinfo.versionCode);
            appInfo.VersionName = packinfo.versionName;

        } catch (Exception e) {
        }

        return appInfo;
    }

    public static int GetAppPid(Context context, String packageName) {

        ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningAppProcessInfo> mRunningProcess = am.getRunningAppProcesses();
        int pid = -1;
        for (ActivityManager.RunningAppProcessInfo amProcess : mRunningProcess) {
            if (amProcess.processName.equals(packageName)) {
                pid = amProcess.pid;
                break;
            }
        }
        return pid;
    }

    //获取当前本地apk的版本
    public static String GetApkVersion(Context mContext) {
        String versionCode = "";
        try {
            //获取软件版本号，对应AndroidManifest.xml下android:versionCode
            versionCode = mContext.getPackageManager().getPackageInfo(mContext.getPackageName(), 0).versionCode + "";
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return versionCode;
    }


    //判断手机是否安装某个应用
    public static boolean isAppSetup(Context context, String appPackageName) {

        try {

            final PackageManager packageManager = context.getPackageManager();//获取packagemanager
            List<PackageInfo> pinfo = packageManager.getInstalledPackages(0);//获取所有已安装程序的包信息
            List<String> pName = new ArrayList<String>();//用于存储所有已安装程序的包名

            //从pinfo中将包名字逐一取出，压入pName list中
            if (pinfo != null) {
                for (int i = 0; i < pinfo.size(); i++) {
                    String pn = pinfo.get(i).packageName;
                    pName.add(pn);
                }
            }

            //判断pName中是否有目标程序的包名，有TRUE，没有FALSE
            boolean isSetup = pName.contains(appPackageName);

            if (isSetup) {
                Log.i("APP检测", appPackageName + "---已安装");
            } else {
                Log.e("APP检测", appPackageName + "---不存在");
            }

            return isSetup;
        } catch (Exception ex) {
            return true;
        }
    }

    //打开APK
    public static void OpenApk(Context mContext, String packagename, String activeity) {

        if (packagename.equals("")) return;
        if (activeity.equals("")) return;

        if (!isAppSetup(mContext, packagename)) {
            SubeiDeviceInfo mDeviceInfo = SubeiDeviceInfo.getInstance();
            return;
        }

        try {

            PackageManager packageManager = mContext.getPackageManager();
            Intent intent = packageManager.getLaunchIntentForPackage(packagename);
            if (intent != null) {

                intent.putExtra("type", "110");
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                mContext.startActivity(intent);

                SubeiCommon.Toast(mContext, "启动APP:" + packagename);
                Log.i("启动APP", packagename + "---启动成功");
            }

        } catch (Exception ex) {
        }
    }

    //打开APk
    public static void RunApk(Context mContext, String packagename) {
        try {

            Log.i("启动APP", packagename + "---开始启动");
            if (packagename.equals("")) return;

            if (!isAppSetup(mContext, packagename)) {
                SubeiDeviceInfo mDeviceInfo = SubeiDeviceInfo.getInstance();
                return;
            }

            PackageManager packageManager = mContext.getPackageManager();
            Intent intent = packageManager.getLaunchIntentForPackage(packagename);
            if (intent != null) {

                intent.putExtra("type", "110");
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                mContext.startActivity(intent);

                SubeiCommon.Toast(mContext, "启动APP:" + packagename);
                Log.i("启动APP", packagename + "---成功启动");
            }

        } catch (Exception ex) {
        }
    }

    //卸载
    public static void DeleteApk(Context context, String packageName) {

        if (packageName.equals("")) {
            return;
        }

        try {
            Intent uninstall_intent = new Intent();
            uninstall_intent.setAction(Intent.ACTION_DELETE);
            uninstall_intent.setData(Uri.parse("package:" + packageName));
            context.startActivity(uninstall_intent);
        } catch (Exception ex) {

        }
    }

    //安装升级包
    public static void InstallApk(File file) {

        Intent intent = new Intent();

        //执行动作
        intent.setAction(Intent.ACTION_VIEW);

        //执行的数据类型
        intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");

        //关键点：安装完成后执行打开
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

    }

}
