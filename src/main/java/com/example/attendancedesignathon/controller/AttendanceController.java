package com.example.attendancedesignathon.controller;

import com.example.attendancedesignathon.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping("/mark")
    public String markAttendance(
            @RequestParam Long studentId,
            @RequestParam Long sessionId,
            @RequestParam double lat,
            @RequestParam double lon
    ) {
        return service.markAttendance(studentId, sessionId, lat, lon);
    }
}
