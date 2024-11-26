package com.game.platform.model.elements.fixed.walls;

import java.io.IOException;

public class Floor extends Walls{

    public Floor(int x, int y) throws IOException {
        super(x, y);
    }

    public Floor(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
    }

    @Override
    public String getSpritePath() {
        return "src/main/resources/Sprites/Walls/floor.png";
    }
}
