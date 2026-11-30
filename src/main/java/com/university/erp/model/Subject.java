package com.university.erp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Subject code is required")
    @Column(name = "subject_code", nullable = false, unique = true, length = 20)
    private String subjectCode;

    @NotBlank(message = "Subject name is required")
    @Column(name = "subject_name", nullable = false, length = 150)
    private String subjectName;

    @NotNull(message = "Department is required")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @NotNull(message = "Semester is required")
    @Column(nullable = false)
    private Integer semester;

    @Column(nullable = false)
    private Integer credits = 4;

    @Column(name = "max_internal_marks", nullable = false)
    private Integer maxInternalMarks = 40;

    @Column(name = "max_external_marks", nullable = false)
    private Integer maxExternalMarks = 60;

    @Column(name = "passing_marks", nullable = false)
    private Integer passingMarks = 40;

    public Subject() {
    }

    public Subject(String subjectCode, String subjectName, Department department, Integer semester,
                   Integer credits, Integer maxInternalMarks, Integer maxExternalMarks, Integer passingMarks) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.department = department;
        this.semester = semester;
        this.credits = credits != null ? credits : 4;
        this.maxInternalMarks = maxInternalMarks != null ? maxInternalMarks : 40;
        this.maxExternalMarks = maxExternalMarks != null ? maxExternalMarks : 60;
        this.passingMarks = passingMarks != null ? passingMarks : 40;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public Integer getMaxInternalMarks() {
        return maxInternalMarks;
    }

    public void setMaxInternalMarks(Integer maxInternalMarks) {
        this.maxInternalMarks = maxInternalMarks;
    }

    public Integer getMaxExternalMarks() {
        return maxExternalMarks;
    }

    public void setMaxExternalMarks(Integer maxExternalMarks) {
        this.maxExternalMarks = maxExternalMarks;
    }

    public Integer getPassingMarks() {
        return passingMarks;
    }

    public void setPassingMarks(Integer passingMarks) {
        this.passingMarks = passingMarks;
    }
}
