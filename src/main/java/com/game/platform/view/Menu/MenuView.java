package com.game.platform.view.Menu;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.elements.Position;
import com.game.platform.view.View;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;

public class MenuView extends View<Menu> {

    private final Sprite logoSprite;
    private final Sprite startSprite;
    private final Sprite exitSprite;
    private final Sprite intructionstSprite;

    public MenuView(Menu menu) throws IOException {
        super(menu);
        String logoPath = "src/main/resources/Sprites/Menu/logo.png";
        this.logoSprite = new Sprite(Collections.singletonList(logoPath));
        String startPath = "src/main/resources/Sprites/Player/player-jump-right.png";
        this.startSprite = new Sprite(Collections.singletonList(startPath));
        String exitPath = "src/main/resources/Sprites/Player/player-jump-right.png";
        this.exitSprite = new Sprite(Collections.singletonList(exitPath));
        String instructionPath = "src/main/resources/Sprites/Player/player-jump-right.png";
        this.intructionstSprite = new Sprite(Collections.singletonList(instructionPath));
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(75, 5), "Menu", "#FFFFFF");

        logoSprite.draw(gui.getTextGraphics(), 66, 5, System.currentTimeMillis());

        for (int i = 0; i < getModel().getNumberEntries(); i++)
            gui.drawText(new Position(75, 7 + i), getModel().getEntry(i), getModel().isSelected(i) ? "#FFD700" : "#FFFFFF");
    }
}