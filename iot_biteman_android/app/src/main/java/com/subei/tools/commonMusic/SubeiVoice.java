package com.subei.tools.commonMusic;

import android.content.Context;
import android.media.AudioManager;
import android.media.SoundPool;
import android.util.Log;

import com.subei.bt.R;

public class SubeiVoice {

    public static Integer index = 0;

    public enum ePlayFile {

        pay_house_01_welcome("欢迎使用智能水肥机", 1);

        // 成员变量
        private String name;
        private int index;

        // 构造方法
        private ePlayFile(String name, int index) {
            this.name = name;
            this.index = index;
        }

        //覆盖方法
        @Override
        public String toString() {
            return this.name;
        }
    }

    // SoundPool对象
    public static SoundPool mSoundPlayer = new SoundPool(10, AudioManager.STREAM_SYSTEM, 5);
    public static SubeiVoice soundPlayUtils;

    //初始化
    public static SubeiVoice init(Context mContext) {

        if (soundPlayUtils == null) {
            soundPlayUtils = new SubeiVoice();
        }

        mSoundPlayer.load(mContext, R.raw.pay_house_01_welcome, 1);
        return soundPlayUtils;
    }

    //播放声音
    public static void play(ePlayFile e) {
        stop();
        index = mSoundPlayer.play(e.index, 1, 1, 0, 0, 1);
        Log.i("播放文件", "文件名---" + e.index);
    }

    //停止声音
    public static void stop() {
        if (mSoundPlayer!=null) {
            mSoundPlayer.stop(index);
        }
        Log.i("停止文件", "文件名---" + index);
    }
}
