package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.enemies.Monster;

import java.io.IOException;
import java.util.Random;

public class EnemyController extends GameController{
    private long lastMovement;

    public EnemyController(Arena arena){
        super(arena);
        this.lastMovement = 0;
    }
    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        if(time - lastMovement > 250){
            for(Enemy enemy : getModel().getEnemies()){
                Position newPosition = getPosition(enemy,enemy.getPosition());
                moveEnemy(enemy,newPosition);
            }
            lastMovement = time;
        }
    }

    private Position getPosition(Enemy enemy, Position current){
        Random random = new Random();
        int x = 0;
        if(enemy.getSideMovement() == "left"){
            x = -1;
        }else{
            x = 1;
        }
        return new Position(current.getX() + x, current.getY());
    }

    private void moveEnemy(Enemy enemy, Position newPosition){
        if(getModel().isEmpty(newPosition)){
            enemy.setPosition(newPosition);
            if(getModel().getPlayer().getPosition().collision(newPosition)){
                getModel().getPlayer().decreaseLives();
            }
        }else{
            enemy.changeSideMovement();
        }
    }
}
