package com.university.erp.repository;

import com.university.erp.model.Marks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Long> {
    List<Marks> findByStudentId(Long studentId);
    List<Marks> findByExaminationId(Long examinationId);
    List<Marks> findBySubjectId(Long subjectId);
    List<Marks> findByStudentIdAndExaminationId(Long studentId, Long examinationId);
    Optional<Marks> findByStudentIdAndSubjectIdAndExaminationId(Long studentId, Long subjectId, Long examinationId);
}
