package com.game.platform.model.elements.enemies;

import com.game.platform.model.elements.Element;

import java.io.IOException;

public class Monster extends Enemy {
    public Monster(int x, int y) {
        super(x, y);
        setSideMovementLeft();
    }

    public Monster(int x, int y, int width, int height) throws IOException {super(x, y, width, height);setSideMovementLeft();}

    @Override
    public String getSpritePath() {
        if(getSideMovement().equals("left"))
            return "src/main/resources/Sprites/Enemies/monsterLeft.png";
        else
            return "src/main/resources/Sprites/Enemies/monsterRight.png";
    }
}
