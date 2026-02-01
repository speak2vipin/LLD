package com.example.tetris;

public class Tetromino {
    int[][] shape;
    int row, col;

    public Tetromino(int[][] shape) {
        this.shape = shape;
        this.row = 0;
        this.col = 4;
    }

    int[][] rotate() {
        int n = shape.length;
        int m = shape[0].length;
        int[][] rotated = new int[m][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                rotated[j][n - i - 1] = shape[i][j];
        return rotated;
    }
}