package com.game.platform.View.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.view.game.CollectableView;
import com.game.platform.view.sprites.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Map;

import static org.mockito.Mockito.*;

public class CollectableViewTest {

    private CollectableView collectableView;
    private Collectable mockCollectable;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        collectableView = new CollectableView();
        mockCollectable = mock(Collectable.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);
    }

    @Test
    void testDraw() throws IOException, NoSuchFieldException, IllegalAccessException {
        when(mockCollectable.getSpritePath()).thenReturn("path/to/sprite");
        when(mockCollectable.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(5);
        when(mockPosition.getY()).thenReturn(10);

        GUI mockGUI = mock(GUI.class);

        var spriteCacheField = CollectableView.class.getDeclaredField("spriteCache");
        spriteCacheField.setAccessible(true);
        ((Map<String, Sprite>) spriteCacheField.get(collectableView)).put("path/to/sprite", mockSprite);

        collectableView.draw(mockCollectable, mockGUI);

        verify(mockSprite).draw(any(), eq(5), eq(10), anyLong());
    }
}
