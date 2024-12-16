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
    private final Sprite coinSprite;
    private final Sprite monsterSprite;
    private final Sprite flymonsterSprite;
    private final Sprite backSprite;
    private final Sprite picoSprite;

    public HelpMenuView(HelpMenu helpMenu) throws IOException {
        super (helpMenu);
        String shieldPath = "src/main/resources/Sprites/Shield/Shield.png";
        this.shieldSprite = new Sprite(Collections.singletonList(shieldPath));
        String coinPath = "src/main/resources/Sprites/Coin/coin.png";
        this.coinSprite = new Sprite(Collections.singletonList(coinPath));
        String monsterPath = "src/main/resources/Sprites/Enemies/monsterRight.png";
        this.monsterSprite = new Sprite(Collections.singletonList(monsterPath));
        String flymonsterPath = "src/main/resources/Sprites/Enemies/FlyMonsterRight.png";
        this.flymonsterSprite = new Sprite(Collections.singletonList(flymonsterPath));
        String backPath = "src/main/resources/Sprites/Menu/Back.png";
        this.backSprite = new Sprite(Collections.singletonList(backPath));
        String picoPath = "src/main/resources/Sprites/Walls/trap.png";
        this.picoSprite = new Sprite(Collections.singletonList(picoPath));
    }

    @Override
    public void drawElements(GUI gui) {

        shieldSprite.draw(gui.getTextGraphics(), 5, 5, System.currentTimeMillis());
        coinSprite.draw(gui.getTextGraphics(), 5, 12, System.currentTimeMillis());
        monsterSprite.draw(gui.getTextGraphics(), 5, 17, System.currentTimeMillis());
        flymonsterSprite.draw(gui.getTextGraphics(), 5, 23, System.currentTimeMillis());
        backSprite.draw(gui.getTextGraphics(), 10, 43, System.currentTimeMillis());
        picoSprite.draw(gui.getTextGraphics(), 5, 30, System.currentTimeMillis());

        gui.drawText(new Position(10, 6), "O shield serve para dar vida!", "#000000");
        gui.drawText(new Position(10, 13), "A coin é um coletável, deves coletar o máximo que conseguires!", "#000000");
        gui.drawText(new Position(11, 22), "Os monstros tiram vida, deves afastar-te deles!", "#000000");
        gui.drawText(new Position(10, 31), "As armadilhas matam-te de imediato, podem aparecer no chão ou no teto!", "#000000");
        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String[] lines = getModel().getEntry(i).split("\n");
            for (int lineIndex = 0; lineIndex < lines.length; lineIndex++) {
                String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF"; // Amarelo se selecionado, branco caso contrário
                gui.drawText(new Position(2, 44 + i * 7 + lineIndex), lines[lineIndex], color);
            }
        }
    }
}
