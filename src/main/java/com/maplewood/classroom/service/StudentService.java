package com.maplewood.classroom.service;

import com.maplewood.classroom.data.Student;
import com.maplewood.classroom.data.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentService {

    private final StudentRepository students;

    public StudentService(StudentRepository students) {
        this.students = students;
    }

    public Student get(long id) {
        return students.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public void updateNotes(long id, String notes) {
        int rowsChanged = students.updateNotes(id, notes);
        if (rowsChanged == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}
