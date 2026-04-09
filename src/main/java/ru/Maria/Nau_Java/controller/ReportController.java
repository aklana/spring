package ru.Maria.Nau_Java.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.Maria.Nau_Java.service.ReportService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createReport() {
        Long id = reportService.createReport();
        reportService.generateReportAsync(id);

        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("message", "Отчет не готов");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getReportContent(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.getReportContent(id));
    }
}