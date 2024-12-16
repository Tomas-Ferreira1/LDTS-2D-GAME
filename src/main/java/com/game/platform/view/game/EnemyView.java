package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class EnemyView implements ElementView<Enemy> {

    private final Map<String, Sprite> spriteCache = new HashMap<>();

    private Sprite getEnemySprite(Enemy enemy) throws IOException {
        String spritePath = enemy.getSpritePath();
        if (!spriteCache.containsKey(spritePath)) {
            spriteCache.put(spritePath, new Sprite(Collections.singletonList(spritePath)));
        }
        return spriteCache.get(spritePath);
    }

    @Override
    public void draw(Enemy enemy, GUI gui) throws IOException {

        long frameCount = System.currentTimeMillis();
        getEnemySprite(enemy).draw(gui.getTextGraphics(), enemy.getPosition().getX(), enemy.getPosition().getY(), frameCount);
    }
}