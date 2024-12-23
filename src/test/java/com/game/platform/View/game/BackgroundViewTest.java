package com.game.platform.View.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.background.Background;
import com.game.platform.model.elements.Position;
import com.game.platform.view.game.BackgroundView;
import com.game.platform.view.sprites.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Map;

import static org.mockito.Mockito.*;

public class BackgroundViewTest {

    private BackgroundView backgroundView;
    private Background mockBackground;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        backgroundView = new BackgroundView();
        mockBackground = mock(Background.class);
        GUI mockGUI = mock(GUI.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);
    }

    @Test
    void testDraw() throws IOException, NoSuchFieldException, IllegalAccessException {
        when(mockBackground.getSpritePath()).thenReturn("path/to/sprite");
        when(mockBackground.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(5);
        when(mockPosition.getY()).thenReturn(10);

        GUI mockGUI = mock(GUI.class);

        var spriteCacheField = BackgroundView.class.getDeclaredField("spriteCache");
        spriteCacheField.setAccessible(true);
        ((Map<String, Sprite>) spriteCacheField.get(backgroundView)).put("path/to/sprite", mockSprite);

        backgroundView.draw(mockBackground, mockGUI);

        verify(mockSprite).draw(any(), eq(5), eq(10), anyLong());
    }
}