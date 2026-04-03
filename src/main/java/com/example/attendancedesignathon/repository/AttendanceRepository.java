package com.example.attendancedesignathon.repository;

import com.example.attendancedesignathon.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Optional<Attendance> findByStudentIdAndSessionId(Long studentId, Long sessionId);
}
