package com.subei.tools.commonMusic;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.util.Log;

import java.util.Locale;

public class SubeiSpeechUtils {

    private TextToSpeech textToSpeech; // TTS对象

    private static final String TAG = "SpeechUtils";
    private static SubeiSpeechUtils singleton;

    public static SubeiSpeechUtils getInstance(Context context) {
        if (singleton == null) {
            synchronized (SubeiSpeechUtils.class) {
                if (singleton == null) {
                    singleton = new SubeiSpeechUtils();
                    singleton.textToSpeech = new TextToSpeech(context, new TextToSpeech.OnInitListener() {
                        @Override
                        public void onInit(int i) {
                            Log.d(TAG, "文字转语音---初始开始---" + i);
                            if (i == TextToSpeech.SUCCESS) {
                                singleton.textToSpeech.setLanguage(Locale.SIMPLIFIED_CHINESE);
                                singleton.textToSpeech.setPitch(1.0f);// 设置音调，值越大声音越尖（女生），值越小则变成男声,1.0是常规
                                singleton.textToSpeech.setSpeechRate(0.8f);
                            }
                        }
                    });
                }
            }
        }
        return singleton;
    }

    public void speakText(String text) {
        if (textToSpeech != null) {
            try {
                Log.d(TAG, "文字转语音---转换开始---" + text);
                textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null);
                Log.d(TAG, "文字转语音---转换成功---" + text);
            } catch (Exception ex) {
                Log.d(TAG, "文字转语音---转换失败---" + text + "---" + ex.getMessage());
            }
        }
    }

}
