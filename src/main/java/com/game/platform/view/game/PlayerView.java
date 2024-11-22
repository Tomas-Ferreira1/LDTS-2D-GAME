package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.player.Player;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;

public class PlayerView implements ElementView<Player> {
    private Sprite playerSprite;

    public PlayerView() throws IOException {
        this.playerSprite = new Sprite("src/main/resources/Sprites/Player/player.png");
    }

    @Override
    public void draw(Player player, GUI gui) {
        playerSprite.draw(gui.getTextGraphics(), player.getPosition().getX(), player.getPosition().getY());
        /*gui.drawPlayer(player.getPosition());*/
    }
}


