package com.example.tetris;

public class TetrisGame {
    Board board = new Board();
    Tetromino current = ShapeFactory.randomPiece();
    boolean gameOver = false;

    boolean canMove(int newRow, int newCol, int[][] shape) {
        for (int i = 0; i < shape.length; i++)
            for (int j = 0; j < shape[0].length; j++)
                if (shape[i][j] == 1) {
                    int r = newRow + i, c = newCol + j;
                    if (!board.isValid(r, c) || board.grid[r][c] == 1) return false;
                }
        return true;
    }

    public void move(Action action) {
        if (gameOver) return;
        if (action == Action.LEFT && canMove(current.row, current.col - 1, current.shape)) current.col--;
        else if (action == Action.RIGHT && canMove(current.row, current.col + 1, current.shape)) current.col++;
        else if (action == Action.DOWN) {
            if (canMove(current.row + 1, current.col, current.shape)) current.row++;
            else lockPiece();
        } else if (action == Action.ROTATE) {
            int[][] rotated = current.rotate();
            if (canMove(current.row, current.col, rotated)) current.shape = rotated;
        }
    }

    void lockPiece() {
        for (int i = 0; i < current.shape.length; i++)
            for (int j = 0; j < current.shape[0].length; j++)
                if (current.shape[i][j] == 1)
                    board.place(current.row + i, current.col + j);

        board.clearFullLines();
        current = ShapeFactory.randomPiece();
        if (!canMove(current.row, current.col, current.shape)) gameOver = true;
    }
}