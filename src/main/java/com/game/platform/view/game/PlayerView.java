package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.player.Player;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;

public class PlayerView implements ElementView<Player> {
    private Sprite playerSprite;

    public PlayerView(String spriteFilePath) throws IOException {
        this.playerSprite = new Sprite(spriteFilePath);
    }

    @Override
    public void draw(Player player, GUI gui) {gui.drawPlayer(player.getPosition());}
}


