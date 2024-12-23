package com.game.platform.Sound;

import com.game.platform.Sound.BackgroundMusic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import javax.sound.sampled.Clip;

import static org.mockito.Mockito.*;

class BackgroundMusicTest {

    private Clip mockClip;
    private BackgroundMusic backgroundMusic;

    @BeforeEach
    void setUp() {
        mockClip = Mockito.mock(Clip.class);
        backgroundMusic = new BackgroundMusic(mockClip);
    }

    @Test
    void testStart() {
        backgroundMusic.start();

        verify(mockClip, times(1)).setMicrosecondPosition(0);
        verify(mockClip, times(1)).start();
        verify(mockClip, times(1)).loop(Clip.LOOP_CONTINUOUSLY);
    }

    @Test
    void testStop() {
        backgroundMusic.stop();

        verify(mockClip, times(1)).stop();
    }

    @Test
    void testSetSound() {
        Clip anotherMockClip = Mockito.mock(Clip.class);
        backgroundMusic.setSound(anotherMockClip);

        assert backgroundMusic.getSound() == anotherMockClip;
    }

    @Test
    void testGetSound() {
        assert backgroundMusic.getSound() == mockClip;
    }
}