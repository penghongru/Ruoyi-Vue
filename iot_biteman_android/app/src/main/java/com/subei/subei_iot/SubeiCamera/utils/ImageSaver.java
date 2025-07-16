package com.subei.subei_iot.SubeiCamera.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.Image;
import android.os.Environment;
import android.util.Log;

import com.subei.subei_iot.SubeiCamera.view.Camera2FragmentVideo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

public class ImageSaver implements Runnable {
    Image reader;

    public ImageSaver(Image reader) {
        this.reader = reader;
    }

    @Override
    public void run() {
        Log.d(Camera2FragmentVideo.TAG, "正在保存图片");
        File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsoluteFile();
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, System.currentTimeMillis() + ".jpg");
        FileOutputStream outputStream = null;
        try {
            outputStream = new FileOutputStream(file);
            ByteBuffer buffer = reader.getPlanes()[0].getBuffer();
            byte[] buff = new byte[buffer.remaining()];
            buffer.get(buff);
            BitmapFactory.Options ontain = new BitmapFactory.Options();
            ontain.inSampleSize = 50;
            Bitmap bm = BitmapFactory.decodeByteArray(buff, 0, buff.length, ontain);
            //Message.obtain(mUIHandler, SETIMAGE, bm).sendToTarget();
            outputStream.write(buff);
            Log.d(Camera2FragmentVideo.TAG, "保存图片完成");
        }
        //
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        //
        catch (IOException e) {
            e.printStackTrace();
        }
        //
        finally {
            if (reader != null) {
                reader.close();
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}