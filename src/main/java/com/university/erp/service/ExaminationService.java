package com.university.erp.service;

import com.university.erp.model.Examination;
import com.university.erp.repository.ExaminationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ExaminationService {

    private final ExaminationRepository examinationRepository;

    @Autowired
    public ExaminationService(ExaminationRepository examinationRepository) {
        this.examinationRepository = examinationRepository;
    }

    public List<Examination> getAllExaminations() {
        return examinationRepository.findAll();
    }

    public Optional<Examination> getExaminationById(Long id) {
        return examinationRepository.findById(id);
    }

    public Examination saveExamination(Examination examination) {
        examination.setId(null); // Auto-increment

        String code = examination.getExamCode().trim().toUpperCase();
        if (examinationRepository.existsByExamCode(code)) {
            throw new IllegalArgumentException("Exam code '" + code + "' already exists!");
        }
        examination.setExamCode(code);
        return examinationRepository.save(examination);
    }

    public Examination updateExamination(Long id, Examination updated) {
        Examination existing = examinationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Examination not found with ID: " + id));

        String code = updated.getExamCode().trim().toUpperCase();
        if (!existing.getExamCode().equalsIgnoreCase(code) && examinationRepository.existsByExamCode(code)) {
            throw new IllegalArgumentException("Exam code '" + code + "' is already in use!");
        }

        existing.setExamCode(code);
        existing.setExamName(updated.getExamName());
        existing.setAcademicYear(updated.getAcademicYear());
        existing.setSemester(updated.getSemester());
        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        existing.setStatus(updated.getStatus());

        return examinationRepository.save(existing);
    }

    public void deleteExamination(Long id) {
        if (!examinationRepository.existsById(id)) {
            throw new IllegalArgumentException("Examination not found with ID: " + id);
        }
        examinationRepository.deleteById(id);
    }
}
