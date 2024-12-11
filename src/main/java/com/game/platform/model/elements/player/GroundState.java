package com.game.platform.model.elements.player;

public class GroundState implements PlayerState {

    @Override
    public void handle(Player player) {
        if (player.isJumping()) {
            player.setState(new JumpingState());
        }
        // Pode adicionar lógica adicional para movimentação ou colisões enquanto no chão.
    }
}
