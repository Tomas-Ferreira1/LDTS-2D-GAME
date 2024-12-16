package com.game.platform.model.elements.enemies.fixed;

import java.io.IOException;

public class Trap extends Fixed{

    public Trap(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
    }

    @Override
    public String getSpritePath() {return "src/main/resources/Sprites/Walls/trap.png";}
}
