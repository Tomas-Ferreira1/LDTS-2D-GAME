package com.game.platform.view.sprites;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Sprite {
    private BufferedImage spriteImage;
    private int width;
    private int height;

    public Sprite(String spriteFilePath) throws IOException {
        spriteImage = loadSpriteImage(spriteFilePath);
        /*adjustDimensionstoCollisionBox();*/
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

    private void adjustDimensionstoCollisionBox() {
        int minX = width, maxX = 0, minY = height, maxY = 0;

        this.width = spriteImage.getWidth();
        this.height = spriteImage.getHeight();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (isNotTransparent(spriteImage.getRGB(x, y))) {
                    if (x < minX) minX = x;
                    if (x > maxX) maxX = x;
                    if (y < minY) minY = y;
                    if (y > maxY) maxY = y;
                }
            }
        }
        this.width = maxX - minX + 1;
        this.height = maxY - minY + 1;
    }

    private boolean isNotTransparent(int rgb) {
        return (rgb >> 24) != 0;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
