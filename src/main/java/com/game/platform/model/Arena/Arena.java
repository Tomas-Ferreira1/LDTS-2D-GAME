package com.game.platform.model.Arena;

import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.enemies.Monster;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.fixed.Walls;
import java.util.List;

public class Arena {

    private int number_collected = 0;
    private final int width;
    private final int height;

    private Player player;
    private List<Monster> monsters;
    private List<Walls> walls;
    private List<Coin> coins;

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Player getPlayer() {
        return player;
    }

    public List<Coin> getCoins() {
        return coins;
    }

    public void setCoins(List<Coin> coins) {
        this.coins = coins;
    }


    public void setPlayer(Player player) {
        this.player = player;
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public void setMonsters(List<Monster> monsters) {
        this.monsters = monsters;
    }

    public List<Walls> getWalls() {
        return walls;
    }

    public void setWalls(List<Walls> walls) {
        this.walls = walls;
    }

    public boolean isEmpty(Position position) {
        for (Walls walls : walls)
            if (walls.getPosition().collision(position))
                return false;
        return true;
    }

    public boolean isMonster(Position position) {
        for (Monster monster : monsters)
            if (monster.getPosition().collision(position))
                return true;
        return false;
    }

    public boolean isCoin(Position position) {
        for (Coin coin : coins)
            if (coin.getPosition().collision(position))
                return true;
        return false;
    }

    public int getNumber_collected() {
        return number_collected;
    }

    public void setNumber_collected(int number_collected) {
        this.number_collected = number_collected;
    }

    public void plus_number_collected() {
        setNumber_collected(getNumber_collected() + 1);
    }

    public void remove_coin() {
        coins.removeIf(Collectable::isCollected);
    }
}
