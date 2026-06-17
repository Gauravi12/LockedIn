package com.lockedIn.lockedIn_backend.controller;

import com.lockedIn.lockedIn_backend.dto.ReportResponse;
import com.lockedIn.lockedIn_backend.service.EmailService;
import com.lockedIn.lockedIn_backend.service.EmailTemplateService;
import com.lockedIn.lockedIn_backend.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/report")
public class ReportController {
    private final ReportService reportService;
    private final EmailService emailService;
    public ReportController(ReportService reportService , EmailService emailService){
        this.reportService = reportService;
        this.emailService = emailService;
    }

    @GetMapping("/get")
    public ReportResponse getReport(){
        return reportService.getReport();
    }

    @GetMapping("/send")
    public String sendReport(){
        emailService.sendReport();
        return "Report sent successfully!!!";
    }

}
