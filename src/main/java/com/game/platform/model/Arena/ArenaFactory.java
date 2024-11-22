package com.game.platform.model.Arena;

import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.enemies.Monster;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.fixed.Walls;

import java.util.List;

public abstract class ArenaFactory {

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract List<Walls> createWalls();

    protected abstract List<Coin> createCoins();

    protected abstract List<Enemy> createEnemies();

    protected abstract Player createPlayer();

    public Arena criarArena(){
        Arena arena = new Arena(getWidth(),getHeight());

        arena.setPlayer(createPlayer());
        arena.setEnemies(createEnemies());
        arena.setWalls(createWalls());
        arena.setCoins(createCoins());

        return arena;
    }
}
