package com.subei.tools.commonMusic;

import android.media.MediaRecorder;
import android.os.Environment;
import android.util.Log;

import java.io.File;
import java.io.IOException;

public class SubeiAudioRecords {

    String TAG = "录音操作";

    String mFilePath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/SoundRecorder/";
    String mFileName;

    MediaRecorder mRecorder;

    // 设置录音文件的名字和保存路径
    private String setFileNameAndPath() {
        File f;
        do {
            mFileName = System.currentTimeMillis() + ".mp4";
            f = new File(mFilePath + mFileName);
        } while (f.exists() && !f.isDirectory());
        return mFileName;
    }

    // 开始录音
    public void startRecording() {

        setFileNameAndPath();

        mRecorder = new MediaRecorder();
        mRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        mRecorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4); //录音文件保存的格式，这里保存为 mp4
        mRecorder.setOutputFile(mFilePath); // 设置录音文件的保存路径
        mRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
        mRecorder.setAudioChannels(1);

        // 设置录音文件的清晰度
        mRecorder.setAudioSamplingRate(44100);
        mRecorder.setAudioEncodingBitRate(192000);

        try {
            mRecorder.prepare();
            mRecorder.start();
        } catch (IOException e) {
            Log.e(TAG, "prepare() failed");
        }
    }

    // 停止录音
    public String stopRecording() {
        mRecorder.stop();
        mRecorder.release();
        mRecorder = null;
        return mFilePath;
    }

}
