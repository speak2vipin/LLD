package com.example.tetris;
public class Main {
    public static void main(String[] args) {
        TetrisGame game = new TetrisGame();
        game.move(Action.DOWN);
        game.move(Action.LEFT);
        game.move(Action.ROTATE);
        System.out.println("Tetris engine running...");
    }
}