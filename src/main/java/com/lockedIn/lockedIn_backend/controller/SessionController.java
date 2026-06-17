package com.lockedIn.lockedIn_backend.controller;

import com.lockedIn.lockedIn_backend.entity.FocusSession;
import com.lockedIn.lockedIn_backend.service.SessionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/session")
public class SessionController {
    private final SessionService sessionService;

    public SessionController(SessionService sessionService){
        this.sessionService = sessionService;
    }

    @PostMapping("/start")
    public String startSession(){
        sessionService.startSession();
        return "session started";
    }

    @PostMapping("/pause")
    public String pauseSession(){
        sessionService.pauseSession();
        return "session paused";
    }

    @PostMapping("/resume")
    public String resumeSession(){
        sessionService.resumeSession();
        return "session resumed";
    }

    @PostMapping("/end")
    public String endSession(){
        sessionService.endSession();
        return "session ended";
    }

    @GetMapping("/current")
    public FocusSession getCurrentSession(){
        return sessionService.getCurrentSession();
    }

}
