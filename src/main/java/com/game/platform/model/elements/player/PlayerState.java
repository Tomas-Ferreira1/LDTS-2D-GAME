package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;

public interface PlayerState {
    void handle(Player player, Arena arena);  // Passa a Arena como parâmetro
}
