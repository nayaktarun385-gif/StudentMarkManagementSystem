package com.university.erp.controller;

import com.university.erp.dto.ApiResponse;
import com.university.erp.model.Examination;
import com.university.erp.service.ExaminationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/examinations")
@CrossOrigin(origins = "*")
public class ExaminationController {

    private final ExaminationService examinationService;

    @Autowired
    public ExaminationController(ExaminationService examinationService) {
        this.examinationService = examinationService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Examination>>> getAllExaminations() {
        return ResponseEntity.ok(ApiResponse.ok(examinationService.getAllExaminations()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Examination>> getExaminationById(@PathVariable Long id) {
        return examinationService.getExaminationById(id)
                .map(e -> ResponseEntity.ok(ApiResponse.ok(e)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Examination>> createExamination(@Valid @RequestBody Examination examination) {
        Examination saved = examinationService.saveExamination(examination);
        return ResponseEntity.ok(ApiResponse.ok("Examination created with Auto-Generated ID: " + saved.getId(), saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Examination>> updateExamination(@PathVariable Long id, @Valid @RequestBody Examination examination) {
        Examination updated = examinationService.updateExamination(id, examination);
        return ResponseEntity.ok(ApiResponse.ok("Examination updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteExamination(@PathVariable Long id) {
        examinationService.deleteExamination(id);
        return ResponseEntity.ok(ApiResponse.ok("Examination deleted successfully", null));
    }
}
