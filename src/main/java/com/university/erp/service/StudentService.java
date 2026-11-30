package com.university.erp.service;

import com.university.erp.model.Department;
import com.university.erp.model.Student;
import com.university.erp.repository.DepartmentRepository;
import com.university.erp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByUsn(String usn) {
        return studentRepository.findByUsn(usn);
    }

    public Page<Student> getStudentsPagedAndFiltered(Long deptId, Integer semester, String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        String cleanKeyword = (keyword != null && !keyword.trim().isEmpty()) ? keyword.trim() : null;
        return studentRepository.filterStudents(deptId, semester, cleanKeyword, pageable);
    }

    public Student saveStudent(Student student) {
        // Enforce auto-increment ID generation: New record must not specify ID
        student.setId(null);

        // USN Business Key Validation
        if (student.getUsn() == null || student.getUsn().trim().isEmpty()) {
            throw new IllegalArgumentException("Student USN is required!");
        }
        String formattedUsn = student.getUsn().trim().toUpperCase();
        if (studentRepository.existsByUsn(formattedUsn)) {
            throw new IllegalArgumentException("Student with USN '" + formattedUsn + "' already exists in the system!");
        }
        student.setUsn(formattedUsn);

        // Email Unique Validation
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Student with email '" + student.getEmail() + "' already exists!");
        }

        // Attach Managed Department Entity
        if (student.getDepartment() != null && student.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(student.getDepartment().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Department not found with ID: " + student.getDepartment().getId()));
            student.setDepartment(dept);
        } else {
            throw new IllegalArgumentException("A valid department must be selected!");
        }

        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student updated) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));

        String formattedUsn = updated.getUsn().trim().toUpperCase();
        if (!existing.getUsn().equalsIgnoreCase(formattedUsn) && studentRepository.existsByUsn(formattedUsn)) {
            throw new IllegalArgumentException("USN '" + formattedUsn + "' is already assigned to another student!");
        }

        if (!existing.getEmail().equalsIgnoreCase(updated.getEmail()) && studentRepository.existsByEmail(updated.getEmail())) {
            throw new IllegalArgumentException("Email '" + updated.getEmail() + "' is already in use by another student!");
        }

        if (updated.getDepartment() != null && updated.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(updated.getDepartment().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Department not found with ID: " + updated.getDepartment().getId()));
            existing.setDepartment(dept);
        }

        existing.setUsn(formattedUsn);
        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setSemester(updated.getSemester());
        existing.setAcademicYear(updated.getAcademicYear());
        existing.setGender(updated.getGender());
        existing.setDateOfBirth(updated.getDateOfBirth());
        existing.setAddress(updated.getAddress());
        existing.setStatus(updated.getStatus());

        return studentRepository.save(existing);
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with ID: " + id);
        }
        studentRepository.deleteById(id);
    }

    public boolean isUsnAvailable(String usn, Long excludeStudentId) {
        if (usn == null || usn.trim().isEmpty()) return false;
        Optional<Student> existing = studentRepository.findByUsn(usn.trim().toUpperCase());
        if (existing.isEmpty()) return true;
        return excludeStudentId != null && existing.get().getId().equals(excludeStudentId);
    }
}
