package com.java.kg.users.dto;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequestDto {

    private Long id;
    private String name;
    private String role;
    private String type;
    private String date;
    private String time;
    private String reason;
    private String avatar;
    private String status;
}