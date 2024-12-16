package com.game.platform;

import com.game.platform.GUI.LanternaGUI;
import com.game.platform.Sound.BackgroundMusic;
import com.game.platform.Sound.SoundLoader;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.Arena.LoadMapArena;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.elements.player.Player;
import com.game.platform.states.GameState;
import com.game.platform.states.MenuState;
import com.game.platform.states.State;

import javax.sound.sampled.*;
import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Objects;

public class Application {
    private final LanternaGUI lanternaGUI;
    private final BackgroundMusic backgroundMusic;
    private State state;
    private int map;
    private int coins;
    private int lives;
    private static Application instance;

    public Application() throws Exception {
        instance = this;
        this.lanternaGUI = new LanternaGUI(150,40);
        this.state = new MenuState(new Menu());

        // Verificação do caminho do arquivo de áudio

        URL audioFile = getClass().getClassLoader().getResource("Music/musicadefundo.wav");
        if (audioFile == null) {
            System.out.println("Audio file not found!");
            throw new Exception("Audio file not found!");
        }

        // Carregar o áudio
        Clip clip = AudioSystem.getClip();
        if (clip == null) {
            System.out.println("Error: Unable to get audio clip!");
            throw new Exception("Error: Unable to get audio clip!");
        }

        AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(audioFile);
        if (audioInputStream == null) {
            System.out.println("Error: AudioInputStream is null!");
            throw new Exception("Error: AudioInputStream is null!");
        }

        // Carregar o som usando o SoundLoader
        this.backgroundMusic = new BackgroundMusic(new SoundLoader().loadSound(audioInputStream, clip));

        // Verificar se o controle de ganho está disponível
        if (backgroundMusic.getSound().isControlSupported(FloatControl.Type.MASTER_GAIN)) {
            FloatControl gainControl = (FloatControl) backgroundMusic.getSound().getControl(FloatControl.Type.MASTER_GAIN);
            gainControl.setValue(-15f);
        } else {
            System.out.println("Error: MASTER_GAIN control not supported!");
        }
        this.map = 1;
        this.lives = 1;
        this.coins = 0;
    }

    public static void main(String[] args) throws Exception {
        new Application().gameLoop();
    }

    private void gameLoop() throws IOException, InterruptedException, URISyntaxException, FontFormatException {
        int FPS = 60;
        int frameTime = 1000/FPS;

        backgroundMusic.start();
        while (this.state != null){
            long startTime = System.currentTimeMillis();

            state.step(this, lanternaGUI, startTime);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
            }
        }
        lanternaGUI.close();
    }

    public int getCoins() {
        return coins;
    }

    public void setCoins(int coins) {
        this.coins = coins;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public void increaseMap() throws IOException {
        this.map++;
        LoadMapArena arenaLoader = new LoadMapArena(map);
        Arena newArena = arenaLoader.criarArena();
        Player player = newArena.getPlayer();
        player.setLives(this.lives);
        newArena.setNumber_collected(this.coins);

        this.setState(new GameState(newArena));
    }

    public void resetMap(){
        this.map = 1;
        this.coins = 0;
        this.lives = 1;
    }

    public void updatePlayerStats(int coins, int lives) {
        this.coins = coins;
        this.lives = lives;
    }

    public static Application getInstance() {
        return instance;
    }

    public void setState(State state) {
        this.state = state;
    }
}
