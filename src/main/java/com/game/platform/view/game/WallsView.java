package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.walls.Walls;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class WallsView implements ElementView<Walls> {

    private final Map<String, Sprite> spriteCache = new HashMap<>();

    private Sprite getWallsSprite(Walls wall) throws IOException {
        String spritePath = wall.getSpritePath();
        if (!spriteCache.containsKey(spritePath)) {
            spriteCache.put(spritePath, new Sprite(Collections.singletonList(spritePath)));
        }
        return spriteCache.get(spritePath);
    }

    @Override
    public void draw(Walls wall, GUI gui) throws IOException {

        long frameCount = System.currentTimeMillis();
        getWallsSprite(wall).draw(gui.getTextGraphics(), wall.getPosition().getX(), wall.getPosition().getY(), frameCount);
    }
}