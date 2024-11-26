package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.fixed.Fixed;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;

public class FixedView implements ElementView<Fixed> {

    private Sprite getFixedSprite(Fixed fixed) throws IOException {
        String spritePath = fixed.getSpritePath();
        return new Sprite(spritePath);
    }

    @Override
    public void draw(Fixed fixed, GUI gui) throws IOException {
        getFixedSprite(fixed).draw(gui.getTextGraphics(), fixed.getPosition().getX(), fixed.getPosition().getY());
    }
}
