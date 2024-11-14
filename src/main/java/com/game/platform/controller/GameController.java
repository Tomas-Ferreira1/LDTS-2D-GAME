package com.game.platform.controller;

import com.game.platform.model.Arena;
import com.game.platform.model.Player;
import com.game.platform.view.GameView;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class GameController {
    private GameView gameView;
    private Arena arena;

    public GameController(GameView gameView) {
        this.gameView = gameView;

        Player player = new Player(0,30);
        this.arena = new Arena(150,40,player);
    }

    public void startGame() {
        gameView.render(this.arena);
        run();
    }

    public void run(){
        while(true) {
            gameView.render(this.arena);
            KeyStroke keyStroke;
        }
    }

    public void stopGame() {
        gameView.close();
    }
}
