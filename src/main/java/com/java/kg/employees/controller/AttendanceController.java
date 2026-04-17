package com.java.kg.employees.controller;

import com.java.kg.employees.entity.Attendance;
import com.java.kg.employees.entity.DashboardData;
import com.java.kg.employees.entity.RegularizationRequest;
import com.java.kg.employees.entity.RegularizationResponse;
import com.java.kg.employees.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/{employeeId}/dashboard")
    public ResponseEntity<DashboardData> getDashboardData(
            @PathVariable Long employeeId,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year) {
        int finalMonth = (month != null) ? month : LocalDate.now().getMonthValue();
        int finalYear = (year != null) ? year : LocalDate.now().getYear();
        return ResponseEntity.ok(attendanceService.getDashboardData(employeeId, finalMonth, finalYear));
    }


    @GetMapping("/attendance")
    public ResponseEntity<List<Attendance>> getAttendanceList() {
        return ResponseEntity.ok(attendanceService.getAttendanceList());
    }

    @GetMapping("/{employeeId}/attendance")
    public ResponseEntity<List<Attendance>> getAttendance(
            @PathVariable Long employeeId,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year) {
        return ResponseEntity.ok(attendanceService.getAttendanceByFilter(employeeId, month, year));
    }

    @PostMapping("/regularization")
    public ResponseEntity<RegularizationResponse> requestRegularization(
            @RequestBody RegularizationRequest request) {
        return ResponseEntity.ok(attendanceService.createRegularizationRequest(request));
    }

    @GetMapping("/{employeeId}/regularization")
    public ResponseEntity<List<RegularizationRequest>> getRegularization(@PathVariable Long employeeId) {
        return ResponseEntity.ok(attendanceService.getRegularizationData(employeeId));
    }
}