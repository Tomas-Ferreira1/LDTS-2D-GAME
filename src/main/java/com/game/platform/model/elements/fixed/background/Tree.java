package com.game.platform.model.elements.fixed.background;

import java.io.IOException;

public class Tree extends Background{
    public Tree(int x, int y) throws IOException {
        super(x, y);
    }

    public Tree(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
    }

    @Override
    public String getSpritePath() {return "src/main/resources/Sprites/Background/tree.png";}
}
