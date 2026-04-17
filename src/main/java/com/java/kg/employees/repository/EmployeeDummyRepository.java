package com.java.kg.employees.repository;

import com.java.kg.employees.dto.EmployeeEntity;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class EmployeeDummyRepository {

    @Getter
    List<EmployeeEntity> employeesUser = new ArrayList<>();

    public EmployeeDummyRepository() {
        employeesUser.add(new EmployeeEntity(2L, "Amit", "Kumar", "+91 88888 88888", "Amit@123"));
        employeesUser.add(new EmployeeEntity(3L, "Mukesh", "Bhardwaj", "+91 99999 99999", "Mukesh@123"));
        employeesUser.add(new EmployeeEntity(4L, "Yogesh", "Mishra", "+91 55555 55555", "Yogesh@123"));
        employeesUser.add(new EmployeeEntity(5L, "Suresh", "Singh", "+91 77777 77777", "Suresh@123"));
    }

    public void addEmployee(EmployeeEntity employeeEntity) {
        employeesUser.add(employeeEntity);
    }
}
