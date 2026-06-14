package org.company.sudokurestapi.service;



import org.company.sudokurestapi.model.SudokuBoard;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class SudokuService {

    private SudokuBoard board;

    public SudokuBoard generate() {
        int[][] solution = getSolution();
        int[][] puzzle = copy(solution);
        boolean[][] fixed = new boolean[9][9];

        Random r = new Random();
        int removed = 0;

        while (removed < 51) {
            int i = r.nextInt(9);
            int j = r.nextInt(9);

            if (puzzle[i][j] != 0) {
                puzzle[i][j] = 0;
                removed++;
            }
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                fixed[i][j] = puzzle[i][j] != 0;
            }
        }

        board = new SudokuBoard(puzzle, solution, fixed);
        return board;
    }

    public SudokuBoard getBoard() {
        return board;
    }

    public List<String> getEmptyCells() {

        List<String> empty = new ArrayList<>();

        if (board == null) return empty;

        int[][] b = board.getBoard();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (b[i][j] == 0) {
                    empty.add(toCell(i, j));
                }
            }
        }

        return empty;
    }

    public String getHint() {

        if (board == null) return "No board";

        int[][] b = board.getBoard();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (b[i][j] == 0) {
                    int value = board.getSolutionValue(i, j);
                    return toCell(i, j) + "=" + value;
                }
            }
        }

        return "No hints available";
    }

    public boolean isValidMove(int row, int col, int value) {

        if (board == null) return false;
        if (value < 1 || value > 9) return false;
        if (board.getFixed()[row][col]) return false;

        int[][] b = board.getBoard();

        // row check
        for (int c = 0; c < 9; c++) {
            if (b[row][c] == value) return false;
        }

        // column check
        for (int r = 0; r < 9; r++) {
            if (b[r][col] == value) return false;
        }

        // subgrid check
        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;

        for (int r = sr; r < sr + 3; r++) {
            for (int c = sc; c < sc + 3; c++) {
                if (b[r][c] == value) return false;
            }
        }

        return true;
    }

    public boolean place(int row, int col, int value) {

        if (!isValidMove(row, col, value)) return false;

        board.getBoard()[row][col] = value;
        return true;
    }

    private String toCell(int r, int c) {
        return "" + (char) ('A' + r) + (c + 1);
    }

    private int[][] getSolution() {
        return new int[][]{
                {5,3,4,6,7,8,9,1,2},
                {6,7,2,1,9,5,3,4,8},
                {1,9,8,3,4,2,5,6,7},
                {8,5,9,7,6,1,4,2,3},
                {4,2,6,8,5,3,7,9,1},
                {7,1,3,9,2,4,8,5,6},
                {9,6,1,5,3,7,2,8,4},
                {2,8,7,4,1,9,6,3,5},
                {3,4,5,2,8,6,1,7,9}
        };
    }

    private int[][] copy(int[][] src) {
        int[][] c = new int[9][9];
        for (int i = 0; i < 9; i++)
            System.arraycopy(src[i], 0, c[i], 0, 9);
        return c;
    }

}