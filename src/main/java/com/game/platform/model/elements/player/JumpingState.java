package com.game.platform.model.elements.player;

public class JumpingState implements PlayerState {

    private static final int JUMP_VELOCITY = -10;  // Velocidade inicial do salto
    private static final int GRAVITY = 1;  // Gravidade que afeta a queda

    @Override
    public void handle(Player player) {
        // Atualizar a posição do jogador enquanto ele está saltando
        player.getPosition().setY(player.getPosition().getY() + JUMP_VELOCITY);

        // Se o jogador atinge uma altura máxima ou colide com uma plataforma, muda para FallingState
        if (player.getPosition().getY() <= 0) {  // Verifique a altura máxima atingida
            player.setState(new FallingState());
        }
    }
}
