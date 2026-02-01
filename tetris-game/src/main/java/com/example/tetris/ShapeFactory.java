package com.example.tetris;
import java.util.Random;

public class ShapeFactory {
    static int[][] LINE = {{1,1,1,1}};
    static int[][] SQUARE = {{1,1},{1,1}};
    static int[][] T = {{0,1,0},{1,1,1}};
    static int[][] L = {{1,0},{1,0},{1,1}};
    static int[][] I_T = {{0,1},{1,1},{1,0}};

    static Tetromino randomPiece() {
        int r = new Random().nextInt(5);
        return switch (r) {
            case 0 -> new Tetromino(LINE);
            case 1 -> new Tetromino(SQUARE);
            case 2 -> new Tetromino(T);
            case 3 -> new Tetromino(L);
            default -> new Tetromino(I_T);
        };
    }
}