
package com.subei.tools.commonFile;


import android.util.Log;

import org.json.JSONObject;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class SubeiJson {

    static String TAG = "JSON操作";

    public static String createDir(String dirPath) {
        try {
            File file = new File(dirPath);
            if (file.getParentFile().exists()) {
                Log.i(TAG, "创建文件夹---" + file.getAbsolutePath());
                file.mkdirs();
                return file.getAbsolutePath();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dirPath;
    }

    //判断文件是否存在
    public static boolean fileIsExists(String strFile) {

        try {
            File f = new File(strFile);
            if (!f.exists()) {
                return false;
            }
        } catch (Exception e) {
            return false;
        }

        return true;
    }

    //获得文件内容
    public static String ReadFile(String path) {

        if (path.equals("")) return "";
        File file = null;

        try {

            file = new File(path);
            if (!file.exists()) {
                Log.e(TAG, "本地文件不存在1--" + path);
                return "";
            }

            //得到字节流
            InputStream in = new FileInputStream(file);//实例化FileInputStream
            //将字节流转化成字符流，并指定字符集
            InputStreamReader isr = new InputStreamReader(in, StandardCharsets.UTF_8);

            String results = "";
            int tmp;
            while ((tmp = isr.read()) != -1) {
                results += (char) tmp;
            }

            Log.e(TAG, "ReadJson成功---" + path + "---" + results);
            return results;

        } catch (IOException e) {
            Log.e(TAG, "ReadJson失败---" + path + "---" + e.getMessage());
        }
        return "";
    }

    //写文件
    public static void WriteFile(String localpath, String content) {

        File file = new File(localpath);

        if (file.isDirectory()) {
            file.delete();
        }

        //创建目录之后再创建文件
        if (!file.getParentFile().exists()) {
            createDir(file.getParentFile().getAbsolutePath());
        }

        FileWriter writer = null;
        try {
            // 打开一个写文件器，构造函数中的第二个参数true表示以追加形式写文件
            writer = new FileWriter(localpath, false);
            writer.write(content);
            Log.e(TAG, "WriteFile成功---" + localpath + "---" + content);

        } catch (IOException e) {
            e.printStackTrace();
            Log.e(TAG, "WriteFile失败---" + localpath + "---" + content + "---" + e.getMessage());
        } finally {
            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    //写文件－追加
    public static void WriteFileAdd(String localpath, String content) {
        FileWriter writer = null;
        try {
            // 打开一个写文件器，构造函数中的第二个参数true表示以追加形式写文件
            writer = new FileWriter(localpath, true);
            writer.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    //删除单个文件
    public static boolean DeleteFile(String fileName) {
        File file = new File(fileName);
        // 如果文件路径所对应的文件存在，并且是一个文件，则直接删除
        if (file.exists() && file.isFile()) {
            if (file.delete()) {
                System.out.println("删除单个文件" + fileName + "成功！");
                return true;
            } else {
                System.out.println("删除单个文件" + fileName + "失败！");
                return false;
            }
        } else {
            System.out.println("删除单个文件失败：" + fileName + "不存在！");
            return false;
        }
    }


}

