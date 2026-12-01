package com.maplewood.classroom.controller;

import com.maplewood.classroom.data.Report;
import com.maplewood.classroom.service.ReportService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportController {

    private final ReportService reports;

    public ReportController(ReportService reports) {
        this.reports = reports;
    }

    @GetMapping("/students/{studentId}/reports")
    public List<Report> reports(@PathVariable long studentId) {
        return reports.forStudent(studentId);
    }
}
