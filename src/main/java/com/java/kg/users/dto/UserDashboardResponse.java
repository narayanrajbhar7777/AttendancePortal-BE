package com.java.kg.users.dto;

import com.java.kg.employees.entity.User;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDashboardResponse {

    private int totalPending;
    private String avgResponseTime;
    private int todayProcessed;
    private User user;
    private List<UserRequestDto> requests;
}