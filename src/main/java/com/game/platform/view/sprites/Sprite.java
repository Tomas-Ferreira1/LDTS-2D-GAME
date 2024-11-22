package com.game.platform.view.sprites;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Sprite {
    private BufferedImage spriteImage;

    public Sprite(String spriteFilePath) throws IOException {
        spriteImage = loadSpriteImage(spriteFilePath);
    }

    private BufferedImage loadSpriteImage(String spriteFilePath) throws IOException {
        return ImageIO.read(new File(spriteFilePath));
    }

    public void draw(TextGraphics graphics, int startX, int startY) {
        for (int x = 0; x < spriteImage.getWidth(); x++) {
            for (int y = 0; y < spriteImage.getHeight(); y++) {
                if (isPixelVisible(x, y)) {
                    drawPixel(graphics, x, y, startX, startY);
                }
            }
        }
    }

    private boolean isPixelVisible(int x, int y) {
        int pixelColor = spriteImage.getRGB(x, y);
        return getAlpha(pixelColor) != 0;
    }

    private void drawPixel(TextGraphics graphics, int x, int y, int startX, int startY) {
        int pixelColor = spriteImage.getRGB(x, y);
        TextColor backgroundColor = createColorFromRGB(pixelColor);
        graphics.setBackgroundColor(backgroundColor);
        graphics.putString(startX + x, startY + y, " "); // Use espaço em branco com cor de fundo.
    }

    private TextColor createColorFromRGB(int pixelColor) {
        int red = (pixelColor >> 16) & 0xff;
        int green = (pixelColor >> 8) & 0xff;
        int blue = pixelColor & 0xff;
        return new TextColor.RGB(red, green, blue);
    }

    private int getAlpha(int pixelColor) {
        return (pixelColor >> 24) & 0xff;
    }
}
