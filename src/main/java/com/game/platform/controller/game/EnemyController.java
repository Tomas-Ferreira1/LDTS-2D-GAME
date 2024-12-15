package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.enemies.Enemy;

import java.io.IOException;

public class EnemyController extends GameController {
    private long lastMovement;

    public EnemyController(Arena arena) {
        super(arena);
        this.lastMovement = 0;
    }

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        if (time - lastMovement > 250) {
            for (Enemy enemy : getModel().getEnemies()) {
                moveEnemy(enemy);
            }
            lastMovement = time;
        }
    }

    void moveEnemy(Enemy enemy) {
        Position newPosition = getNextPosition(enemy);
        CollisionBox newCollisionBox = new CollisionBox(newPosition, enemy.getCollisionBox().getWidth(), enemy.getCollisionBox().getHeight());

        if (getModel().isEmpty(newCollisionBox)) {
            enemy.setPosition(newPosition);

            if (getModel().getPlayer().getCollisionBox().collidesWith(newCollisionBox)) {
                getModel().getPlayer().decreaseLives();
                enemy.changeSideMovement();
            }
        } else {
            enemy.changeSideMovement();
        }
    }

    private Position getNextPosition(Enemy enemy) {
        int x = enemy.getSideMovement().equals("left") ? -2 : 2;
        return new Position(enemy.getPosition().getX() + x, enemy.getPosition().getY());
    }
}