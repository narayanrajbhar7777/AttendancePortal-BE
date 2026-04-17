package com.java.kg.users.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestResponse {
    private Long id;
    private String employeeName;
    private String role;
    private String type;
    private String date;
    private String time;
    private String reason;
    private String status;
}