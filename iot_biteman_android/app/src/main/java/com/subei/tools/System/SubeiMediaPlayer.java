package com.subei.tools.System;

import android.media.MediaPlayer;

public class SubeiMediaPlayer {

   static MediaPlayer mediaPlayer = new MediaPlayer();

    public  static void Play(String url) {
        try {
            mediaPlayer.setDataSource(url);
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mediaPlayer) {
                    mediaPlayer.start();
                }
            });
        }catch (Exception ex)
        {

        }
    }

}
