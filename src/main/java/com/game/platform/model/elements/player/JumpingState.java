package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Vector;

public class JumpingState extends PlayerState {

    private static final int JUMP_VELOCITY = -5;  // Velocidade inicial do salto (quanto mais negativo, mais alto o salto)
    private static final double GRAVITY = 0.8;  // Gravidade que afeta a queda

    private double velocityY = JUMP_VELOCITY;  // A velocidade inicial do salto
    private boolean isAscending = true;     // Indicador se o jogador está subindo ou descendo

    public JumpingState(Player player) {
        super(player);
    }

    @Override
    public Vector updateVelocity(Vector velocity) {
        Vector newVelocity = new Vector(
                velocity.x() * getPlayer().getArena().getFriction(),
                velocity.y() + getPlayer().getArena().getGravity()
        );
        return limitVelocity(applyCollisions(newVelocity, getPlayer().getArena()));
    }

    @Override
    public Vector jump() {
        return updateVelocity(getPlayer().getVelocity());
    }

    @Override
    public PlayerState getNextState() {
        if (getPlayer().getVelocity().y() >= 0)
            return new FallingState(getPlayer());
        return this;
    }

    /*@Override
    public void handle(Player player, Arena arena) {
        // Verificar se o jogador ainda está subindo
        if (isAscending) {
            player.getPosition().setY((int) (player.getPosition().getY() + velocityY));

            // Quando a velocidade de subida for zero ou positiva, o jogador começa a descer (se atingiu altura máxima)
            if (velocityY >= 0) {
                isAscending = false;  // O jogador começa a descer
                player.setState(new FallingState());
            } else {
                velocityY = velocityY + GRAVITY;  // Aceleração devido à gravidade, a velocidade de subida diminui
            }
        }
    }*/
}
