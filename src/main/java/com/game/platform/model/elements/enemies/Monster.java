package com.game.platform.model.elements.enemies;

import com.game.platform.model.elements.Element;

public class Monster extends Enemy {
    public Monster(int x, int y) {
        super(x, y);
        setSideMovementLeft();
    }

    @Override
    public String getSpritePath() {
        return "src/main/resources/Sprites/Enemies/monster.png";
    }
}
