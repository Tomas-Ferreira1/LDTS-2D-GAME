package com.game.platform.model.elements.player;

public class FallingState implements PlayerState {

    private static final int GRAVITY = 1;  // Gravidade que afeta a queda

    @Override
    public void handle(Player player) {
        // Atualizar a posição do jogador enquanto ele está caindo
        player.getPosition().setY(player.getPosition().getY() + GRAVITY);

        // Se o jogador atinge o chão, muda para GroundState
        if (player.getPosition().getY() >= 0) {  // Verifique a colisão com o chão
            player.setState(new GroundState());
            player.getPosition().setY(0);  // Coloca o jogador no chão
        }
    }
}
