package com.university.erp.service;

import com.university.erp.model.Department;
import com.university.erp.model.Teacher;
import com.university.erp.repository.DepartmentRepository;
import com.university.erp.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public TeacherService(TeacherRepository teacherRepository, DepartmentRepository departmentRepository) {
        this.teacherRepository = teacherRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    public List<Teacher> getTeachersByDepartment(Long deptId) {
        return teacherRepository.findByDepartmentId(deptId);
    }

    public Teacher saveTeacher(Teacher teacher) {
        if (teacher.getId() != null && teacher.getId() <= 0) {
            teacher.setId(null);
        }
        if (teacher.getId() == null) {
            if (teacherRepository.existsByEmployeeCode(teacher.getEmployeeCode())) {
                throw new IllegalArgumentException("Teacher with Employee Code " + teacher.getEmployeeCode() + " already exists!");
            }
            if (teacherRepository.existsByEmail(teacher.getEmail())) {
                throw new IllegalArgumentException("Teacher with email " + teacher.getEmail() + " already exists!");
            }
        }

        if (teacher.getDepartment() != null && teacher.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(teacher.getDepartment().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Department not found with ID: " + teacher.getDepartment().getId()));
            teacher.setDepartment(dept);
        }
        return teacherRepository.save(teacher);
    }

    public Teacher updateTeacher(Long id, Teacher updated) {
        Teacher existing = teacherRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found with ID: " + id));

        if (!existing.getEmployeeCode().equalsIgnoreCase(updated.getEmployeeCode()) &&
                teacherRepository.existsByEmployeeCode(updated.getEmployeeCode())) {
            throw new IllegalArgumentException("Employee Code " + updated.getEmployeeCode() + " is already in use!");
        }

        if (!existing.getEmail().equalsIgnoreCase(updated.getEmail()) &&
                teacherRepository.existsByEmail(updated.getEmail())) {
            throw new IllegalArgumentException("Email " + updated.getEmail() + " is already in use!");
        }

        if (updated.getDepartment() != null && updated.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(updated.getDepartment().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Department not found with ID: " + updated.getDepartment().getId()));
            existing.setDepartment(dept);
        }

        existing.setEmployeeCode(updated.getEmployeeCode());
        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setDesignation(updated.getDesignation());
        existing.setQualification(updated.getQualification());
        existing.setExperienceYears(updated.getExperienceYears());
        existing.setJoiningDate(updated.getJoiningDate());
        existing.setStatus(updated.getStatus());
        return teacherRepository.save(existing);
    }

    public void deleteTeacher(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new IllegalArgumentException("Teacher not found with ID: " + id);
        }
        teacherRepository.deleteById(id);
    }
}
