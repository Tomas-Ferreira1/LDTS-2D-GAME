package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Position;

public abstract class PlayerState {

    public abstract void handle(Player player, Arena arena);
}
