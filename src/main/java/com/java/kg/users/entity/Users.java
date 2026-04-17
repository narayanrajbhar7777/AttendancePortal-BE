package com.java.kg.users.entity;

import com.java.kg.employees.entity.Employees;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mobileNo;
    @Column(unique = true)
    private String username;
    private String password;
    private String role; // "USER" (Admin) or "EMPLOYEE"

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Employees employee;
}
