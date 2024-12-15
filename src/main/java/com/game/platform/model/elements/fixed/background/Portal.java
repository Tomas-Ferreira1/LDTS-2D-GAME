package com.game.platform.model.elements.fixed.background;

import java.io.IOException;

public class Portal extends Background{
    public Portal(int x, int y) throws IOException {
        super(x, y);
    }

    public Portal(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
    }

    @Override
    public String getSpritePath() {
        return "src/main/resources/Sprites/Walls/portal.png";
    }
}
