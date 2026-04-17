package com.java.kg.users.dto;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserAttendanceResponse {

    private Long id;
    private String name;
    private List<UserAttendance> attendance;
}