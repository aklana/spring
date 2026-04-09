package ru.Maria.Nau_Java.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.Maria.Nau_Java.entity.Report;
import ru.Maria.Nau_Java.entity.ReportStatus;
import ru.Maria.Nau_Java.entity.User;
import ru.Maria.Nau_Java.exception.ResourceNotFoundException;
import ru.Maria.Nau_Java.repository.ReportRepository;
import ru.Maria.Nau_Java.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository;
    private final UserRepository userRepository;

    public ReportServiceImpl(ReportRepository reportRepository,
                             UserRepository userRepository) {
        this.reportRepository = reportRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Long createReport() {
        Report report = new Report(ReportStatus.CREATED, "Отчет создан");
        report = reportRepository.save(report);
        return report.getId();
    }

    @Override
    @Async
    @Transactional
    public CompletableFuture<Void> generateReportAsync(Long reportId) {

        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new ResourceNotFoundException("Такого отчета нет"));

        long totalStart = System.currentTimeMillis();

        try {
            AtomicLong usersCount = new AtomicLong();
            AtomicLong countTime = new AtomicLong();

            AtomicReference<List<User>> usersListRef = new AtomicReference<>(new ArrayList<>());
            AtomicLong listTime = new AtomicLong();

            Thread countThread = new Thread(() -> {
                long start = System.currentTimeMillis();
                long count = userRepository.count();
                long elapsed = System.currentTimeMillis() - start;

                usersCount.set(count);
                countTime.set(elapsed);
            });

            Thread listThread = new Thread(() -> {
                long start = System.currentTimeMillis();

                List<User> users = new ArrayList<>();
                for (User user : userRepository.findAll()) {
                    users.add(user);
                }

                long elapsed = System.currentTimeMillis() - start;

                usersListRef.set(users);
                listTime.set(elapsed);
            });

            countThread.start();
            listThread.start();

            countThread.join();
            listThread.join();

            long totalTime = System.currentTimeMillis() - totalStart;

            String html = buildHtml(
                    usersCount.get(),
                    usersListRef.get(),
                    countTime.get(),
                    listTime.get(),
                    totalTime
            );

            report.setContent(html);
            report.setStatus(ReportStatus.COMPLETED);
            reportRepository.save(report);

        } catch (Exception e) {
            report.setStatus(ReportStatus.ERROR);
            report.setContent("Произошла ошибка" + e.getMessage());
            reportRepository.save(report);
        }

        return CompletableFuture.completedFuture(null);
    }

    @Override
    public String getReportContent(Long reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new ResourceNotFoundException("Такого отчета нет"));;

        if (report.getStatus() == ReportStatus.CREATED) {
            return "Отчет не готов";
        }

        if (report.getStatus() == ReportStatus.ERROR) {
            return "Произошла ошибка " + report.getContent();
        }

        return report.getContent();
    }

    private String buildHtml(long count,
                             List<User> users,
                             long countTime,
                             long listTime,
                             long totalTime) {

        StringBuilder html = new StringBuilder();

        html.append("""
                <html>
                <head>
                <style>
                table {border-collapse: collapse; width: 100%;}
                th, td {border: 1px solid black; padding: 8px;}
                </style>
                </head>
                <body>
                <h1>Отчет</h1>
                """);

        html.append("<h2>Количество пользователей: ").append(count).append("</h2>");

        html.append("<h2>Список пользователей</h2>");
        html.append("<table><tr><th>ID</th><th>Username</th></tr>");

        for (User u : users) {
            html.append("<tr>")
                    .append("<td>").append(u.getId()).append("</td>")
                    .append("<td>").append(u.getLogin()).append("</td>")
                    .append("</tr>");
        }

        html.append("</table>");
        html.append("<p>Время count: ").append(countTime).append(" ms</p>");
        html.append("<p>Время списка: ").append(listTime).append(" ms</p>");
        html.append("<p>Общее время: ").append(totalTime).append(" ms</p>");
        html.append("</body></html>");

        return html.toString();
    }
}