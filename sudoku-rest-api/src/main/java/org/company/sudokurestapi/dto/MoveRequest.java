package org.company.sudokurestapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record MoveRequest(

        @NotNull
        @Min(0)
        @Max(8)
        Integer row,

        @NotNull
        @Min(0)
        @Max(8)
        Integer col,

        @NotNull
        @Min(1)
        @Max(9)
        Integer value

) {}