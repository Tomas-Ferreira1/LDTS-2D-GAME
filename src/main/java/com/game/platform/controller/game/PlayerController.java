package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.player.Player;

import java.io.IOException;
import java.util.Iterator;

public class PlayerController extends GameController{

    public PlayerController(Arena arena) {super(arena);}

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        if (action == GUI.Action.UP) movePlayerUp();
        if (action == GUI.Action.RIGHT) movePlayerRight();
        if (action == GUI.Action.DOWN) movePlayerDown();
        if (action == GUI.Action.LEFT) movePLayerLeft();
    }

    private void movePlayer(Position position) {
        if (getModel().isEmpty(position)) {
            if(getModel().isMonster(position)){
                getModel().getPlayer().decreaseLives();
            }
            if (getModel().isCoin(position)) {
                Iterator<Coin> iterator = getModel().getCoins().iterator();
                while (iterator.hasNext()) {
                    Coin coin = iterator.next();
                    if (coin.getPosition().collision(position)) {
                        coin.collect();
                        getModel().plus_number_collected();
                        iterator.remove();
                    }
                }
            }
            getModel().getPlayer().setPosition(position);
        }
    }

    private void movePLayerLeft() { movePlayer(getModel().getPlayer().getPosition().goLeft());}

    private void movePlayerDown() { movePlayer(getModel().getPlayer().getPosition().goDown());}

    private void movePlayerUp() { movePlayer(getModel().getPlayer().getPosition().goUp());}

    private void movePlayerRight() { movePlayer(getModel().getPlayer().getPosition().goRight());}
}
