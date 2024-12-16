package com.game.platform.view.Menu;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.model.elements.Position;
import com.game.platform.view.View;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;

public class WinMenuVIew extends View<WinMenu> {

    private final Sprite startSprite;
    private final Sprite exitSprite;
    private final Sprite winSprite;
    private final Sprite playerwinSprite;

    public WinMenuVIew(WinMenu winMenu) throws IOException {
        super(winMenu);
        String startPath = "src/main/resources/Sprites/Menu/start.png";
        this.startSprite = new Sprite(Collections.singletonList(startPath));
        String exitPath = "src/main/resources/Sprites/Menu/exit.png";
        this.exitSprite = new Sprite(Collections.singletonList(exitPath));
        String winPath = "src/main/resources/Sprites/Menu/youwin.png";
        this.winSprite = new Sprite(Collections.singletonList(winPath));
        String playerwinPath = "src/main/resources/Sprites/Menu/player-win.png";
        this.playerwinSprite = new Sprite(Collections.singletonList(playerwinPath));
    }

    @Override
    public void drawElements(GUI gui) {
        winSprite.draw(gui.getTextGraphics(), 120, 10, System.currentTimeMillis());

        startSprite.draw(gui.getTextGraphics(), 12, 20, System.currentTimeMillis());

        exitSprite.draw(gui.getTextGraphics(), 12, 27, System.currentTimeMillis());

        playerwinSprite.draw(gui.getTextGraphics(), 70, 15, System.currentTimeMillis());

        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String[] lines = getModel().getEntry(i).split("\n");
            for (int lineIndex = 0; lineIndex < lines.length; lineIndex++) {
                String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF"; // Amarelo se selecionado, branco caso contrário
                gui.drawText(new Position(5, 20 + i * 7 + lineIndex), lines[lineIndex], color);
            }
        }
    }
}
