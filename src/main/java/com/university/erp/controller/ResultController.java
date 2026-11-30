package com.university.erp.controller;

import com.university.erp.dto.ApiResponse;
import com.university.erp.dto.MarksheetDTO;
import com.university.erp.model.Result;
import com.university.erp.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "*")
public class ResultController {

    private final ResultService resultService;

    @Autowired
    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Result>>> getResults(@RequestParam(required = false) Long examId) {
        List<Result> results = (examId != null) ?
                resultService.getResultsByExam(examId) : resultService.getAllResults();
        return ResponseEntity.ok(ApiResponse.ok("Results retrieved successfully", results));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Result>> getResultById(@PathVariable Long id) {
        return resultService.getResultById(id)
                .map(r -> ResponseEntity.ok(ApiResponse.ok(r)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/marksheet")
    public ResponseEntity<ApiResponse<MarksheetDTO>> getDigitalMarksheet(
            @RequestParam Long studentId,
            @RequestParam Long examId) {
        MarksheetDTO marksheet = resultService.generateMarksheet(studentId, examId);
        return ResponseEntity.ok(ApiResponse.ok("Digital Marksheet generated successfully", marksheet));
    }
}
