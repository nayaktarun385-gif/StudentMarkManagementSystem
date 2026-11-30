package com.university.erp.service;

import com.university.erp.model.Department;
import com.university.erp.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    public Department saveDepartment(Department department) {
        // Enforce auto-increment ID generation: when creating, ID must be null
        if (department.getId() != null && department.getId() <= 0) {
            department.setId(null);
        }
        if (department.getId() == null && departmentRepository.existsByDepartmentCode(department.getDepartmentCode())) {
            throw new IllegalArgumentException("Department with code " + department.getDepartmentCode() + " already exists!");
        }
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department updated) {
        Department existing = departmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Department not found with ID: " + id));

        if (!existing.getDepartmentCode().equalsIgnoreCase(updated.getDepartmentCode()) &&
                departmentRepository.existsByDepartmentCode(updated.getDepartmentCode())) {
            throw new IllegalArgumentException("Department code " + updated.getDepartmentCode() + " is already taken!");
        }

        existing.setDepartmentCode(updated.getDepartmentCode());
        existing.setName(updated.getName());
        existing.setHodName(updated.getHodName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setBuilding(updated.getBuilding());
        return departmentRepository.save(existing);
    }

    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new IllegalArgumentException("Department not found with ID: " + id);
        }
        departmentRepository.deleteById(id);
    }
}
