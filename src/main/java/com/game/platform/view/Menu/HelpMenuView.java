package com.game.platform.view.Menu;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.HelpMenu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.model.elements.Position;
import com.game.platform.view.View;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;

public class HelpMenuView extends View<HelpMenu> {

    private final Sprite shieldSprite;

    public HelpMenuView(HelpMenu helpMenu) throws IOException {
        super (helpMenu);
        String shieldPath = "src/main/resources/Sprites/Shield/Shield.png";
        this.shieldSprite = new Sprite(Collections.singletonList(shieldPath));
    }

    @Override
    public void drawElements(GUI gui) {

        shieldSprite.draw(gui.getTextGraphics(), 12, 27, System.currentTimeMillis());

        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String[] lines = getModel().getEntry(i).split("\n");
            for (int lineIndex = 0; lineIndex < lines.length; lineIndex++) {
                String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF"; // Amarelo se selecionado, branco caso contrário
                gui.drawText(new Position(5, 27 + i * 7 + lineIndex), lines[lineIndex], color);
            }
        }
    }
}
