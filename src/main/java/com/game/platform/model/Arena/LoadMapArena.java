package com.game.platform.model.Arena;

import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.enemies.FlyMonster;
import com.game.platform.model.elements.enemies.Monster;
import com.game.platform.model.elements.enemies.fixed.Fixed;
import com.game.platform.model.elements.enemies.fixed.ReverseTrap;
import com.game.platform.model.elements.enemies.fixed.Trap;
import com.game.platform.model.elements.fixed.background.Background;
import com.game.platform.model.elements.fixed.background.Cloud;
import com.game.platform.model.elements.fixed.background.Portal;
import com.game.platform.model.elements.fixed.background.Tree;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.model.elements.fixed.collectable.Flag;
import com.game.platform.model.elements.fixed.collectable.Shield;
import com.game.platform.model.elements.fixed.walls.Floor;
import com.game.platform.model.elements.fixed.walls.Grass;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.fixed.walls.Walls;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class LoadMapArena extends ArenaFactory {

    private int map;
    private final List<String> lines;

    public LoadMapArena(int map) throws IOException {
        this.map = map;

        String mapFile = "/Maps/map" + map + ".txt";
        URL resource = LoadMapArena.class.getResource(mapFile);
        System.out.println(resource);
        assert resource != null;
        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));

        lines = readLines(br);
    }

    public void increaseMap(){
        this.map++;
    }

    public int getMap() {
        return map;
    }

    private List<String> readLines(BufferedReader br) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String line; (line = br.readLine()) != null; )
            lines.add(line);
        return lines;
    }

    @Override
    protected int getWidth() {
        int width = 0;
        for (String line : lines)
            width = Math.max(width, line.length());
        return width;
    }

    @Override
    protected int getHeight() {
        return lines.size();
    }

    @Override
    protected List<Walls> createWalls() throws IOException {

        List<Walls> walls = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '-') walls.add(new Floor(x, y, 1, 1));
                else if (line.charAt(x) == '_') walls.add(new Grass(x, y, 1, 1));
            }
        }

        return walls;
    }

    @Override
    protected List<Collectable> createCollectables() throws IOException {
        List<Collectable> collectables = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'C') collectables.add(new Coin(x, y, 2, 2));
                if (line.charAt(x) == 'S') collectables.add(new Shield(x, y, 4, 4));
                if (line.charAt(x) == 'B') collectables.add(new Flag(x, y, 6, 6));
            }
        }

        return collectables;
    }

    @Override
    protected List<Enemy> createEnemies() throws IOException {

        List<Enemy> enemies = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            int x;
            for (x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'M') enemies.add(new Monster(x, y, 6, 4));
                if (line.charAt(x) == 'F') enemies.add(new FlyMonster(x, y, 6, 6));
            }
        }

        return enemies;
    }

    @Override
    protected Player createPlayer(Arena arena) throws IOException {
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++)
                if (line.charAt(x) == 'P') return new Player(x, y, 7, 7, arena);
        }
        return null;
    }

    @Override
    protected List<Background> createBackgrounds() throws IOException {

        List<Background> backgrounds = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            int x;
            for (x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'A') backgrounds.add(new Tree(x, y, 10, 10));
                if (line.charAt(x) == 'N') backgrounds.add(new Cloud(x, y, 15, 6));
                if (line.charAt(x) == 'K') backgrounds.add(new Portal(x, y, 10, 10));
            }
        }

        return backgrounds;
    }

    @Override
    protected List<Fixed> createEnemiesFixed() throws IOException {

        List<Fixed> enemiesFixed = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            int x;
            for (x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'T') enemiesFixed.add(new Trap(x, y, 3, 2));
                if (line.charAt(x) == 'R') enemiesFixed.add(new ReverseTrap(x, y, 3, 2));
            }
        }

        return enemiesFixed;
    }
}



