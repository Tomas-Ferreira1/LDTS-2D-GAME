package com.game.platform.model.elements.fixed.background;

import java.io.IOException;

public class Cloud extends Background{
    public Cloud(int x, int y) throws IOException {
        super(x, y);
    }

    public Cloud(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
    }

    @Override
    public String getSpritePath() {return "src/main/resources/Sprites/Background/cloud.png";}
}
