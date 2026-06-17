package com.lockedIn.lockedIn_backend.service;

import com.lockedIn.lockedIn_backend.entity.FocusSession;
import com.lockedIn.lockedIn_backend.repository.FocusSessionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SessionService {
    private final FocusSessionRepo focusSessionRepo;
    public SessionService(FocusSessionRepo focusSessionRepo){
        this.focusSessionRepo = focusSessionRepo;
    }
    public void startSession(){
        Optional<FocusSession> activeSession = focusSessionRepo.findByState("ACTIVE");
        Optional<FocusSession> pausedSession = focusSessionRepo.findByState("PAUSED");

        if(activeSession.isPresent()){
            throw new RuntimeException("Session already active");
        }else if (pausedSession.isPresent()){
            throw new RuntimeException("Resume or end the paused session first");
        }else{
            FocusSession focusSession = new FocusSession();
            focusSession.setState("ACTIVE");
            focusSession.setSessionStart(java.time.LocalDateTime.now());
            focusSession.setDistractionCount(0);
            focusSession.setTotalDistractionSecond(0);
            focusSession.setTotalSleepSecond(0);
            focusSessionRepo.save(focusSession);
        }
    }

    public void pauseSession(){
        FocusSession currentFocusSession = getCurrentSession();
        if(currentFocusSession.getState().equals("ACTIVE")){
            currentFocusSession.setState("PAUSED");
            currentFocusSession.setPausedAt(java.time.LocalDateTime.now());
            focusSessionRepo.save(currentFocusSession);
        }else{
            throw new RuntimeException("Session is not Active");
        }
    }

    public void resumeSession(){
        FocusSession currentFocusSession = getCurrentSession();
        if(currentFocusSession.getState().equals("PAUSED")){
            currentFocusSession.setState("ACTIVE");
            currentFocusSession.setTotalSleepSecond(currentFocusSession.getTotalSleepSecond() + java.time.Duration.between(currentFocusSession.getPausedAt(), java.time.LocalDateTime.now()).getSeconds());
            currentFocusSession.setPausedAt(null);
            focusSessionRepo.save(currentFocusSession);
        }else{
            throw new RuntimeException("Session is not Paused");
        }
    }

    public void endSession(){
        FocusSession currentFocusSession = getCurrentSession();
        if(currentFocusSession.getState().equals("ACTIVE") || currentFocusSession.getState().equals("PAUSED")){
            if(currentFocusSession.getPausedAt() != null){
                currentFocusSession.setTotalSleepSecond(currentFocusSession.getTotalSleepSecond() + java.time.Duration.between(currentFocusSession.getPausedAt(), java.time.LocalDateTime.now()).getSeconds());
                currentFocusSession.setPausedAt(null);
            }
            currentFocusSession.setSessionEnd(java.time.LocalDateTime.now());
            currentFocusSession.setState("ENDED");
            focusSessionRepo.save(currentFocusSession);
        }
    }

    public FocusSession getCurrentSession(){
        return focusSessionRepo.findByState("ACTIVE")
                .or(() -> focusSessionRepo.findByState("PAUSED"))
                .orElseThrow(() -> new RuntimeException("No Session is present"));
    }

    public void update(FocusSession focusSession){
        focusSessionRepo.save(focusSession);
    }
}
