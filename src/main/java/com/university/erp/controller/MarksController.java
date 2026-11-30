package com.university.erp.controller;

import com.university.erp.dto.ApiResponse;
import com.university.erp.dto.MarksEntryDTO;
import com.university.erp.model.Marks;
import com.university.erp.service.MarksService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marks")
@CrossOrigin(origins = "*")
public class MarksController {

    private final MarksService marksService;

    @Autowired
    public MarksController(MarksService marksService) {
        this.marksService = marksService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Marks>>> getMarks(
            @RequestParam(required = false) Long studentId,
            @RequestParam(required = false) Long examId) {

        List<Marks> list;
        if (studentId != null && examId != null) {
            list = marksService.getMarksByStudentAndExam(studentId, examId);
        } else if (examId != null) {
            list = marksService.getMarksByExam(examId);
        } else {
            list = marksService.getAllMarks();
        }
        return ResponseEntity.ok(ApiResponse.ok("Marks retrieved successfully", list));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Marks>> getMarksById(@PathVariable Long id) {
        return marksService.getMarksById(id)
                .map(m -> ResponseEntity.ok(ApiResponse.ok(m)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Marks>> saveOrUpdateMarks(@Valid @RequestBody MarksEntryDTO dto) {
        Marks saved = marksService.saveOrUpdateMarks(dto);
        String msg = (dto.getId() == null) ?
                "Marks entered successfully with Auto-Generated ID: " + saved.getId() :
                "Marks ID " + saved.getId() + " updated successfully";
        return ResponseEntity.ok(ApiResponse.ok(msg, saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteMarks(@PathVariable Long id) {
        marksService.deleteMarks(id);
        return ResponseEntity.ok(ApiResponse.ok("Marks ID " + id + " deleted successfully", null));
    }
}
