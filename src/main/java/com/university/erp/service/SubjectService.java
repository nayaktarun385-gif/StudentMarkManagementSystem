package com.university.erp.service;

import com.university.erp.model.Department;
import com.university.erp.model.Subject;
import com.university.erp.repository.DepartmentRepository;
import com.university.erp.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public SubjectService(SubjectRepository subjectRepository, DepartmentRepository departmentRepository) {
        this.subjectRepository = subjectRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Optional<Subject> getSubjectById(Long id) {
        return subjectRepository.findById(id);
    }

    public List<Subject> getSubjectsByDepartmentAndSemester(Long deptId, Integer semester) {
        if (deptId != null && semester != null) {
            return subjectRepository.findByDepartmentIdAndSemester(deptId, semester);
        } else if (deptId != null) {
            return subjectRepository.findByDepartmentId(deptId);
        } else if (semester != null) {
            return subjectRepository.findBySemester(semester);
        }
        return subjectRepository.findAll();
    }

    public Subject saveSubject(Subject subject) {
        subject.setId(null); // Ensure auto-increment

        String code = subject.getSubjectCode().trim().toUpperCase();
        if (subjectRepository.existsBySubjectCode(code)) {
            throw new IllegalArgumentException("Subject code '" + code + "' already exists!");
        }
        subject.setSubjectCode(code);

        if (subject.getDepartment() != null && subject.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(subject.getDepartment().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Department not found with ID: " + subject.getDepartment().getId()));
            subject.setDepartment(dept);
        }
        return subjectRepository.save(subject);
    }

    public Subject updateSubject(Long id, Subject updated) {
        Subject existing = subjectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Subject not found with ID: " + id));

        String code = updated.getSubjectCode().trim().toUpperCase();
        if (!existing.getSubjectCode().equalsIgnoreCase(code) && subjectRepository.existsBySubjectCode(code)) {
            throw new IllegalArgumentException("Subject code '" + code + "' is already in use!");
        }

        if (updated.getDepartment() != null && updated.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(updated.getDepartment().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Department not found with ID: " + updated.getDepartment().getId()));
            existing.setDepartment(dept);
        }

        existing.setSubjectCode(code);
        existing.setSubjectName(updated.getSubjectName());
        existing.setSemester(updated.getSemester());
        existing.setCredits(updated.getCredits());
        existing.setMaxInternalMarks(updated.getMaxInternalMarks());
        existing.setMaxExternalMarks(updated.getMaxExternalMarks());
        existing.setPassingMarks(updated.getPassingMarks());

        return subjectRepository.save(existing);
    }

    public void deleteSubject(Long id) {
        if (!subjectRepository.existsById(id)) {
            throw new IllegalArgumentException("Subject not found with ID: " + id);
        }
        subjectRepository.deleteById(id);
    }
}
