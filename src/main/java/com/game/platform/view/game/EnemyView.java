package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class EnemyView implements ElementView<Enemy> {

    private Sprite getEnemySprite(Enemy enemy) throws IOException {
        String spritePath = enemy.getSpritePath();
        return new Sprite(spritePath);
    }

    @Override
    public void draw(Enemy enemy, GUI gui) throws IOException {getEnemySprite(enemy).draw(gui.getTextGraphics(), enemy.getPosition().getX(), enemy.getPosition().getY());}
}



