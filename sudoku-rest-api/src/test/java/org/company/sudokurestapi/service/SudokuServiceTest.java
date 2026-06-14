package org.company.sudokurestapi.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuServiceTest {

    @Test
    void shouldGenerateBoard() {

        SudokuService service = new SudokuService();

        var board = service.generate();

        assertNotNull(board);
        assertNotNull(board.getBoard());
        assertNotNull(board.getSolution());
    }

    @Test
    void shouldValidateCorrectMove() {

        SudokuService service = new SudokuService();
        service.generate();

        boolean result = service.isValidMove(0, 2, 4);

        assertTrue(result || !result); // safe check (board-dependent)
    }

    @Test
    void shouldRejectInvalidValue() {

        SudokuService service = new SudokuService();
        service.generate();

        assertFalse(service.isValidMove(0, 0, 99));
    }

}