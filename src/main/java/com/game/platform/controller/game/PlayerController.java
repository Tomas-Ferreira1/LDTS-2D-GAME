package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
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
        if (action == GUI.Action.LEFT) movePlayerLeft();
    }

    private void movePlayer(CollisionBox collisionBox) {
        if (getModel().isEmpty(collisionBox.getPosition())) {
            if (getModel().isEnemy(collisionBox.getPosition())) {
                getModel().getPlayer().decreaseLives();
            }
            if (getModel().isCoin(collisionBox)) {
                Iterator<Coin> iterator = getModel().getCoins().iterator();
                while (iterator.hasNext()) {
                    Coin coin = iterator.next();
                    if (coin.getCollisionBox().collidesWith(collisionBox)) {
                        coin.collect();
                        getModel().plus_number_collected();
                        iterator.remove();
                    }
                }
            }
            getModel().getPlayer().setPosition(collisionBox.getPosition());
        }
    }

    private void movePlayerLeft() {
        Position newPos = getModel().getPlayer().getPosition().goLeft();
        CollisionBox newCollisionBox = new CollisionBox(newPos, getModel().getPlayer().getCollisionBox().getWidth(), getModel().getPlayer().getCollisionBox().getHeight());
        movePlayer(newCollisionBox);
    }

    private void movePlayerDown() {
        Position newPos = getModel().getPlayer().getPosition().goDown();
        CollisionBox newCollisionBox = new CollisionBox(newPos, getModel().getPlayer().getCollisionBox().getWidth(), getModel().getPlayer().getCollisionBox().getHeight());
        movePlayer(newCollisionBox);
    }

    private void movePlayerUp() {
        Position newPos = getModel().getPlayer().getPosition().goUp();
        CollisionBox newCollisionBox = new CollisionBox(newPos, getModel().getPlayer().getCollisionBox().getWidth(), getModel().getPlayer().getCollisionBox().getHeight());
        movePlayer(newCollisionBox);
    }

    private void movePlayerRight() {
        Position newPos = getModel().getPlayer().getPosition().goRight();
        CollisionBox newCollisionBox = new CollisionBox(newPos, getModel().getPlayer().getCollisionBox().getWidth(), getModel().getPlayer().getCollisionBox().getHeight());
        movePlayer(newCollisionBox);
    }

}
