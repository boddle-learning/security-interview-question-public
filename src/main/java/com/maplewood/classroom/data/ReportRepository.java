package com.maplewood.classroom.data;

import java.util.List;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ReportRepository {

    private static final RowMapper<Report> TO_REPORT = new DataClassRowMapper<>(Report.class);

    private final JdbcTemplate jdbc;

    public ReportRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Report> findByStudent(long studentId) {
        return jdbc.query("SELECT * FROM reports WHERE student_id = ? ORDER BY term DESC", TO_REPORT, studentId);
    }
}
