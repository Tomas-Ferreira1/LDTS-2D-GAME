package com.game.platform.controller;

import com.game.platform.view.GameView;

public class GameController {
    private GameView gameView;

    public GameController(GameView gameView) {
        this.gameView = gameView;
    }

    public void startGame() {
        gameView.render();
        // Lógica do jogo pode ser adicionada aqui
        gameView.render();
    }

    public void stopGame() {
        gameView.close();
    }
}
