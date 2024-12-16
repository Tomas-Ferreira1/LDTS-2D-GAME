package com.game.platform.model.Arena;

import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.enemies.fixed.Fixed;
import com.game.platform.model.elements.fixed.background.Background;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.fixed.walls.Walls;

import java.io.IOException;
import java.util.List;

public abstract class ArenaFactory {

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract List<Walls> createWalls() throws IOException;

    protected abstract List<Collectable> createCollectables() throws IOException;

    protected abstract List<Background> createBackgrounds() throws IOException;

    protected abstract List<Enemy> createEnemies() throws IOException;

    protected abstract Player createPlayer(Arena arena) throws IOException;

    protected abstract List<Fixed> createEnemiesFixed() throws IOException;

    public Arena criarArena() throws IOException {
        Arena arena = new Arena(getWidth(),getHeight());

        /*arena.setPlayer(createPlayer());*/
        arena.setEnemies(createEnemies());
        arena.setWalls(createWalls());
        arena.setCollectables(createCollectables());
        arena.setBackgrounds(createBackgrounds());
        arena.setFixedEnemies(createEnemiesFixed());

        Player player = createPlayer(arena);
        arena.setPlayer(player);

        return arena;
    }
}
