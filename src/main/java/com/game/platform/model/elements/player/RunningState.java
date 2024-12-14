package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;

public class RunningState extends PlayerState {
    public static final double MIN_VELOCITY = 0.1;

    public RunningState(Player player) {
        super(player);
    }

    @Override
    public Vector updateVelocity(Vector velocity) {
        Vector newVelocity = new Vector(
                velocity.x() * getPlayer().getArena().getFriction(),
                velocity.y()
        );
        return limitVelocity(applyCollisions(newVelocity, getPlayer().getArena()));
    }

    @Override
    public Vector jump() {
        Vector newVelocity = new Vector(
                getPlayer().getVelocity().x(),
                getPlayer().getVelocity().y() - getPlayer().getAccelarationY()
        );
        return updateVelocity(newVelocity);
    }

    @Override
    public PlayerState getNextState() {
        if (!getPlayer().isOnGround())
            return getNextOnAirState();
        if (Math.abs(getPlayer().getVelocity().x()) < RunningState.MIN_VELOCITY)
            return new GroundState(getPlayer());
        return this;
    }


    /*
    private double velocityX; // Velocidade atual no eixo X
    private final double maxVelocityX; // Velocidade máxima no eixo X
    private final double accelerationX; // Aceleração horizontal
    private final double friction; // Atrito ao parar
    private boolean movingRight; // Indica a direção atual do movimento
    private boolean keyPressed; // Indica se a tecla está pressionada



    public RunningState(boolean movingRight, double initialVelocityX, double maxVelocityX, double accelerationX, double friction) {
        this.movingRight = movingRight;
        this.velocityX = initialVelocityX;
        this.maxVelocityX = maxVelocityX;
        this.accelerationX = accelerationX;
        this.friction = friction;
        this.keyPressed = true; // Inicialmente, a tecla está pressionada
    }

    public void setKeyPressed(boolean keyPressed) {
        this.keyPressed = keyPressed;
    }

    public void setDirection(boolean movingRight) {
        this.movingRight = movingRight;
    }

    @Override
    public void handle(Player player, Arena arena) {
        if (keyPressed) {
            // Aceleração enquanto a tecla está pressionada
            if (velocityX < maxVelocityX) {
                velocityX += accelerationX;
            }
        } else {
            // Atrito ao parar
            if (velocityX > 0) {
                velocityX -= friction;
                if (velocityX < 0) velocityX = 0; // Impede valores negativos
            } else {
                velocityX = 0; // Para completamente
                player.setState(new GroundState()); // Retorna ao estado de chão
                return;
            }
        }

        // Calcula a nova posição no eixo X
        Position currentPos = player.getPosition();
        Position newPos = currentPos.goRight(movingRight ? (int) velocityX : (int) -velocityX);

        // Move o jogador, considerando colisões
        player.move(newPos, arena);
    }*/
}
