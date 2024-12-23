package com.game.platform.View.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.view.game.EnemyView;
import com.game.platform.view.sprites.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Map;

import static org.mockito.Mockito.*;

public class EnemyViewTest {

    private EnemyView enemyView;
    private Enemy mockEnemy;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        enemyView = new EnemyView();
        mockEnemy = mock(Enemy.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);
    }

    @Test
    void testDraw() throws IOException, NoSuchFieldException, IllegalAccessException {
        when(mockEnemy.getSpritePath()).thenReturn("path/to/sprite");
        when(mockEnemy.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(5);
        when(mockPosition.getY()).thenReturn(10);

        GUI mockGUI = mock(GUI.class);

        Field spriteCacheField = EnemyView.class.getDeclaredField("spriteCache");
        spriteCacheField.setAccessible(true);
        ((Map<String, Sprite>) spriteCacheField.get(enemyView)).put("path/to/sprite", mockSprite);

        enemyView.draw(mockEnemy, mockGUI);

        verify(mockSprite).draw(any(), eq(5), eq(10), anyLong());
    }
}
