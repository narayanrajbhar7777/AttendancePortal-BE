package com.java.kg.users.service;

import com.java.kg.employees.entity.User;
import com.java.kg.employees.entity.enums.Role;
import com.java.kg.users.dto.UserDashboardResponse;
import com.java.kg.users.dto.UserRequestDto;
import com.java.kg.users.entity.UserRequest;
import com.java.kg.users.repository.UserDummyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

@Service
public class UserService {

    private final UserDummyRepository repository;

    public UserService(UserDummyRepository repository) {
        this.repository = repository;
    }

    public List<UserRequest> getAllRequests() {
        return repository.regularizationRequest;
    }

    public void updateRequestStatus(Long requestId, String status) {

        repository.regularizationRequest.stream()
                .filter(r -> r.getId().equals(requestId))
                .findFirst()
                .ifPresent(r -> r.setStatus(status));
    }

    public List<Map<String, Object>> getAttendance() {
        return repository.attendanceData;
    }


    public UserDashboardResponse getDashboardData() {

        List<UserRequest> requests = repository.regularizationRequest;

        List<UserRequestDto> requestDtos = IntStream.range(0, requests.size())
                .mapToObj(i -> mapToDto(requests.get(i), i))
                .toList();

        return UserDashboardResponse.builder()
                .user(User.builder()
                        .name("Ranjan K Sharma")
                        .role(Role.HR)
                        .build())
                .totalPending((int) requests.stream()
                        .filter(r -> "PENDING".equals(r.getStatus()))
                        .count())
                .avgResponseTime("14m")
                .todayProcessed(24)
                .requests(requestDtos)
                .build();
    }

    private UserRequestDto mapToDto(UserRequest r, int index) {

        return UserRequestDto.builder()
                .id(r.getId())
                .name(r.getEmployeeName())
                .role("Employee") // static for now
                .type(formatType(r.getType()))
                .date(formatDate(r.getDate()))
                .time("Full Day") // backend not storing time yet
                .reason(r.getReason())
                .avatar("https://i.pravatar.cc/100?img=" + (index + 1))
                .status(r.getStatus())
                .build();
    }

    private String formatType(String type) {
        return type.replace("_", " ");
    }

    private String formatDate(String date) {
        LocalDate d = LocalDate.parse(date);
        return d.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));
    }
}