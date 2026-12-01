package com.maplewood.classroom.controller;

import com.maplewood.classroom.data.StudentSearchResult;
import com.maplewood.classroom.security.CurrentUser;
import com.maplewood.classroom.service.AdminService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** School office tools. Admin accounts only. */
@RestController
public class AdminController {

    private final AdminService admin;

    public AdminController(AdminService admin) {
        this.admin = admin;
    }

    @GetMapping("/admin/students/search")
    public List<StudentSearchResult> search(@RequestParam String q, @RequestAttribute("user") CurrentUser user) {
        return admin.searchStudents(q, user);
    }
}
