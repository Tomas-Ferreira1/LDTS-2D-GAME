package com.game.platform.model.elements.enemies;

import java.io.IOException;

public class FlyMonster extends Enemy{

    public FlyMonster(int x, int y, int width, int height) throws IOException {super(x, y, width, height);setSideMovementLeft();}

    @Override
    public String getSpritePath() {return "src/main/resources/Sprites/Enemies/FlyMonster.png";}
}
