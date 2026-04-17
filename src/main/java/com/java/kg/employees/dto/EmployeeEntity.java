package com.java.kg.employees.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeEntity {

    private Long id;
    private String firstName;
    private String lastName;
    private String mobileNo;
    @JsonIgnore
    private String password;
}
