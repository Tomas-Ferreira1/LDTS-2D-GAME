package com.game.platform.model.elements.fixed.collectable;

import java.io.IOException;

public class Flag extends Collectable{

    public Flag(int x, int y, int width, int height) throws IOException {super(x, y, width, height);}

    @Override
    public String getSpritePath() {
        return "src/main/resources/Sprites/Flag/Flag.png";
    }
}
