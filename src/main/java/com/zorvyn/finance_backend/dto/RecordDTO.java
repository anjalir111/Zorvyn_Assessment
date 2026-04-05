package com.zorvyn.finance_backend.dto;

import com.zorvyn.finance_backend.model.enums.RecordType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RecordDTO {

    @NotNull
    private Double amount;

    @NotNull
    private RecordType type;

    private String category;
    private LocalDate date;
    private String note;

    @NotNull
    private Long userId;
}