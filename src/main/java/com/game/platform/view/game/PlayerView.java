package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.player.Player;

public class PlayerView implements ElementView<Player> {
    @Override
    public void draw(Player player, GUI gui) {
        gui.drawPlayer(player.getPosition());
    }
}


