package com.game.platform.model.Arena;

import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.enemies.Monster;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.fixed.Walls;

import java.io.IOException;
import java.util.List;

public abstract class ArenaFactory {

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract List<Walls> createWalls() throws IOException;

    protected abstract List<Coin> createCoins() throws IOException;

    protected abstract List<Enemy> createEnemies();

    protected abstract Player createPlayer() throws IOException;

    public Arena criarArena() throws IOException {
        Arena arena = new Arena(getWidth(),getHeight());

        arena.setPlayer(createPlayer());
        arena.setEnemies(createEnemies());
        arena.setWalls(createWalls());
        arena.setCoins(createCoins());

        return arena;
    }
}
