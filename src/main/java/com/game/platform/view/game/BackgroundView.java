package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.background.Background;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class BackgroundView implements ElementView<Background> {

    private final Map<String, Sprite> spriteCache = new HashMap<>();

    private Sprite getBackgroundSprite(Background background) throws IOException {
        String spritePath = background.getSpritePath();
        if (!spriteCache.containsKey(spritePath)) {
            spriteCache.put(spritePath, new Sprite(Collections.singletonList(spritePath)));
        }
        return spriteCache.get(spritePath);
    }

    @Override
    public void draw(Background background, GUI gui) throws IOException {

        long frameCount = System.currentTimeMillis();
        getBackgroundSprite(background).draw(gui.getTextGraphics(), background.getPosition().getX(), background.getPosition().getY(), frameCount);
    }
}
