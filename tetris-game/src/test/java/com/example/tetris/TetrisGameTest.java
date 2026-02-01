package com.example.tetris;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TetrisGameTest {

    @Test
    void testMoveDown() {
        TetrisGame game = new TetrisGame();
        int startRow = game.current.row;
        game.move(Action.DOWN);
        assertTrue(game.current.row >= startRow);
    }

    @Test
    void testRotationDoesNotCrash() {
        TetrisGame game = new TetrisGame();
        game.move(Action.ROTATE);
        assertNotNull(game.current.shape);
    }
}
