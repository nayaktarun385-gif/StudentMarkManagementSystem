package com.university.erp.controller;

import com.university.erp.dto.ApiResponse;
import com.university.erp.model.Student;
import com.university.erp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllStudents(
            @RequestParam(required = false) Long deptId,
            @RequestParam(required = false) Integer semester,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "false") boolean all) {

        if (all) {
            List<Student> students = studentService.getAllStudents();
            return ResponseEntity.ok(ApiResponse.ok("Students fetched successfully", students));
        }

        Page<Student> studentPage = studentService.getStudentsPagedAndFiltered(deptId, semester, keyword, page, size);
        return ResponseEntity.ok(ApiResponse.ok("Students page fetched successfully", studentPage));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
                .map(s -> ResponseEntity.ok(ApiResponse.ok(s)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@Valid @RequestBody Student student) {
        Student saved = studentService.saveStudent(student);
        return ResponseEntity.ok(ApiResponse.ok("Student created successfully with Auto-Generated ID: " + saved.getId(), saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@PathVariable Long id, @Valid @RequestBody Student student) {
        Student updated = studentService.updateStudent(id, student);
        return ResponseEntity.ok(ApiResponse.ok("Student ID " + id + " updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.ok("Student ID " + id + " deleted successfully. Deleted ID will not be reused.", null));
    }

    @GetMapping("/check-usn")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> checkUsn(
            @RequestParam String usn,
            @RequestParam(required = false) Long excludeId) {
        boolean available = studentService.isUsnAvailable(usn, excludeId);
        return ResponseEntity.ok(ApiResponse.ok(Map.of("available", available)));
    }
}
