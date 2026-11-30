package com.university.erp.repository;

import com.university.erp.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsn(String usn);
    Optional<Student> findByEmail(String email);
    boolean existsByUsn(String usn);
    boolean existsByEmail(String email);

    List<Student> findByDepartmentId(Long departmentId);
    List<Student> findBySemester(Integer semester);
    List<Student> findByDepartmentIdAndSemester(Long departmentId, Integer semester);

    @Query("SELECT s FROM Student s WHERE " +
           "(:deptId IS NULL OR s.department.id = :deptId) AND " +
           "(:semester IS NULL OR s.semester = :semester) AND " +
           "(:keyword IS NULL OR LOWER(s.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(s.usn) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Student> filterStudents(@Param("deptId") Long deptId,
                                 @Param("semester") Integer semester,
                                 @Param("keyword") String keyword,
                                 Pageable pageable);
}
