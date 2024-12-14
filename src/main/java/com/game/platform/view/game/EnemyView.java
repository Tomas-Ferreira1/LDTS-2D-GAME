package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class EnemyView implements ElementView<Enemy> {

    private final Map<String, Sprite> spriteCache = new HashMap<>();

    private Sprite getEnemySprite(Enemy enemy) throws IOException {
        String spritePath = enemy.getSpritePath();
        if (!spriteCache.containsKey(spritePath)) {
            // Aqui estamos usando a lista de sprites, portanto, adapte conforme o sprite path ou outras animações que o inimigo tenha
            spriteCache.put(spritePath, new Sprite(Collections.singletonList(spritePath)));
        }
        return spriteCache.get(spritePath);
    }

    @Override
    public void draw(Enemy enemy, GUI gui) throws IOException {
        // Passamos o frameCount para garantir que a animação dos inimigos também seja atualizada conforme o tempo
        long frameCount = System.currentTimeMillis(); // Podemos usar um contador de tempo ou o valor real do frame, dependendo de como você calcula o tempo no jogo
        getEnemySprite(enemy).draw(gui.getTextGraphics(), enemy.getPosition().getX(), enemy.getPosition().getY(), frameCount);
    }
}