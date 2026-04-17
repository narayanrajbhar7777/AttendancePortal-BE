package com.java.kg.employees.repository;

import com.java.kg.employees.entity.*;
import com.java.kg.employees.entity.enums.AttendanceStatus;
import com.java.kg.employees.entity.enums.RegularizationStatus;
import com.java.kg.employees.exception.EmployeeException;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class AttendanceRepository {

    @Getter
    private final List<Attendance> attendanceList = List.of(

            new Attendance(1L, 2L, LocalDate.of(2026, 4, 1), LocalDateTime.of(2026, 4, 1, 9, 0), LocalDateTime.of(2026, 4, 1, 18, 30), AttendanceStatus.PRESENT, null, null),
            new Attendance(2L, 2L, LocalDate.of(2026, 4, 2), LocalDateTime.of(2026, 4, 2, 10, 15), LocalDateTime.of(2026, 4, 2, 18, 0), AttendanceStatus.LATE_IN, null, null),
            new Attendance(3L, 2L, LocalDate.of(2026, 4, 3), LocalDateTime.of(2026, 4, 3, 9, 0), LocalDateTime.of(2026, 4, 3, 15, 0), AttendanceStatus.EARLY_OUT, null, null),
            new Attendance(4L, 2L, LocalDate.of(2026, 4, 4), null, null, AttendanceStatus.ABSENT, null, null),
            new Attendance(5L, 2L, LocalDate.of(2026, 4, 5), LocalDateTime.of(2026, 4, 5, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),
            new Attendance(6L, 2L, LocalDate.of(2026, 4, 6), LocalDateTime.of(2026, 4, 6, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),
            new Attendance(7L, 2L, LocalDate.of(2026, 4, 7), LocalDateTime.of(2026, 4, 7, 9, 0), LocalDateTime.of(2026, 4, 1, 18, 30), AttendanceStatus.PRESENT, null, null),
            new Attendance(8L, 2L, LocalDate.of(2026, 4, 8), LocalDateTime.of(2026, 4, 8, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),
            new Attendance(9L, 2L, LocalDate.of(2026, 4, 9), null, null, AttendanceStatus.ABSENT, null, null),
            new Attendance(10L, 2L, LocalDate.of(2026, 4, 10), LocalDateTime.of(2026, 4, 10, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),
            new Attendance(11L, 2L, LocalDate.of(2026, 4, 11), LocalDateTime.of(2026, 4, 11, 9, 0), null, AttendanceStatus.EARLY_OUT, null, null),
            new Attendance(12L, 2L, LocalDate.of(2026, 4, 12), LocalDateTime.of(2026, 4, 12, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),
            new Attendance(13L, 2L, LocalDate.of(2026, 4, 13), LocalDateTime.of(2026, 4, 13, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),
            new Attendance(14L, 2L, LocalDate.of(2026, 4, 14), LocalDateTime.of(2026, 4, 14, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),
            new Attendance(15L, 2L, LocalDate.of(2026, 4, 15), LocalDateTime.of(2026, 4, 15, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),
            new Attendance(16L, 2L, LocalDate.of(2026, 4, 16), LocalDateTime.of(2026, 4, 16, 9, 0), null, AttendanceStatus.IN, null, null),
            new Attendance(17L, 2L, LocalDate.of(2026, 4, 17), LocalDateTime.of(2026, 4, 17, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),

            new Attendance(6L, 3L, LocalDate.of(2026, 1, 1), LocalDateTime.of(2026, 1, 1, 9, 5), LocalDateTime.of(2026, 1, 1, 18, 20), AttendanceStatus.PRESENT, null, null),
            new Attendance(7L, 3L, LocalDate.of(2026, 1, 2), LocalDateTime.of(2026, 1, 2, 10, 0), LocalDateTime.of(2026, 1, 2, 18, 10), AttendanceStatus.LATE_IN, null, null),
            new Attendance(8L, 3L, LocalDate.of(2026, 1, 3), LocalDateTime.of(2026, 1, 3, 9, 0), LocalDateTime.of(2026, 1, 3, 14, 30), AttendanceStatus.EARLY_OUT, null, null),
            new Attendance(9L, 3L, LocalDate.of(2026, 1, 4), null, null, AttendanceStatus.ABSENT, null, null),
            new Attendance(10L, 3L, LocalDate.of(2026, 1, 4), LocalDateTime.of(2026, 1, 3, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),

            new Attendance(11L, 4L, LocalDate.of(2026, 1, 1), LocalDateTime.of(2026, 1, 1, 9, 10), LocalDateTime.of(2026, 1, 1, 18, 40), AttendanceStatus.PRESENT, null, null),
            new Attendance(12L, 4L, LocalDate.of(2026, 1, 2), LocalDateTime.of(2026, 1, 2, 10, 20), LocalDateTime.of(2026, 1, 2, 18, 0), AttendanceStatus.LATE_IN, null, null),
            new Attendance(13L, 4L, LocalDate.of(2026, 1, 3), LocalDateTime.of(2026, 1, 3, 9, 0), LocalDateTime.of(2026, 1, 3, 15, 30), AttendanceStatus.EARLY_OUT, null, null),
            new Attendance(14L, 4L, LocalDate.of(2026, 1, 4), null, null, AttendanceStatus.ABSENT, null, null),
            new Attendance(15L, 4L, LocalDate.of(2026, 1, 4), LocalDateTime.of(2026, 1, 3, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null),

            new Attendance(16L, 5L, LocalDate.of(2026, 1, 1), LocalDateTime.of(2026, 1, 1, 9, 0), LocalDateTime.of(2026, 1, 1, 18, 0), AttendanceStatus.PRESENT, null, null),
            new Attendance(17L, 5L, LocalDate.of(2026, 1, 2), LocalDateTime.of(2026, 1, 2, 10, 10), LocalDateTime.of(2026, 1, 2, 18, 5), AttendanceStatus.LATE_IN, null, null),
            new Attendance(18L, 5L, LocalDate.of(2026, 1, 3), LocalDateTime.of(2026, 1, 3, 9, 0), LocalDateTime.of(2026, 1, 3, 14, 45), AttendanceStatus.EARLY_OUT, null, null),
            new Attendance(19L, 5L, LocalDate.of(2026, 1, 4), null, null, AttendanceStatus.ABSENT, null, null),
            new Attendance(20L, 5L, LocalDate.of(2026, 1, 4), LocalDateTime.of(2026, 1, 3, 9, 0), null, AttendanceStatus.MISSING_PUNCH, null, null)
    );

    private final Map<Long, List<RegularizationRequest>> regularizationTable = new HashMap<>();

    public RegularizationResponse createRegularization(RegularizationRequest request) {
        regularizationTable.put(request.getEmployeeId(), List.of(request));
        return RegularizationResponse.builder()
                .id(1L)
                .regularizationDate(request.getRegularizationDate())
                .employeeId(request.getEmployeeId())
                .regularizationStatus(request.getRegularizationStatus())
                .build();
    }

    public List<RegularizationRequest> getRegularizationDataByEmployeeId(Long employeeId) {
        Attendance attendance = attendanceList.stream()
                .filter(a -> Objects.equals(a.getEmpId(), employeeId)).findFirst().orElseThrow(() -> new EmployeeException("ERROR", "ERROR"));
        attendance.setRegularizationStatus(RegularizationStatus.PENDING);
        if (regularizationTable.containsKey(employeeId)) {
            return regularizationTable.get(employeeId);
        } else {
            throw new EmployeeException("REGULARIZATION_DATA_NOT_FOUND", "No regularization data found by given employee id: " + employeeId);
        }
    }
}