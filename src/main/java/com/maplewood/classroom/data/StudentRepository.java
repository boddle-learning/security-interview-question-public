package com.maplewood.classroom.data;

import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    private static final RowMapper<Student> TO_STUDENT = new DataClassRowMapper<>(Student.class);
    private static final RowMapper<StudentSearchResult> TO_SEARCH_RESULT =
            new DataClassRowMapper<>(StudentSearchResult.class);

    private final JdbcTemplate jdbc;

    public StudentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<Student> findById(long id) {
        return jdbc.query("SELECT * FROM students WHERE id = ?", TO_STUDENT, id).stream().findFirst();
    }

    public List<Student> findByClassroom(long classroomId, SortField sort) {
        return jdbc.query(
                "SELECT * FROM students WHERE classroom_id = ? ORDER BY " + sort.orderBy, TO_STUDENT, classroomId);
    }

    /** Returns the number of rows changed: 0 when the student doesn't exist. */
    public int updateNotes(long id, String notes) {
        return jdbc.update("UPDATE students SET notes = ? WHERE id = ?", notes, id);
    }

    public List<StudentSearchResult> searchByName(String query) {
        String sql = "SELECT s.id, s.name, c.name AS classroom "
                + "FROM students s JOIN classrooms c ON c.id = s.classroom_id "
                + "WHERE LOWER(s.name) LIKE '%" + query.toLowerCase() + "%' "
                + "ORDER BY s.name";
        return jdbc.query(sql, TO_SEARCH_RESULT);
    }
}
