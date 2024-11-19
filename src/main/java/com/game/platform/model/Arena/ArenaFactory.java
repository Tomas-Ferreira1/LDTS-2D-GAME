package com.game.platform.model.Arena;

import com.game.platform.model.elements.enemies.Monster;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.fixed.Walls;

import java.util.List;

public abstract class ArenaFactory {

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract List<Walls> createWalls();

    protected abstract List<Monster> createMonsters();

    protected abstract Player createPlayer();

    public Arena criarArena(){
        Arena arena = new Arena(getWidth(),getHeight());

        arena.setPlayer(createPlayer());
        arena.setMonsters(createMonsters());
        arena.setWalls(createWalls());

        return arena;
    }
}
