package com.example.attendancedesignathon.service;

import com.example.attendancedesignathon.model.Session;
import com.example.attendancedesignathon.repository.SessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SessionService {

    private final SessionRepository repo;

    public SessionService(SessionRepository repo) {
        this.repo = repo;
    }

    public Session createSession(Long teacherId, double lat, double lon) {
        Session session = new Session();
        session.setTeacherId(teacherId);
        session.setLatitude(lat);
        session.setLongitude(lon);
        session.setExpiryTime(LocalDateTime.now().plusMinutes(2));

        return repo.save(session);
    }
}
