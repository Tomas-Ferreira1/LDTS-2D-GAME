package com.game.platform.Sound;

import javax.sound.sampled.Clip;

public class BackgroundMusic extends SoundLoader{

    private Clip sound;

    public BackgroundMusic(Clip sound){
        this.sound = sound;
    }

    public void start() {
        sound.setMicrosecondPosition(0);
        sound.start();
        sound.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop() {
        sound.stop();
    }

    public void setSound(Clip sound) {
        this.sound = sound;
    }

    public Clip getSound() {
        return sound;
    }
}
