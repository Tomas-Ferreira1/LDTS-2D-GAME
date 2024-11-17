package com.game.platform.controller;

import com.game.platform.model.Arena;
import com.game.platform.model.Monster;
import com.game.platform.model.Player;
import com.game.platform.view.GameView;
import com.googlecode.lanterna.input.KeyStroke;

import java.io.IOException;

public class GameController {
    private GameView gameView;
    private Arena arena;

    public GameController(GameView gameView) {
        this.gameView = gameView;
        Player player = new Player(0,0);
        Monster monster = new Monster(10, 30);
        this.arena = new Arena(150,40,player, monster);
    }

    public void startGame() {
        gameView.render(this.arena);
        run();
    }

    public void run(){
        try {
            while(true) {
                gameView.render(this.arena);
                KeyStroke keyStroke = gameView.getInput();
                processKey(keyStroke);
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    private void processKey(KeyStroke keyStroke) {
        switch (keyStroke.getKeyType()){
            case ArrowUp -> arena.getPlayer().moveUp();
            case ArrowDown -> arena.getPlayer().moveDown();
            case ArrowLeft -> arena.getMap().moveLeft();
            case ArrowRight -> arena.getMap().moveRight(arena.getWidth());
        }
    }

    public void stopGame() {
        gameView.close();
    }
}
