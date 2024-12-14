package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Element;
import com.game.platform.model.elements.Position;

import java.io.IOException;

public class Player extends Element {
    private int lives = 3;
    private PlayerState currentState;

    // Gravidade e velocidade máxima como constantes
    public static final double GRAVITY = 0.03; // Gravidade
    public static final double MAX_FALL_SPEED = 1.5; // Velocidade máxima de queda

    private double velocityY = 0; // Velocidade vertical

    public double getVelocityY() {
        return velocityY;
    }

    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }


    public Player(int x, int y) {
        super(x, y);
        this.currentState = new GroundState();
    }

    public Player(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
        this.currentState = new GroundState();
    }

    public void decreaseLives() {
        this.lives--;
    }

    public void increaseLives() {
        this.lives++;
    }

    public int getLives() {
        return this.lives;
    }

    public void setState(PlayerState state) {
        this.currentState = state;
    }

    public void update(Arena arena) {
        this.currentState.handle(this, arena);
    }

    public boolean isJumping() {
        return this.currentState instanceof JumpingState;
    }

    public PlayerState getCurrentState() {
        return currentState;
    }

    public void move(Position newPosition, Arena arena) {
        CollisionBox newCollisionBox = new CollisionBox(
                newPosition,
                this.getCollisionBox().getWidth(),
                this.getCollisionBox().getHeight()
        );

        if (arena.isEmpty(newCollisionBox)) {
            if (arena.isEnemy(newCollisionBox)) {
                decreaseLives();
            }
            if (arena.isCollectable(newCollisionBox)) {
                arena.collect(newCollisionBox);
            }
            this.setPosition(newPosition);
        }
    }

    public void startRunning(boolean movingRight) {
        if (currentState instanceof RunningState runningState) {
            // Atualiza a direção e mantém a aceleração
            runningState.setKeyPressed(true);
            runningState.setDirection(movingRight);
        } else {
            // Define um novo estado de corrida com aceleração e atrito mais suaves
            this.setState(new RunningState(movingRight, 0.3, 3.0, 0.3, 0.2));
        }
    }


    public void stopRunning() {
        // Se o jogador está em RunningState, ativa o atrito
        if (currentState instanceof RunningState) {
            ((RunningState) currentState).setKeyPressed(false);
        }
    }

    public String getAnimation() {
        if (currentState instanceof JumpingState) {
            return "jumping"; // Animação de pulo
        } else if (currentState instanceof FallingState) {
            return "falling"; // Animação de queda
        } else if (currentState instanceof RunningState) {
            return "running"; // Animação de corrida
        } else {
            return "idle"; // Animação de ocioso
        }
    }




}
