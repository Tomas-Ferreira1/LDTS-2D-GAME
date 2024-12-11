package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.model.elements.player.GroundState;
import com.game.platform.model.elements.player.JumpingState;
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
        if (getModel().isEmpty(collisionBox)) {
            if (getModel().isEnemy(collisionBox)) {
                getModel().getPlayer().decreaseLives();
            }
            if (getModel().isCollectable(collisionBox)) {
                Iterator<Collectable> iterator = getModel().getCollectables().iterator();
                while (iterator.hasNext()) {
                    Collectable collectable = iterator.next();
                    if (collectable.getCollisionBox().collidesWith(collisionBox)) {
                        collectable.collect();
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
        Player player = getModel().getPlayer();

        // Verifica se o jogador está no chão, para que ele só possa pular se estiver no chão
        if (player.getCurrentState() instanceof GroundState) {
            // Muda o estado do jogador para JumpingState (Inicia o salto)
            player.setState(new JumpingState());
        }

        // Agora que o estado do jogador foi alterado, a física do salto será tratada no próximo update
    }

    private void movePlayerRight() {
        Position newPos = getModel().getPlayer().getPosition().goRight();
        CollisionBox newCollisionBox = new CollisionBox(newPos, getModel().getPlayer().getCollisionBox().getWidth(), getModel().getPlayer().getCollisionBox().getHeight());
        movePlayer(newCollisionBox);
    }

}
