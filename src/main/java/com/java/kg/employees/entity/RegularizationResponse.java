package com.java.kg.employees.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegularizationResponse {
    private Long id;
    private Long employeeId;
    private LocalDate regularizationDate;
    private String regularizationStatus;
}
