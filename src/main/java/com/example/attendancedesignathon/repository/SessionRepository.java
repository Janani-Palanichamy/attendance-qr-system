package com.example.attendancedesignathon.repository;

import com.example.attendancedesignathon.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Long> {
}
