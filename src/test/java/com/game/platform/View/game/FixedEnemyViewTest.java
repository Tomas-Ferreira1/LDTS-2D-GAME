package com.game.platform.View.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.enemies.fixed.Fixed;
import com.game.platform.view.game.FixedEnemyView;
import com.game.platform.view.sprites.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Map;

import static org.mockito.Mockito.*;

public class FixedEnemyViewTest {

    private FixedEnemyView fixedEnemyView;
    private Fixed mockFixedEnemy;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        fixedEnemyView = new FixedEnemyView();
        mockFixedEnemy = mock(Fixed.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);
    }

    @Test
    void testDraw() throws IOException, NoSuchFieldException, IllegalAccessException {
        when(mockFixedEnemy.getSpritePath()).thenReturn("path/to/sprite");
        when(mockFixedEnemy.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(5);
        when(mockPosition.getY()).thenReturn(10);

        GUI mockGUI = mock(GUI.class);

        Field spriteCacheField = FixedEnemyView.class.getDeclaredField("spriteCache");
        spriteCacheField.setAccessible(true);
        ((Map<String, Sprite>) spriteCacheField.get(fixedEnemyView)).put("path/to/sprite", mockSprite);

        fixedEnemyView.draw(mockFixedEnemy, mockGUI);

        verify(mockSprite).draw(any(), eq(5), eq(10), anyLong());
    }
}
