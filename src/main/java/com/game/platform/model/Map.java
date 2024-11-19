package com.game.platform.model;

import com.game.platform.model.elements.Player;
import com.game.platform.model.elements.Walls;

import java.io.*;
import java.util.List;

public class Map {
    private int width;
    private int height;
    private char[][] map;
    private Player player;
    private List<Walls> walls;

    private int mapMoveX = 0;

    public Map(String filePath, Player player, List<Walls> walls) {
        this.player = player;
        this.walls = walls;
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
                        player.setPosition(new Position(col, row));
                        map[row][col] = ' ';
                    }

                    if(line.charAt(col) == '-'){
                        walls.add(new Walls(col,row));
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
}
