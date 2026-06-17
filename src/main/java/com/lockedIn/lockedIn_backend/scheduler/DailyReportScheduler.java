package com.lockedIn.lockedIn_backend.scheduler;

import com.lockedIn.lockedIn_backend.service.EmailService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class DailyReportScheduler {

    private final EmailService emailService;

    public DailyReportScheduler(EmailService emailService){
        this.emailService = emailService;
    }

    @Scheduled(cron = "0 0 23 * * *")
    public void sendDailyReport(){
        emailService.sendReport();
    }
}

