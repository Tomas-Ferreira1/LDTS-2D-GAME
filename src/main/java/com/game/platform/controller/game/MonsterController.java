package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.enemies.Monster;

import java.io.IOException;
import java.util.Random;

public class MonsterController extends GameController{
    private long lastMovement;
    private String sideMovement = "left";

    public  MonsterController(Arena arena){
        super(arena);

        this.lastMovement = 0;
    }

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        if(time - lastMovement > 100){
            for(Monster monster : getModel().getMonsters()){
                Position newPosition = getPosition(monster.getPosition());
                moveMonster(monster,newPosition);
            }
            lastMovement = time;
        }
    }

    private Position getPosition(Position current){
        Random random = new Random();
        int x = 0;
        if(this.sideMovement == "left"){
            x = -1;
        }else{
            x = 1;
        }
        return new Position(current.getX() + x, current.getY());
    }

    private void moveMonster(Monster monster, Position newPosition){
        if(getModel().isEmpty(newPosition)){
            if(getModel().getPlayer().getPosition().equals(newPosition)){
                System.out.println("Player dead");
            }else{
                monster.setPosition(newPosition);
            }
        }else{
            if(this.sideMovement == "left"){
                setSide("right");
            }else{
                setSide("left");
            }
        }
    }

    private void setSide(String newside){
        this.sideMovement = newside;
    }

}
