package com.java.kg.users.repository;

import com.java.kg.auth.dto.UserEntity;
import com.java.kg.users.dto.UserAttendance;
import com.java.kg.users.entity.UserRequest;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserDummyRepository {
    @Getter
    private final Map<Long, UserEntity> users = new HashMap<>();

    public Map<Long, UserEntity> previousUserEntity() {
        users.put(1L, new UserEntity(1L, "employee1","111", "123", "EMPLOYEE"));
        users.put(2L, new UserEntity(2L, "employee2","222", "123", "EMPLOYEE"));

        users.put(3L, new UserEntity(3L, "manager1","333", "123", "USER"));
        users.put(4L, new UserEntity(4L, "manager2","444", "123", "USER"));

        return users;
    }

    @Getter
    public List<UserRequest> regularizationRequest = new ArrayList<>(List.of(
            new UserRequest(1L, "Amit", "LATE_IN", "2026-03-02", "Traffic issue", "PENDING"),
            new UserRequest(2L, "Rahul", "EARLY_OUT", "2026-03-03", "Doctor appointment", "PENDING"),
            new UserRequest(3L, "Rahul", "EARLY_OUT", "2026-03-03", "Doctor appointment", "PENDING"),
            new UserRequest(4L, "Rahul", "EARLY_OUT", "2026-03-03", "Doctor appointment", "PENDING"),
            new UserRequest(5L, "Rahul", "EARLY_OUT", "2026-03-03", "Doctor appointment", "PENDING"),
            new UserRequest(6L, "Rahul", "EARLY_OUT", "2026-03-03", "Doctor appointment", "PENDING"),
            new UserRequest(7L, "Rahul", "EARLY_OUT", "2026-03-03", "Doctor appointment", "PENDING"),
            new UserRequest(8L, "Rahul", "EARLY_OUT", "2026-03-03", "Doctor appointment", "PENDING"),
            new UserRequest(9L, "Rahul", "EARLY_OUT", "2026-03-03", "Doctor appointment", "PENDING"),
            new UserRequest(10L, "Mukesh", "ABSENT", "2026-03-04", "Sick leave", "PENDING")));

    public List<Map<String, Object>> attendanceData = new ArrayList<>(
            List.of(
                    Map.of("id", 1L, "name", "Amit", "attendance", List.of(
                            new UserAttendance("2026-03-01", "PRESENT"),
                            new UserAttendance("2026-03-02", "ABSENT"),
                            new UserAttendance("2026-03-03", "PRESENT"))),
                    Map.of("id", 2L, "name", "Rahul", "attendance", List.of(
                            new UserAttendance("2026-03-01", "PRESENT"),
                            new UserAttendance("2026-03-02", "PRESENT"),
                            new UserAttendance("2026-03-03", "PENDING"))),
                    Map.of("id", 3L, "name", "Rahul", "attendance", List.of(
                            new UserAttendance("2026-03-01", "PRESENT"),
                            new UserAttendance("2026-03-02", "PRESENT"),
                            new UserAttendance("2026-03-03", "PENDING"))),
                    Map.of("id", 4L, "name", "Rahul", "attendance", List.of(
                            new UserAttendance("2026-03-01", "PRESENT"),
                            new UserAttendance("2026-03-02", "PRESENT"),
                            new UserAttendance("2026-03-03", "PENDING"),
                            new UserAttendance("2026-03-04", "PENDING"),
                            new UserAttendance("2026-03-05", "PENDING"),
                            new UserAttendance("2026-03-06", "PRESENT"),
                            new UserAttendance("2026-03-03", "PRESENT")))));

}
