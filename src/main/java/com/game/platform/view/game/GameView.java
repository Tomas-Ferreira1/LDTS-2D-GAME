package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Element;
import com.game.platform.model.elements.Position;
import com.game.platform.view.View;

import java.io.IOException;
import java.util.List;

public class GameView extends View<Arena> {

    public GameView(Arena arena) {super(arena);}

    @Override
    protected void drawElements(GUI gui) throws IOException {
        drawElements(gui, getModel().getBackgrounds(), new BackgroundView());
        drawElements(gui, getModel().getWalls(), new WallsView());
        drawElements(gui, getModel().getFixedEnemies(), new FixedEnemyView());
        drawElements(gui, getModel().getEnemies(), new EnemyView());
        drawElement(gui, getModel().getPlayer(), new PlayerView());
        drawElements(gui, getModel().getCollectables(), new CollectableView());
        gui.drawText(new Position(33, 2), "COINS: " + getModel().getNumber_collected(), "#000000");
        gui.drawText(new Position(142, 2), "LIVES: " + getModel().getPlayer().getLives(), "#000000");
        if(getModel().getPlayer().isCooldownActive()){
            gui.drawText(new Position(88, 2), "COOLDOWN", "#000000");
        }
    }

    private <T extends Element> void drawElements(GUI gui, List<T> elements, ElementView<T> viewer) throws IOException {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    private <T extends Element> void drawElement(GUI gui, T element, ElementView<T> viewer) throws IOException {
        viewer.draw(element, gui);
    }
}



