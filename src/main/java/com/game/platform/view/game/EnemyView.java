package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.fixed.Walls;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;

public class EnemyView implements ElementView<Enemy> {

    private Sprite EnemySprite;

    public EnemyView() throws IOException {
        this.EnemySprite = new Sprite("src/main/resources/Sprites/Enemies/monstro.png");
    }

    @Override
    public void draw(Enemy enemy, GUI gui) {EnemySprite.draw(gui.getTextGraphics(), enemy.getPosition().getX(), enemy.getPosition().getY());}
}



