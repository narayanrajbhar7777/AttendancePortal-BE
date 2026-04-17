package com.java.kg.employees.service.impl;

import com.java.kg.employees.dto.EmployeeEntity;
import com.java.kg.employees.entity.Attendance;
import com.java.kg.employees.entity.DashboardData;
import com.java.kg.employees.entity.RegularizationRequest;
import com.java.kg.employees.entity.RegularizationResponse;
import com.java.kg.employees.exception.EmployeeException;
import com.java.kg.employees.repository.AttendanceRepository;
import com.java.kg.employees.repository.EmployeeDummyRepository;
import com.java.kg.employees.service.AttendanceService;
import com.java.kg.employees.utility.DataTimeConversion;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeDummyRepository employeeDummyRepository;

    @Override
    public DashboardData getDashboardData(Long employeeId, Integer month, Integer year) {
        EmployeeEntity employeeEntity = employeeDummyRepository.getEmployeesUser()
                .stream()
                .filter(emp -> Objects.equals(emp.getId(), employeeId))
                .findFirst()
                .orElseThrow(() -> new EmployeeException("DATA_NOT_FOUND", "No Employee found by give id: " + employeeId));


        List<Attendance> attendanceList = getAttendanceByFilter(employeeId, month, year);
        return DashboardData.builder()
                .id(1L)
                .employeeEntity(employeeEntity)
                .attendance(attendanceList)
                .build();
    }

    @Override
    public RegularizationResponse createRegularizationRequest(RegularizationRequest request) {
        System.out.println("Regularization: " + request.toString());
        return attendanceRepository.createRegularization(request);
    }

    @Override
    public List<Attendance> getAttendanceList() {
        return attendanceRepository.getAttendanceList();
    }

    @Override
    public List<Attendance> getAttendanceByFilter(Long employeeId, Integer month, Integer year) {

        return attendanceRepository.getAttendanceList().stream()
                .filter(a -> employeeId == null || employeeId.equals(a.getEmpId()))
                .filter(a -> month == null || a.getDate().getMonthValue() == month)
                .filter(a -> year == null || a.getDate().getYear() == year)
                .peek(a -> {
                    String workingHours = DataTimeConversion.calculateWorkingHours(a.getInTime(), a.getOutTime());
                    a.setWorkingHours(workingHours);
                })
                .toList();
    }

    @Override
    public List<RegularizationRequest> getRegularizationData(Long employeeId) {
        return attendanceRepository.getRegularizationDataByEmployeeId(employeeId);
    }
}