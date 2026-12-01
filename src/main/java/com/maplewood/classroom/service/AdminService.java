package com.maplewood.classroom.service;

import com.maplewood.classroom.data.StudentRepository;
import com.maplewood.classroom.data.StudentSearchResult;
import com.maplewood.classroom.security.CurrentUser;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AdminService {

    private final StudentRepository students;

    public AdminService(StudentRepository students) {
        this.students = students;
    }

    public List<StudentSearchResult> searchStudents(String query, CurrentUser user) {
        if (!user.isAdmin()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return students.searchByName(query);
    }
}
