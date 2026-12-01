package com.maplewood.classroom.controller;

import com.maplewood.classroom.data.Classroom;
import com.maplewood.classroom.data.SortField;
import com.maplewood.classroom.data.Student;
import com.maplewood.classroom.security.CurrentUser;
import com.maplewood.classroom.service.ClassroomService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClassroomController {

    private final ClassroomService classrooms;

    public ClassroomController(ClassroomService classrooms) {
        this.classrooms = classrooms;
    }

    @GetMapping("/classrooms")
    public List<Classroom> myClassrooms(@RequestAttribute("user") CurrentUser user) {
        return classrooms.forTeacher(user);
    }

    @GetMapping("/classrooms/{id}/students")
    public List<Student> roster(
            @PathVariable long id,
            @RequestParam(defaultValue = "NAME") SortField sort,
            @RequestAttribute("user") CurrentUser user) {
        return classrooms.roster(id, sort, user);
    }
}
