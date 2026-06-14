package org.company.sudokurestapi.model;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuBoardTest {

    @Test
    void shouldSetAndGetValueViaBoardApi() {

        int[][] board = new int[9][9];
        int[][] solution = new int[9][9];
        boolean[][] fixed = new boolean[9][9];

        SudokuBoard sb = new SudokuBoard(board, solution, fixed);

        sb.setValue(0, 0, 5);

        assertEquals(5, sb.getValue(0, 0));
    }

    @Test
    void shouldClearValueCorrectly() {

        int[][] board = new int[9][9];
        int[][] solution = new int[9][9];
        boolean[][] fixed = new boolean[9][9];

        SudokuBoard sb = new SudokuBoard(board, solution, fixed);

        sb.setValue(0, 0, 7);
        sb.clearValue(0, 0);

        assertEquals(0, sb.getValue(0, 0));
    }

    @Test
    void shouldReturnSolutionValue() {

        int[][] board = new int[9][9];

        int[][] solution = new int[9][9];
        solution[0][0] = 9;

        SudokuBoard sb = new SudokuBoard(board, solution, new boolean[9][9]);

        assertEquals(9, sb.getSolutionValue(0, 0));
    }

    @Test
    void shouldDetectFixedCell() {

        boolean[][] fixed = new boolean[9][9];
        fixed[0][0] = true;

        SudokuBoard sb = new SudokuBoard(
                new int[9][9],
                new int[9][9],
                fixed
        );

        assertTrue(sb.isFixed(0, 0));
    }

    @Test
    void shouldReturnIndependentBoardCopy() {

        int[][] board = new int[9][9];
        int[][] solution = new int[9][9];
        boolean[][] fixed = new boolean[9][9];

        SudokuBoard sb = new SudokuBoard(board, solution, fixed);

        int[][] copy = sb.getBoard();

        copy[0][0] = 99;

        // original board must not be affected
        assertNotEquals(99, sb.getValue(0, 0));
    }

}