
package com.subei.tools.commonFile;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SubeiDownUtils {

    private String mSaveMessage;
    private Callback mCallback;

    private static String TAG = "下载文件";

    // 含有5个线程的线程池
    private static final ExecutorService executorService = Executors.newFixedThreadPool(5);

    //handler
    private Handler messageHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {

            if (mSaveMessage.startsWith("err")) {
                mCallback.onFailed(msg.obj + "");
            } else {
                mCallback.onSuccess(msg.obj + "");
            }

        }
    };

    //接口
    public interface Callback {

        void onSuccess(String fileName);

        void onFailed(String error);
    }

    //下载任务
    public void downloadTask(Context context, final String fileUrl, final String fileDir, final String fileName, Callback callback) {

        mCallback = callback;

        executorService.submit(new Runnable() {
            @Override
            public void run() {

                boolean b = downloadFile(fileUrl, fileDir, fileName);
                if (b) {
                    mSaveMessage = fileName;
                } else {
                    mSaveMessage = "err:图片没有数据！";
                }

                messageHandler.sendMessage(messageHandler.obtainMessage());

            }
        });

    }

    //下载操作
    public boolean downloadFile(String url, String fileDir, String fileName) {

        try {

            Long startTime = System.currentTimeMillis();

            File file = new File(fileDir);
            if (!file.exists()) {
                file.mkdirs();
            }

            final File to = new File(fileDir + "/" + fileName);
            if (to.exists()) {
                to.renameTo(new File(fileDir + "/_" + fileName));
                deleteFile(to);
            } else {
                to.createNewFile();
            }

            //获取文件名
            URL myURL = new URL(url);
            URLConnection conn = myURL.openConnection();
            conn.connect();
            InputStream is = conn.getInputStream();
            int fileSize = conn.getContentLength();//根据响应获取文件大小
            if (fileSize <= 0) {
                return false;
            }
            if (is == null) {
                return false;
            }

            //把数据存入路径+文件名
            FileOutputStream fos = new FileOutputStream(fileDir + "/" + fileName, false);
            byte buf[] = new byte[1024];
            int downLoadFileSize = 0;

            do {
                //循环读取
                int numread = is.read(buf);
                if (numread == -1) {
                    break;
                }
                fos.write(buf, 0, numread);
                downLoadFileSize += numread;
                //更新进度条
            } while (true);

            is.close();
            Log.i(TAG, "下载成功---用时" + (System.currentTimeMillis() - startTime) + "毫秒，文件大小" + downLoadFileSize + "字节");

            return true;

        } catch (Exception ex) {
            Log.i(TAG, "下载失败---" + ex.getMessage());
            return false;
        }
    }

    public void deleteFile(File file) {
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            for (int i = 0; i < files.length; i++) {
                File f = files[i];
                deleteFile(f);
            }
            file.delete();//如要保留文件夹，只删除文件，请注释这行
        } else if (file.exists()) {
            file.delete();
        }
    }


}
