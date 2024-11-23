package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Element;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.fixed.Walls;
import com.game.platform.model.elements.player.Player;
import com.game.platform.view.View;

import java.io.IOException;
import java.util.List;

public class GameView extends View<Arena> {

    public GameView(Arena arena) {super(arena);}

    @Override
    protected void drawElements(GUI gui) throws IOException {
        drawElements(gui, getModel().getWalls(), new WallView());
        drawElements(gui, getModel().getEnemies(), new EnemyView());
        drawElement(gui, getModel().getPlayer(), new PlayerView());
        drawElements(gui, getModel().getCoins(), new CoinView());
        gui.drawText(new Position(0, 0), "COINS: " + getModel().getNumber_collected(), "#FFD700");
        gui.drawText(new Position(142, 0), "LIVES: " + getModel().getPlayer().getLives(), "#FFD700");
    }

    private <T extends Element> void drawElements(GUI gui, List<T> elements, ElementView<T> viewer) {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    private <T extends Element> void drawElement(GUI gui, T element, ElementView<T> viewer) {
        viewer.draw(element, gui);
    }
}



