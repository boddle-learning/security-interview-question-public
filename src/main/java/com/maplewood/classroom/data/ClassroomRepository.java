package com.maplewood.classroom.data;

import java.util.List;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ClassroomRepository {

    private static final RowMapper<Classroom> TO_CLASSROOM = new DataClassRowMapper<>(Classroom.class);

    private final JdbcTemplate jdbc;

    public ClassroomRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /** Classrooms the teacher owns or co-teaches. */
    public List<Classroom> findByTeacher(long teacherId) {
        return jdbc.query(
                """
                SELECT DISTINCT c.*
                FROM classrooms c
                LEFT JOIN classroom_teachers ct ON ct.classroom_id = c.id
                WHERE c.owner_id = ? OR ct.teacher_id = ?
                ORDER BY c.id
                """,
                TO_CLASSROOM, teacherId, teacherId);
    }
}
