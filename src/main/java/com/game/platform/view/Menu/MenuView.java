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
    private final Sprite menuSprite;
    private final Sprite startSprite;
    private final Sprite exitSprite;
    private final Sprite intructionstSprite;
    private final Sprite bonecosprite;

    public MenuView(Menu menu) throws IOException {
        super(menu);
        String logoPath = "src/main/resources/Sprites/Menu/logo.png";
        this.logoSprite = new Sprite(Collections.singletonList(logoPath));
        String startPath = "src/main/resources/Sprites/Menu/start.png";
        this.startSprite = new Sprite(Collections.singletonList(startPath));
        String exitPath = "src/main/resources/Sprites/Menu/exit.png";
        this.exitSprite = new Sprite(Collections.singletonList(exitPath));
        String instructionPath = "src/main/resources/Sprites/Menu/help.png";
        this.intructionstSprite = new Sprite(Collections.singletonList(instructionPath));
        String menuPath = "src/main/resources/Sprites/Menu/menu.png";
        this.menuSprite = new Sprite(Collections.singletonList(menuPath));
        String bonecoPath = "src/main/resources/Sprites/Menu/boneco.png";
        this.bonecosprite = new Sprite(Collections.singletonList(bonecoPath));
    }

    @Override
    public void drawElements(GUI gui) {

        menuSprite.draw(gui.getTextGraphics(), 20, 6, System.currentTimeMillis());

        logoSprite.draw(gui.getTextGraphics(), 120, 4, System.currentTimeMillis());

        startSprite.draw(gui.getTextGraphics(), 20, 20, System.currentTimeMillis());

        intructionstSprite.draw(gui.getTextGraphics(), 20, 27, System.currentTimeMillis());

        exitSprite.draw(gui.getTextGraphics(), 20, 34, System.currentTimeMillis());

        bonecosprite.draw(gui.getTextGraphics(), 80, 12, System.currentTimeMillis());

        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String[] lines = getModel().getEntry(i).split("\n");
            for (int lineIndex = 0; lineIndex < lines.length; lineIndex++) {
                String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF";
                gui.drawText(new Position(5, 20 + i * 7 + lineIndex), lines[lineIndex], color);
            }
        }
    }
}