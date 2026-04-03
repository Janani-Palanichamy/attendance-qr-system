package com.example.attendancedesignathon.service;

import com.example.attendancedesignathon.model.Attendance;
import com.example.attendancedesignathon.model.Session;
import com.example.attendancedesignathon.repository.AttendanceRepository;
import com.example.attendancedesignathon.repository.SessionRepository;
import com.example.attendancedesignathon.util.LocationUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final SessionRepository sessionRepo;

    public AttendanceService(AttendanceRepository attendanceRepo, SessionRepository sessionRepo) {
        this.attendanceRepo = attendanceRepo;
        this.sessionRepo = sessionRepo;
    }

    public String markAttendance(Long studentId, Long sessionId, double lat, double lon) {

        // 1. Get session
        Session session = sessionRepo.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        // 2. Check expiry
        if (session.getExpiryTime().isBefore(LocalDateTime.now())) {
            return "Session expired";
        }

        // 3. Prevent duplicate attendance
        if (attendanceRepo.findByStudentIdAndSessionId(studentId, sessionId).isPresent()) {
            return "Already marked";
        }

        // 4. Location validation (VERY IMPORTANT FEATURE 🔥)
        double distance = LocationUtil.calculateDistance(
                lat, lon,   // student location
                session.getLatitude(), session.getLongitude() // teacher location
        );

        // Allow only within 50 meters
        if (distance > 50) {
            return "You are not within allowed location";
        }

        // 5. Save attendance
        Attendance attendance = new Attendance();
        attendance.setStudentId(studentId);
        attendance.setSessionId(sessionId);
        attendance.setTimestamp(LocalDateTime.now());

        attendanceRepo.save(attendance);

        return "Attendance marked successfully";
    }
}