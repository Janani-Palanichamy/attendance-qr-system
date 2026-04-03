package com.example.attendancedesignathon.controller;

import com.example.attendancedesignathon.model.Session;
import com.example.attendancedesignathon.service.SessionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/session")
public class SessionController {

    private final SessionService service;

    public SessionController(SessionService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Session createSession(
            @RequestParam Long teacherId,
            @RequestParam double lat,
            @RequestParam double lon
    ) {
        return service.createSession(teacherId, lat, lon);
    }
}
