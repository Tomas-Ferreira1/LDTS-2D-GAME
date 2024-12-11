package com.game.platform.model.elements.player;

import com.game.platform.model.elements.Element;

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

    public void decreaseLives(){
        this.lives--;
    }

    public void increaseLives(){
        this.lives++;
    }

    public int getLives(){
        return this.lives;
    }

    public void setState(PlayerState state) {
        this.currentState = state;
    }

    public void update() {
        // Atualiza o estado do jogador com base no estado atual
        this.currentState.handle(this);
    }

    public boolean isJumping() {
        // Verifica se o jogador está saltando (seu comportamento de salto ainda pode ser controlado por outro fator)
        return this.currentState instanceof JumpingState;
    }

    public PlayerState getCurrentState() {
        return currentState;
    }
}
