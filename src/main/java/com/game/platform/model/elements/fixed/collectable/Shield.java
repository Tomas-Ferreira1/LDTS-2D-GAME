package com.game.platform.model.elements.fixed.collectable;

import java.io.IOException;

public class Shield extends Collectable{

    public Shield(int x, int y, int width, int height) throws IOException {super(x, y, width, height);}

    @Override
    public String getSpritePath() {return "src/main/resources/Sprites/Shield/Shield.png";}
}
