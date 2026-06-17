package com.lockedIn.lockedIn_backend.repository;

import com.lockedIn.lockedIn_backend.entity.FocusSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface FocusSessionRepo extends JpaRepository<FocusSession, Long> {
    Optional<FocusSession> findByState(String state);
    List<FocusSession> findBySessionStartBetween(LocalDateTime start , LocalDateTime end);
}
