package com.example.tetris;

public class Board {
    int rows = 20;
    int cols = 10;
    int[][] grid = new int[rows][cols];

    boolean isValid(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    void place(int r, int c) {
        grid[r][c] = 1;
    }

    void clearFullLines() {
        for (int i = rows - 1; i >= 0; i--) {
            boolean full = true;
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 0) { full = false; break; }
            }
            if (full) {
                for (int k = i; k > 0; k--) grid[k] = grid[k-1].clone();
                grid[0] = new int[cols];
                i++;
            }
        }
    }
}