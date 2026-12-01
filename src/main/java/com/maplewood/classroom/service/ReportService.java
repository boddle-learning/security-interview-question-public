package com.maplewood.classroom.service;

import com.maplewood.classroom.data.Report;
import com.maplewood.classroom.data.ReportRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    private final ReportRepository reports;

    public ReportService(ReportRepository reports) {
        this.reports = reports;
    }

    public List<Report> forStudent(long studentId) {
        return reports.findByStudent(studentId);
    }
}
