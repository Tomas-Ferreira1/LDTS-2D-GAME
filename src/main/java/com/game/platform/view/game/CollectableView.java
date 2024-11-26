package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CollectableView implements ElementView<Collectable> {

    private final Map<String, Sprite> spriteCache = new HashMap<>();
    
    private Sprite getCollectableSprite(Collectable collectable) throws IOException {
        String spritePath = collectable.getSpritePath();
        if(!spriteCache.containsKey(spritePath)){
            spriteCache.put(spritePath,new Sprite(spritePath));
        }
        return spriteCache.get(spritePath);
    }

    @Override
    public void draw(Collectable collectable, GUI gui) throws IOException {getCollectableSprite(collectable).draw(gui.getTextGraphics(), collectable.getPosition().getX(), collectable.getPosition().getY());}
}
