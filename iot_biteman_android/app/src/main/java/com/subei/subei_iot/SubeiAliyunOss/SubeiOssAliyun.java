package com.subei.subei_iot.SubeiAliyunOss;

import static me.shouheng.compress.strategy.config.ScaleMode.SCALE_SMALLER;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.format.DateFormat;
import android.util.Log;

import com.alibaba.sdk.android.oss.OSS;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSPlainTextAKSKCredentialProvider;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.subei.IotApplication;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

import me.shouheng.compress.Compress;
import me.shouheng.compress.listener.CompressListener;
import me.shouheng.compress.strategy.Strategies;

public class SubeiOssAliyun {


    private static final String ENDPOINT = "https://oss-cn-guangzhou.aliyuncs.com/";
    private static final String BUCKET_NAME = "szkuaiya";
    private static final String AccessKeySecret = "kAkWFrFkwQU1GvThNkOMveJepI11fE";
    private static final String OSSAccessKeyId = "LTAI5t9WCXjDZkT1JhKwe4sK";

    private static OSS getOSSClient() {
        OSSCredentialProvider credentialProvider = new OSSPlainTextAKSKCredentialProvider(OSSAccessKeyId, AccessKeySecret);
        return new OSSClient(IotApplication.mContext, ENDPOINT, credentialProvider);
    }

    /**
     * 上传方法
     *
     * @param objectKey 标识
     * @param path      需上传文件的路径
     * @return 外网访问的路径
     */
    private static String upload(String objectKey, String path) {
        // 构造上传请求
        PutObjectRequest request = new PutObjectRequest(BUCKET_NAME, objectKey, path);
        try {
            //得到client
            OSS client = getOSSClient();
            //上传获取结果
            PutObjectResult result = client.putObject(request);
            Log.e("oss操作", "返回结果---:" + result);
            //获取可访问的url
            String url = client.presignPublicObjectURL(BUCKET_NAME, objectKey);
            Log.e("oss操作", "返回成功---:" + result);
            return url;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("oss操作", "返回失败---:" + e.getMessage());
            return "";
        }

    }

    /**
     * 上传普通图片
     *
     * @param path 本地地址
     * @return 服务器地址
     */
    public static String uploadImage(String path) {
        String key = getObjectImageKey(path);
        return upload(key, path);
    }

    /**
     * 上传audio
     *
     * @param path 本地地址
     * @return 服务器地址
     */
    public static String uploadAudio(String path) {
        String key = getObjectAudioKey(path);
        return upload(key, path);
    }

    /**
     * 获取时间
     *
     * @return 时间戳 例如:201805
     */
    private static String getDateString() {
        return DateFormat.format("yyyyMM", new Date()).toString();
    }

    /**
     * 返回key
     *
     * @param path 本地路径
     * @return key
     */
    //格式: image/201805/sfdsgfsdvsdfdsfs.jpg
    private static String getObjectImageKey(String path) {
        String fileMd5 = HashUtil.getMD5String(new File(path));
        String dateString = getDateString();
        return String.format("image/%s/%s.jpg", dateString, fileMd5);
    }

    //格式: audio/201805/sfdsgfsdvsdfdsfs.mp3
    private static String getObjectAudioKey(String path) {
        String fileMd5 = HashUtil.getMD5String(new File(path));
        String dateString = getDateString();
        return String.format("audio/%s/%s.mp3", dateString, fileMd5);
    }

    ///////////////////////////////////////////////////

    public static void Compress(Context context, File file) {

        try {
            Compress compress = Compress.Companion.with(context, file);
            compress
                    // 指定要求的图片的质量
                    .setQuality(60)
                    // 指定文件的输出目录（如果返回结果不是 File 的会，无效）
                    .setTargetDir("")
                    // 指定压缩结果回调（如哦返回结果不是 File 则不会被回调到）
                    .setCompressListener(new CompressListener() {
                        @Override
                        public void onStart() {

                        }

                        @Override
                        public void onSuccess(File file) {

                        }

                        @Override
                        public void onError(Throwable throwable) {

                        }
                    })
                    .strategy(Strategies.INSTANCE.compressor())
                    .setMaxHeight(600f)
                    .setMaxWidth(800f)
                    .setScaleMode(SCALE_SMALLER)
                    .launch();


        } catch (Exception ex) {
        }

    }

    /**
     * 保存bitmap到本地
     *
     * @param context the context
     * @param mBitmap the m bitmap
     * @return string
     */
    public static String saveBitmap(Context context, Bitmap mBitmap, String savePath) {
        File filePic;
        try {
            filePic = new File(savePath + "_photo.jpg");
            if (!filePic.exists()) {
                filePic.getParentFile().mkdirs();
                filePic.createNewFile();
            }
            FileOutputStream fos = new FileOutputStream(filePic);
            //不压缩，保存本地
            mBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
            fos.flush();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return filePic.getAbsolutePath();
    }

}
