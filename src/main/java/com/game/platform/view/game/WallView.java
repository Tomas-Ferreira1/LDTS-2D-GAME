package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.Walls;

public class WallView implements ElementView<Walls> {
    @Override
    public void draw(Walls wall, GUI gui) {
        gui.drawWall(wall.getPosition());
    }
}
