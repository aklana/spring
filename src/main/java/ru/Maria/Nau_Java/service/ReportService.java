package ru.Maria.Nau_Java.service;

import ru.Maria.Nau_Java.entity.Report;

import java.util.concurrent.CompletableFuture;

public interface ReportService {

    Long createReport();

    CompletableFuture<Void> generateReportAsync(Long reportId);

    String getReportContent(Long reportId);
}