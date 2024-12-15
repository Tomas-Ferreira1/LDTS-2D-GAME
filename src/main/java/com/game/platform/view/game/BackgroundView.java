package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.background.Background;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class BackgroundView implements ElementView<Background> {

    private final Map<String, Sprite> spriteCache = new HashMap<>();

    private Sprite getBackgroundSprite(Background background) throws IOException {
        String spritePath = background.getSpritePath();
        if (!spriteCache.containsKey(spritePath)) {
            // Carregar o sprite para o caminho específico do collectable
            spriteCache.put(spritePath, new Sprite(Collections.singletonList(spritePath)));
        }
        return spriteCache.get(spritePath);
    }

    @Override
    public void draw(Background background, GUI gui) throws IOException {
        // Passar o frameCount para o método draw da classe Sprite, garantindo que a animação seja atualizada
        long frameCount = System.currentTimeMillis(); // Usando o tempo atual como o frameCount, mas você pode substituir por um contador de quadros real
        getBackgroundSprite(background).draw(gui.getTextGraphics(), background.getPosition().getX(), background.getPosition().getY(), frameCount);
    }
}
