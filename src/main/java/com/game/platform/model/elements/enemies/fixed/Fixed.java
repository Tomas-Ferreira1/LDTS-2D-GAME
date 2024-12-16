package com.game.platform.model.elements.enemies.fixed;

import com.game.platform.model.elements.enemies.Enemy;

import java.io.IOException;

public abstract class Fixed extends Enemy {

    public Fixed(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
    }

    public abstract String getSpritePath();
}
