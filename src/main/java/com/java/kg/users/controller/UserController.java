package com.java.kg.users.controller;

import com.java.kg.users.dto.ActionResponse;
import com.java.kg.users.dto.UserDashboardResponse;
import com.java.kg.users.entity.UserRequest;
import com.java.kg.users.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
@CrossOrigin
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping("/requests")
    public List<UserRequest> getRequests() {
        return service.getAllRequests();
    }

    @PostMapping("/action")
    public ActionResponse updateStatus(@RequestBody Map<String, Object> body) {

        Long requestId = Long.valueOf(body.get("requestId").toString());
        String status = body.get("status").toString();

        service.updateRequestStatus(requestId, status);

        return ActionResponse.builder()
                .message("Updated Successfully")
                .build();
    }

    @GetMapping("/attendance")
    public List<Map<String, Object>> getAttendance() {
        return service.getAttendance();
    }

    @GetMapping("/dashboard")
    public UserDashboardResponse getDashboard() {
        return service.getDashboardData();
    }
}