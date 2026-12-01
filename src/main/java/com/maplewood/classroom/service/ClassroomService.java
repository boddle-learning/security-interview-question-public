package com.maplewood.classroom.service;

import com.maplewood.classroom.data.Classroom;
import com.maplewood.classroom.data.ClassroomRepository;
import com.maplewood.classroom.data.SortField;
import com.maplewood.classroom.data.Student;
import com.maplewood.classroom.data.StudentRepository;
import com.maplewood.classroom.security.CurrentUser;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ClassroomService {

    private final ClassroomRepository classrooms;
    private final StudentRepository students;

    public ClassroomService(ClassroomRepository classrooms, StudentRepository students) {
        this.classrooms = classrooms;
        this.students = students;
    }

    public List<Classroom> forTeacher(CurrentUser user) {
        return classrooms.findByTeacher(user.id());
    }

    public List<Student> roster(long classroomId, SortField sort, CurrentUser user) {
        boolean teachesIt = classrooms.findByTeacher(user.id()).stream()
                .anyMatch(classroom -> classroom.id() == classroomId);
        if (!teachesIt) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return students.findByClassroom(classroomId, sort);
    }
}
