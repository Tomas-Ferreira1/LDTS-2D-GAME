package com.game.platform.model;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;

import java.io.*;

public class Map {
    private int width;
    private int height;
    private char[][] map;
    private Player player;

    private int mapMoveX = 0;

    public Map(String filePath, Player player) {
        this.player = player;
        loadFromFile(filePath);
    }

    public void loadFromFile(String filePath) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;
            int rowCount = 0;
            int maxWidth = 0;

            while ((line = br.readLine()) != null) {
                rowCount++;
                maxWidth = Math.max(maxWidth, line.length());
            }

            this.height = rowCount;
            this.width = maxWidth;
            this.map = new char[height][width];

            br.close();
            br = new BufferedReader(new FileReader(filePath));
            int row = 0;
            while ((line = br.readLine()) != null) {
                for (int col = 0; col < line.length(); col++) {
                    map[row][col] = line.charAt(col);
                    if (line.charAt(col) == 'P') {
                        player.setPosition(col, row);
                        map[row][col] = ' ';
                    }
                }
                row++;
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erro ao carregar o mapa de " + filePath);
        }
    }

    public void moveRight(int arenaWidth) {
        if(mapMoveX + arenaWidth < width){
            mapMoveX++;
        }
    }

    public void moveLeft() {
        if(mapMoveX > 0){
            mapMoveX--;
        }
    }

    public void draw(TextGraphics graphics, int arenaWidth, int arenaHeight) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#000000"));

        for (int row = 0; row < arenaHeight; row++) {
            for (int col = 0; col < arenaWidth; col++) {
                if (row < height && col < width) {
                    if(col + mapMoveX < width){
                        char ch = map[row][col + mapMoveX];
                        if (ch != '\0') {
                            graphics.putString(new TerminalPosition(col, row), String.valueOf(ch));
                        }
                    }
                }
            }
        }
    }
}
