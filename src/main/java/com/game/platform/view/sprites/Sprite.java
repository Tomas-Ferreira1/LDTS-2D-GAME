package com.game.platform.view.sprites;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Sprite {
    private List<BufferedImage> spriteImages;
    private int width;
    private int height;
    private int currentFrame = 0; // Indice do quadro atual para animação
    private int frameDelay = 10;  // Quantos quadros até mudar para o próximo quadro (tempo de animação)
    private int frameCounter = 0; // Contador de quadros para gerenciar o tempo de mudança de animação

    public Sprite(List<String> spriteFilePaths) throws IOException {
        spriteImages = loadSprites(spriteFilePaths);
    }

    private List<BufferedImage> loadSprites(List<String> spriteFilePaths) throws IOException {
        List<BufferedImage> images = new ArrayList<>();
        for (String path : spriteFilePaths) {
            images.add(loadSpriteImage(path));
        }
        return images;
    }

    private BufferedImage loadSpriteImage(String spriteFilePath) throws IOException {
        return ImageIO.read(new File(spriteFilePath));
    }

    public void draw(TextGraphics graphics, int startX, int startY, long frameCount) {
        if (spriteImages.isEmpty()) return; // Se não há sprites para desenhar, não faz nada.

        // A cada `frameDelay` quadros, mudamos para o próximo quadro
        frameCounter++;
        if (frameCounter >= frameDelay) {
            frameCounter = 0;
            currentFrame = (currentFrame + 1) % spriteImages.size(); // Itera entre os quadros de animação
        }

        BufferedImage currentImage = spriteImages.get(currentFrame);

        for (int x = 0; x < currentImage.getWidth(); x++) {
            for (int y = 0; y < currentImage.getHeight(); y++) {
                if (isPixelVisible(x, y, currentImage)) {
                    drawPixel(graphics, x, y, startX, startY, currentImage);
                }
            }
        }
    }

    private boolean isPixelVisible(int x, int y, BufferedImage image) {
        int pixelColor = image.getRGB(x, y);
        return getAlpha(pixelColor) != 0;
    }

    private void drawPixel(TextGraphics graphics, int x, int y, int startX, int startY, BufferedImage image) {
        int pixelColor = image.getRGB(x, y);
        TextColor backgroundColor = createColorFromRGB(pixelColor);
        graphics.setBackgroundColor(backgroundColor);
        graphics.putString(startX + x, startY + y, " ");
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

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}