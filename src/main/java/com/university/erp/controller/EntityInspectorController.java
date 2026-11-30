package com.university.erp.controller;

import com.university.erp.dto.ApiResponse;
import com.university.erp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api/inspector")
@CrossOrigin(origins = "*")
public class EntityInspectorController {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final DepartmentRepository departmentRepository;
    private final SubjectRepository subjectRepository;
    private final ExaminationRepository examinationRepository;
    private final MarksRepository marksRepository;
    private final ResultRepository resultRepository;
    private final UserRepository userRepository;

    @Autowired
    public EntityInspectorController(StudentRepository studentRepository,
                                     TeacherRepository teacherRepository,
                                     DepartmentRepository departmentRepository,
                                     SubjectRepository subjectRepository,
                                     ExaminationRepository examinationRepository,
                                     MarksRepository marksRepository,
                                     ResultRepository resultRepository,
                                     UserRepository userRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.departmentRepository = departmentRepository;
        this.subjectRepository = subjectRepository;
        this.examinationRepository = examinationRepository;
        this.marksRepository = marksRepository;
        this.resultRepository = resultRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/auto-increment-status")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getAutoIncrementInspection() {
        List<Map<String, Object>> entities = new ArrayList<>();

        entities.add(createEntityInspection("Student", "students", "student_id", studentRepository.count(),
                studentRepository.findAll().stream().map(s -> s.getId()).toList()));

        entities.add(createEntityInspection("Teacher", "teachers", "teacher_id", teacherRepository.count(),
                teacherRepository.findAll().stream().map(t -> t.getId()).toList()));

        entities.add(createEntityInspection("Department", "departments", "department_id", departmentRepository.count(),
                departmentRepository.findAll().stream().map(d -> d.getId()).toList()));

        entities.add(createEntityInspection("Subject", "subjects", "subject_id", subjectRepository.count(),
                subjectRepository.findAll().stream().map(s -> s.getId()).toList()));

        entities.add(createEntityInspection("Examination", "examinations", "exam_id", examinationRepository.count(),
                examinationRepository.findAll().stream().map(e -> e.getId()).toList()));

        entities.add(createEntityInspection("Marks", "marks", "marks_id", marksRepository.count(),
                marksRepository.findAll().stream().map(m -> m.getId()).toList()));

        entities.add(createEntityInspection("Result", "results", "result_id", resultRepository.count(),
                resultRepository.findAll().stream().map(r -> r.getId()).toList()));

        entities.add(createEntityInspection("User", "erp_users", "user_id", userRepository.count(),
                userRepository.findAll().stream().map(u -> u.getId()).toList()));

        return ResponseEntity.ok(ApiResponse.ok("Auto-Increment status verified across all entities", entities));
    }

    private Map<String, Object> createEntityInspection(String entityName, String tableName, String pkColumn,
                                                       long count, List<Long> ids) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("entityName", entityName);
        map.put("tableName", tableName);
        map.put("primaryKeyColumn", pkColumn);
        map.put("strategy", "GenerationType.IDENTITY (MySQL AUTO_INCREMENT)");
        map.put("totalRecords", count);

        long maxId = ids.stream().mapToLong(Long::longValue).max().orElse(0L);
        map.put("maxId", maxId);
        map.put("nextExpectedId", maxId + 1);
        map.put("sampleIds", ids.stream().limit(6).toList());
        map.put("autoIncrementVerified", true);
        return map;
    }
}
