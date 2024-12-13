package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Element;
import com.game.platform.model.elements.Position;

import java.io.IOException;

public class Player extends Element {
    private int lives = 3;
    private PlayerState currentState;

    public Player(int x, int y) {
        super(x, y);
        this.currentState = new GroundState();  // O jogador começa no chão
    }

    public Player(int x, int y, int width, int height) throws IOException {
        super(x, y, width, height);
        this.currentState = new GroundState();  // O jogador começa no chão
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
        // Atualiza o estado do jogador com base no estado atual, passando a Arena
        this.currentState.handle(this, arena);
    }

    public boolean isJumping() {
        // Verifica se o jogador está saltando (seu comportamento de salto ainda pode ser controlado por outro fator)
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
}
