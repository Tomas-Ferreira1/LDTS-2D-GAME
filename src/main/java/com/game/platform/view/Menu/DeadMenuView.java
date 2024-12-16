package com.game.platform.view.Menu;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.DeadMenu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.model.elements.Position;
import com.game.platform.view.View;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;

public class DeadMenuView extends View<DeadMenu> {

    private final Sprite startSprite;
    private final Sprite exitSprite;
    private final Sprite winSprite;
    private final Sprite playerdeadSprite;

    public DeadMenuView(DeadMenu deadMenu) throws IOException {
        super(deadMenu);
        String startPath = "src/main/resources/Sprites/Menu/start.png";
        this.startSprite = new Sprite(Collections.singletonList(startPath));
        String exitPath = "src/main/resources/Sprites/Menu/exit.png";
        this.exitSprite = new Sprite(Collections.singletonList(exitPath));
        String winPath = "src/main/resources/Sprites/Menu/dead.png";
        this.winSprite = new Sprite(Collections.singletonList(winPath));
        String playerdeadPath = "src/main/resources/Sprites/Menu/player-dead.png";
        this.playerdeadSprite = new Sprite(Collections.singletonList(playerdeadPath));
    }

    @Override
    public void drawElements(GUI gui) {
        winSprite.draw(gui.getTextGraphics(), 80, 5, System.currentTimeMillis());

        startSprite.draw(gui.getTextGraphics(), 12, 27, System.currentTimeMillis());

        exitSprite.draw(gui.getTextGraphics(), 12, 34, System.currentTimeMillis());

        playerdeadSprite.draw(gui.getTextGraphics(), 50, 10, System.currentTimeMillis());

        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String[] lines = getModel().getEntry(i).split("\n");
            for (int lineIndex = 0; lineIndex < lines.length; lineIndex++) {
                String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF"; // Amarelo se selecionado, branco caso contrário
                gui.drawText(new Position(5, 27 + i * 7 + lineIndex), lines[lineIndex], color);
            }
        }
    }
}
