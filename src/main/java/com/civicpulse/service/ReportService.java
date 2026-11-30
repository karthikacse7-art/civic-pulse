
package com.civicpulse.service;

import com.civicpulse.model.Report;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ReportService {

    private final List<Report> reports = new ArrayList<>();

    public Report createReport(Report report) {

        report.setId(UUID.randomUUID().toString());
        report.setRiskLevel("PENDING_REVIEW");
        report.setStatus("RECEIVED");

        reports.add(report);

        return report;
    }

    public List<Report> getAllReports() {
        return reports;
    }
}
