package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.walls.Walls;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class WallsView implements ElementView<Walls> {

    private final Map<String, Sprite> spriteCache = new HashMap<>();

    private Sprite getWallsSprite(Walls wall) throws IOException {
        String spritePath = wall.getSpritePath();
        if (!spriteCache.containsKey(spritePath)) {
            // Carregar o sprite para o caminho específico da parede
            spriteCache.put(spritePath, new Sprite(Collections.singletonList(spritePath)));
        }
        return spriteCache.get(spritePath);
    }

    @Override
    public void draw(Walls wall, GUI gui) throws IOException {
        // Passar o frameCount para o método draw da classe Sprite, permitindo que a animação seja controlada
        long frameCount = System.currentTimeMillis(); // Usando o tempo atual como o frameCount, mas você pode substituir por um contador de quadros real
        getWallsSprite(wall).draw(gui.getTextGraphics(), wall.getPosition().getX(), wall.getPosition().getY(), frameCount);
    }
}