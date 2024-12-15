package com.game.platform.Sound;

import javax.sound.sampled.Clip;

public interface MP3 {

    void start();
    void stop();

    void setSound(Clip sound);
    Clip getSound();

}
