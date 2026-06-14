package org.company.sudokurestapi.controller;

import org.company.sudokurestapi.dto.MoveRequest;
import org.company.sudokurestapi.model.SudokuBoard;
import org.company.sudokurestapi.service.SudokuService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sudoku")
public class SudokuController {

    private final SudokuService service;

    public SudokuController(SudokuService service) {
        this.service = service;
    }

    @GetMapping("/generate")
    public SudokuBoard generate() {
        return service.generate();
    }

    @GetMapping("/board")
    public SudokuBoard getBoard() {
        return service.getBoard();
    }

    @GetMapping("/board/empty")
    public List<String> emptyCells() {
        return service.getEmptyCells();
    }

    @GetMapping("/hint")
    public String hint() {
        return service.getHint();
    }

    @PostMapping("/validate-move")
    public boolean validateMove( @RequestParam int row, @RequestParam int col, @RequestParam int value) {
        return service.isValidMove(row, col, value);
    }


    @PostMapping("/move")
    public String move(@RequestBody MoveRequest request) {
        boolean ok = service.place(
                request.row(),
                request.col(),
                request.value()
        );

        return ok ? "Move accepted" : "Invalid move";
    }

}