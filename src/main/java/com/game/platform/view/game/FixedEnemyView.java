package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.enemies.fixed.Fixed;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class FixedEnemyView implements ElementView<Fixed>{

    private final Map<String, Sprite> spriteCache = new HashMap<>();

    private Sprite getEnemySprite(Fixed enemyFixed) throws IOException {
        String spritePath = enemyFixed.getSpritePath();
        if (!spriteCache.containsKey(spritePath)) {
            spriteCache.put(spritePath, new Sprite(Collections.singletonList(spritePath)));
        }
        return spriteCache.get(spritePath);
    }

    @Override
    public void draw(Fixed enemyFixed, GUI gui) throws IOException {
        long frameCount = System.currentTimeMillis();
        getEnemySprite(enemyFixed).draw(gui.getTextGraphics(), enemyFixed.getPosition().getX(), enemyFixed.getPosition().getY(), frameCount);
    }
}
