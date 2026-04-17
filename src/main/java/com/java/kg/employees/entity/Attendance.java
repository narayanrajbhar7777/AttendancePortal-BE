package com.java.kg.employees.entity;

import com.java.kg.employees.entity.enums.AttendanceStatus;
import com.java.kg.employees.entity.enums.RegularizationStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Attendance {

    private Long id;

    private Long empId;

    private LocalDate date;

    private LocalDateTime inTime;

    private LocalDateTime outTime;

    private AttendanceStatus attendanceStatus;

    private RegularizationStatus regularizationStatus;

    private String workingHours;
}