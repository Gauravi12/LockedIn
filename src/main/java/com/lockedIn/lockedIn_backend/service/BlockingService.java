package com.lockedIn.lockedIn_backend.service;

import com.lockedIn.lockedIn_backend.dto.ContentRequest;
import com.lockedIn.lockedIn_backend.dto.ContentResponse;
import com.lockedIn.lockedIn_backend.entity.BlockedAttempt;
import com.lockedIn.lockedIn_backend.entity.FocusSession;
import com.lockedIn.lockedIn_backend.repository.BlockedAttemptRepo;
import com.lockedIn.lockedIn_backend.repository.FocusSessionRepo;
import org.springframework.stereotype.Service;

@Service
public class BlockingService {

    private final BlockedAttemptRepo blockedAttemptRepo;
    private final SessionService sessionService;

    public BlockingService(BlockedAttemptRepo blockedAttemptRepo , SessionService sessionService){
        this.blockedAttemptRepo = blockedAttemptRepo;
        this.sessionService = sessionService;
    }

    public void checkBlock(ContentResponse response , ContentRequest request){
        if(!response.isAllowed()){
            BlockedAttempt blockedAttempt = new BlockedAttempt();
            blockedAttempt.setSource(request.getSource());
            blockedAttempt.setContent(request.getContent());
            blockedAttempt.setTimeStamp(java.time.LocalDateTime.now());
            blockedAttempt.setCategory(response.getClassification());

            blockedAttemptRepo.save(blockedAttempt);

            FocusSession focusSession = sessionService.getCurrentSession();
            focusSession.setDistractionCount(focusSession.getDistractionCount() + 1);

            sessionService.update(focusSession);
        }
    }

}
