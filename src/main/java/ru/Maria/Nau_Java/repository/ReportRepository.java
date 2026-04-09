package ru.Maria.Nau_Java.repository;

import org.springframework.data.repository.CrudRepository;
import ru.Maria.Nau_Java.entity.Report;

public interface ReportRepository extends CrudRepository<Report, Long> {
}