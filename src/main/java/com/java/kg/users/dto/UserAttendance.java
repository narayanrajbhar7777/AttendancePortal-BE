package com.java.kg.users.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserAttendance {

    private String date;
    private String status; // PRESENT / ABSENT / LATE_IN etc.
}