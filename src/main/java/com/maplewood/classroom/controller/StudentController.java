package com.maplewood.classroom.controller;

import com.maplewood.classroom.data.Student;
import com.maplewood.classroom.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentService students;

    public StudentController(StudentService students) {
        this.students = students;
    }

    public record NotesRequest(String notes) {}

    @GetMapping("/students/{id}")
    public Student student(@PathVariable long id) {
        return students.get(id);
    }

    @PutMapping("/students/{id}/notes")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateNotes(@PathVariable long id, @RequestBody NotesRequest request) {
        students.updateNotes(id, request.notes());
    }
}
