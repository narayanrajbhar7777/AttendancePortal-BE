package com.java.kg.employees.service;

import com.java.kg.employees.entity.Attendance;
import com.java.kg.employees.entity.DashboardData;
import com.java.kg.employees.entity.RegularizationRequest;
import com.java.kg.employees.entity.RegularizationResponse;

import java.util.List;

public interface AttendanceService {

    DashboardData getDashboardData(Long employeeId, Integer month, Integer year);

    RegularizationResponse createRegularizationRequest(RegularizationRequest request);

    List<Attendance> getAttendanceList();

    List<Attendance> getAttendanceByFilter(Long employeeId, Integer month, Integer year);

    List<RegularizationRequest> getRegularizationData(Long employeeId);
}
