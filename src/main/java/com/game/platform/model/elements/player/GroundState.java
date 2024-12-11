package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;

public class GroundState implements PlayerState {

    @Override
    public void handle(Player player, Arena arena) {
        if (player.isJumping()) {
            player.setState(new JumpingState());
        }
        // Pode adicionar lógica adicional para movimentação ou colisões enquanto no chão.
    }
}
