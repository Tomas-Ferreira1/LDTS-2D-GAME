package com.game.platform.Sound;

import com.game.platform.Sound.SoundLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SoundLoaderTest {

    private SoundLoader soundLoader;
    private AudioInputStream mockAudioInputStream;
    private Clip mockClip;

    @BeforeEach
    void setUp() {
        soundLoader = new SoundLoader();
        mockAudioInputStream = Mockito.mock(AudioInputStream.class);
        mockClip = Mockito.mock(Clip.class);
    }

    @Test
    void testLoadSoundSuccess() throws Exception {

        doNothing().when(mockClip).open(mockAudioInputStream);

        Clip result = soundLoader.loadSound(mockAudioInputStream, mockClip);

        verify(mockClip, times(1)).open(mockAudioInputStream);
        assertEquals(mockClip, result);
    }

    @Test
    void testLoadSoundFailure() throws LineUnavailableException, IOException {
        doThrow(new RuntimeException("Simulated exception")).when(mockClip).open(mockAudioInputStream);


        Exception exception = assertThrows(Exception.class, () ->
                soundLoader.loadSound(mockAudioInputStream, mockClip)
        );

        assertEquals("Unable to load sound file!", exception.getMessage());
    }
}