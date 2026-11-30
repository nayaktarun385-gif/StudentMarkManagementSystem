package com.university.erp.controller;

import com.university.erp.dto.ApiResponse;
import com.university.erp.model.Teacher;
import com.university.erp.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin(origins = "*")
public class TeacherController {

    private final TeacherService teacherService;

    @Autowired
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Teacher>>> getAllTeachers(@RequestParam(required = false) Long deptId) {
        List<Teacher> teachers = (deptId != null) ?
                teacherService.getTeachersByDepartment(deptId) : teacherService.getAllTeachers();
        return ResponseEntity.ok(ApiResponse.ok("Teachers fetched successfully", teachers));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Teacher>> getTeacherById(@PathVariable Long id) {
        return teacherService.getTeacherById(id)
                .map(t -> ResponseEntity.ok(ApiResponse.ok(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Teacher>> createTeacher(@Valid @RequestBody Teacher teacher) {
        Teacher saved = teacherService.saveTeacher(teacher);
        return ResponseEntity.ok(ApiResponse.ok("Teacher created with Auto-Generated ID: " + saved.getId(), saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Teacher>> updateTeacher(@PathVariable Long id, @Valid @RequestBody Teacher teacher) {
        Teacher updated = teacherService.updateTeacher(id, teacher);
        return ResponseEntity.ok(ApiResponse.ok("Teacher updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.ok(ApiResponse.ok("Teacher deleted successfully", null));
    }
}
