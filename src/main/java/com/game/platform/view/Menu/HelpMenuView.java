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
    private final Sprite flagSprite;
    private final Sprite portalSprite;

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
        String flagPath = "src/main/resources/Sprites/Flag/Flag.png";
        this.flagSprite= new Sprite(Collections.singletonList(flagPath));
        String portalPath = "src/main/resources/Sprites/Walls/portal.png";
        this.portalSprite = new Sprite(Collections.singletonList(portalPath));
    }

    @Override
    public void drawElements(GUI gui) {

        shieldSprite.draw(gui.getTextGraphics(), 100, 5, System.currentTimeMillis());
        coinSprite.draw(gui.getTextGraphics(), 100, 12, System.currentTimeMillis());
        monsterSprite.draw(gui.getTextGraphics(), 100, 17, System.currentTimeMillis());
        flymonsterSprite.draw(gui.getTextGraphics(), 100, 23, System.currentTimeMillis());
        backSprite.draw(gui.getTextGraphics(), 10, 43, System.currentTimeMillis());
        picoSprite.draw(gui.getTextGraphics(), 100, 30, System.currentTimeMillis());
        flagSprite.draw(gui.getTextGraphics(), 100, 35, System.currentTimeMillis());
        portalSprite.draw(gui.getTextGraphics(), 5, 25, System.currentTimeMillis());

        gui.drawText(new Position(105, 8), "O shield serve para dar vida!", "#000000");
        gui.drawText(new Position(105, 13), "A coin é um coletável, deves coletar o máximo que conseguires!", "#000000");
        gui.drawText(new Position(106, 22), "Os monstros tiram vida, deves afastar-te deles!", "#000000");
        gui.drawText(new Position(105, 31), "As armadilhas matam-te de imediato, podem aparecer no chão ou no teto!", "#000000");
        gui.drawText(new Position(106, 39), "A bandeira sinaliza o fim, coleta-a para venceres!", "#000000");
        gui.drawText(new Position(5, 10), "A movimentação é gerida através das setas no teclado", "#000000");
        gui.drawText(new Position(5, 12), "O objetivo do jogo é alcançar os portais até chegares à bandeira final", "#000000");
        gui.drawText(new Position(5, 14), "Para entares nos portais deves clicar na tecla 'espaço' do teclado", "#000000");
        gui.drawText(new Position(5, 16), "Quando um inimigo te atinge existe um tempo de cooldown até que possas perder vidas de novo", "#000000");
        gui.drawText(new Position(17, 30), "O portal é o que te permite avançar no mapa, alcança-os!", "#000000");
        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String[] lines = getModel().getEntry(i).split("\n");
            for (int lineIndex = 0; lineIndex < lines.length; lineIndex++) {
                String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF"; // Amarelo se selecionado, branco caso contrário
                gui.drawText(new Position(2, 44 + i * 7 + lineIndex), lines[lineIndex], color);
            }
        }
    }
}
