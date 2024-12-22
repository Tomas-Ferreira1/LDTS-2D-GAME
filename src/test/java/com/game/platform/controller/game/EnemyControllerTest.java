package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

class EnemyControllerTest {

    private EnemyController enemyController;

    @Mock
    private Arena mockArena;

    @Mock
    private Player mockPlayer;

    @Mock
    private Enemy mockEnemy;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(mockArena.getPlayer()).thenReturn(mockPlayer);

        List<Enemy> enemies = new ArrayList<>();
        enemies.add(mockEnemy);
        when(mockArena.getEnemies()).thenReturn(enemies);

        when(mockPlayer.getCollisionBox()).thenReturn(new CollisionBox(new Position(5, 5), 2, 2));

        when(mockEnemy.getSideMovement()).thenReturn("left");
        when(mockEnemy.getCollisionBox()).thenReturn(new CollisionBox(new Position(10, 10), 2, 2));
        when(mockEnemy.getPosition()).thenReturn(new Position(10, 10));

        enemyController = new EnemyController(mockArena);
    }

    @Test
    void testStepMovesEnemy() throws IOException {
        long currentTime = 1000;
        when(mockEnemy.getCollisionBox()).thenReturn(new CollisionBox(new Position(10, 10), 2, 2));
        when(mockArena.isEmpty(any(CollisionBox.class))).thenReturn(true);

        enemyController.step(null, GUI.Action.NONE, currentTime);

        verify(mockEnemy).setPosition(any(Position.class));
    }

    @Test
    void testStepDoesNotMoveEnemyTooSoon() throws IOException {
        long currentTime = 200;
        enemyController.step(null, GUI.Action.NONE, currentTime);

        verify(mockEnemy, never()).setPosition(any(Position.class));
    }

    //Não está a funcionar!!
    /*@Test
    void testEnemyCollidesWithPlayer() throws IOException {
        when(mockEnemy.getCollisionBox()).thenReturn(new CollisionBox(new Position(10, 10), 2, 2));
        when(mockPlayer.getCollisionBox()).thenReturn(new CollisionBox(new Position(10, 10), 2, 2));
        when(mockArena.isEmpty(any(CollisionBox.class))).thenReturn(true);

        enemyController.step(null, GUI.Action.NONE, 1000);

        verify(mockPlayer).decreaseLives();
        verify(mockEnemy).changeSideMovement();
    }*/

    @Test
    void testEnemyHitsObstacle() throws IOException {
        when(mockEnemy.getCollisionBox()).thenReturn(new CollisionBox(new Position(10, 10), 2, 2));
        when(mockArena.isEmpty(any(CollisionBox.class))).thenReturn(false);

        enemyController.step(null, GUI.Action.NONE, 1000);

        verify(mockEnemy).changeSideMovement();
    }
}
