package com.game.platform.model.Arena;

import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.enemies.fixed.Fixed;
import com.game.platform.model.elements.fixed.background.Background;
import com.game.platform.model.elements.fixed.background.Portal;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.model.elements.fixed.collectable.Flag;
import com.game.platform.model.elements.fixed.collectable.Shield;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.fixed.walls.Walls;

import java.util.ArrayList;
import java.util.List;

public class Arena {

    private int number_collected = 0;
    private final int width;
    private final int height;
    private final double gravity;
    private final double friction;

    private Player player;
    private List<Enemy> enemies;
    private List<Walls> walls;
    private List<Collectable> collectables;
    private List<Background> backgrounds;
    private List<Fixed> enemiesFixed;
    private List<Collectable> shields;
    private Flag flag;

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
        this.gravity = 0.25;
        this.friction = 0.75;
    }

    public List<Background> getBackgrounds() {
        return backgrounds;
    }

    public void setBackgrounds(List<Background> backgrounds) {
        this.backgrounds = backgrounds;
    }

    public double getGravity() {
        return gravity;
    }

    public double getFriction() {
        return friction;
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

    public List<Collectable> getCollectables() {
        return collectables;
    }

    public void setCollectables(List<Collectable> collectables) {
        this.collectables = collectables;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public void setEnemies(List<Enemy> enemies) {
        this.enemies = enemies;
    }

    public List<Fixed> getFixedEnemies() {
        return enemiesFixed;
    }

    public void setFixedEnemies(List<Fixed> enemiesFixed) {
        this.enemiesFixed = enemiesFixed;
    }

    public List<Walls> getWalls() {
        return walls;
    }

    public void setWalls(List<Walls> walls) {
        this.walls = walls;
    }

    public boolean isEmpty(CollisionBox collisionBox) {
        for (Walls walls : walls)
            if (walls.getCollisionBox().collidesWith(collisionBox))
                return false;
        return true;
    }

    public boolean isEnemy(CollisionBox collisionBox) {
        for (Enemy enemy : enemies)
            if (enemy.getCollisionBox().collidesWith(collisionBox))
                return true;
        return false;
    }

    public boolean isFixedEnemy(CollisionBox collisionBox){
        for (Fixed enemyFixed : enemiesFixed)
            if (enemyFixed.getCollisionBox().collidesWith(collisionBox))
                return true;
        return false;
    }

    public boolean isCollectable(CollisionBox collisionBox) {
        for (Collectable collectable : collectables)
            if (collectable.getCollisionBox().collidesWith(collisionBox))
                return true;
        return false;
    }

    //Não é usada
    public boolean isShield(CollisionBox collisionBox){
        for (Collectable shield : shields) {
            if (shield.getCollisionBox().collidesWith(collisionBox))
                return true;
        }
        return false;
    }

    public boolean isFlag(CollisionBox collisionBox){
        return flag.getCollisionBox().collidesWith(collisionBox);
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

    //Não é usado
    public void collect(CollisionBox collisionBox) {
        collectables.removeIf(collectable -> {
            if (collectable.getCollisionBox().collidesWith(collisionBox)) {
                collectable.collect();
                plus_number_collected();
                return true;
            }
            return false;
        });
    }

    //Não é usado
    public void erase(CollisionBox collisionBox) {
        shields.removeIf(collectable -> {
            if (collectable.getCollisionBox().collidesWith(collisionBox)) {
                collectable.collect();
                plus_number_collected();
                return true;
            }
            return false;
        });
    }

    public Collectable getCollectableAt(CollisionBox collisionBox) {
        for (Collectable collectable : collectables) {
            if (collectable.getCollisionBox().collidesWith(collisionBox)) {
                return collectable;
            }
        }
        return null;
    }

    public void removeCollectable(CollisionBox collisionBox) {
        collectables.removeIf(collectable -> collectable.getCollisionBox().collidesWith(collisionBox));
    }


    public Portal[] getPortals() {
        List<Portal> portals = new ArrayList<>();
        for (Background background : backgrounds) {
            if (background instanceof Portal) {
                portals.add((Portal) background);
            }
        }
        return portals.toArray(new Portal[0]);
    }

}
