package com.smart.expense.controller;

import com.smart.expense.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/monthly")
    public ResponseEntity<?> monthly(@RequestParam int year, @RequestParam int month, Authentication auth) {
        return ResponseEntity.ok(reportService.monthlyReport(auth.getName(), year, month));
    }
}
