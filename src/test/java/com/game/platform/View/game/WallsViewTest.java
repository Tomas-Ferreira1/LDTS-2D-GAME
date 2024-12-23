package com.game.platform.View.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.fixed.walls.Walls;
import com.game.platform.view.game.WallsView;
import com.game.platform.view.sprites.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Map;

import static org.mockito.Mockito.*;

public class WallsViewTest {

    private WallsView wallsView;
    private Walls mockWall;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        wallsView = new WallsView();
        mockWall = mock(Walls.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);
    }

    @Test
    void testDraw() throws IOException, NoSuchFieldException, IllegalAccessException {
        when(mockWall.getSpritePath()).thenReturn("path/to/sprite");
        when(mockWall.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(5);
        when(mockPosition.getY()).thenReturn(10);

        GUI mockGUI = mock(GUI.class);

        Field spriteCacheField = WallsView.class.getDeclaredField("spriteCache");
        spriteCacheField.setAccessible(true);
        ((Map<String, Sprite>) spriteCacheField.get(wallsView)).put("path/to/sprite", mockSprite);

        wallsView.draw(mockWall, mockGUI);

        verify(mockSprite).draw(any(), eq(5), eq(10), anyLong());
    }
}
