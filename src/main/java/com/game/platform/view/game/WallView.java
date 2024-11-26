package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.walls.Walls;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;

public class WallView implements ElementView<Walls> {

    private Sprite WallSprite;

    public WallView() throws IOException {
        this.WallSprite = new Sprite("src/main/resources/Sprites/Walls/terra.png");
    }

    @Override
    public void draw(Walls wall, GUI gui) {WallSprite.draw(gui.getTextGraphics(), wall.getPosition().getX(), wall.getPosition().getY());}}

