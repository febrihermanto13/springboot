package org.company.sudokurestapi.model;

import org.company.sudokurestapi.util.CopyUtil;

public class SudokuBoard {

    private int[][] board;
    private int[][] solution;
    private boolean[][] fixed;

    public SudokuBoard(int[][] board,
                       int[][] solution,
                       boolean[][] fixed) {
        this.board = board;
        this.solution = solution;
        this.fixed = fixed;
    }

    public int getValue(int row, int col) {
        return board[row][col];
    }

    public void setValue(int row, int col, int value) {
        board[row][col] = value;
    }

    public void clearValue(int row, int col) {
        board[row][col] = 0;
    }

    public boolean isFixed(int row, int col) {
        return fixed[row][col];
    }

    public int getSolutionValue(int row, int col) {
        return solution[row][col];
    }

    public int[][] getBoard() {
        return CopyUtil.copy(board);
    }

    public int[][] getSolution() {
        return solution;
    }

    public boolean[][] getFixed() {
        return fixed;
    }



}