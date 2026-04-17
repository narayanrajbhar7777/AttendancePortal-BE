package com.java.kg.employees.entity;


import lombok.Builder;
import lombok.Data;
import com.java.kg.employees.dto.EmployeeEntity;
import java.util.List;

@Data
@Builder
public class DashboardData {

    private Long id;

    private EmployeeEntity employeeEntity;

    private List<Attendance> attendance;
}
