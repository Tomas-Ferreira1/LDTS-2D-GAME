package com.game.platform.model.elements.enemies.fixed;

import java.io.IOException;

public class ReverseTrap extends Fixed{
    public ReverseTrap(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
    }

    @Override
    public String getSpritePath() {return "src/main/resources/Sprites/Walls/trap2.png";}
}
