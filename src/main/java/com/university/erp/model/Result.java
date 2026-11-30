package com.university.erp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "results", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_id", "examination_id"})
})
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student is required")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @NotNull(message = "Examination is required")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "examination_id", nullable = false)
    private Examination examination;

    @Column(name = "total_marks_obtained", nullable = false)
    private Double totalMarksObtained = 0.0;

    @Column(name = "total_max_marks", nullable = false)
    private Double totalMaxMarks = 0.0;

    @Column(name = "overall_percentage", nullable = false)
    private Double overallPercentage = 0.0;

    @Column(name = "overall_grade", nullable = false, length = 10)
    private String overallGrade = "F";

    @Column(name = "result_status", nullable = false, length = 20)
    private String resultStatus = "PENDING"; // PASS, FAIL, WITHHELD

    @Column(nullable = false)
    private Double sgpa = 0.0;

    @Column(name = "declaration_date")
    private LocalDate declarationDate = LocalDate.now();

    public Result() {
    }

    public Result(Student student, Examination examination, Double totalMarksObtained,
                  Double totalMaxMarks, Double overallPercentage, String overallGrade,
                  String resultStatus, Double sgpa, LocalDate declarationDate) {
        this.student = student;
        this.examination = examination;
        this.totalMarksObtained = totalMarksObtained;
        this.totalMaxMarks = totalMaxMarks;
        this.overallPercentage = overallPercentage;
        this.overallGrade = overallGrade;
        this.resultStatus = resultStatus;
        this.sgpa = sgpa;
        this.declarationDate = declarationDate != null ? declarationDate : LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Examination getExamination() {
        return examination;
    }

    public void setExamination(Examination examination) {
        this.examination = examination;
    }

    public Double getTotalMarksObtained() {
        return totalMarksObtained;
    }

    public void setTotalMarksObtained(Double totalMarksObtained) {
        this.totalMarksObtained = totalMarksObtained;
    }

    public Double getTotalMaxMarks() {
        return totalMaxMarks;
    }

    public void setTotalMaxMarks(Double totalMaxMarks) {
        this.totalMaxMarks = totalMaxMarks;
    }

    public Double getOverallPercentage() {
        return overallPercentage;
    }

    public void setOverallPercentage(Double overallPercentage) {
        this.overallPercentage = overallPercentage;
    }

    public String getOverallGrade() {
        return overallGrade;
    }

    public void setOverallGrade(String overallGrade) {
        this.overallGrade = overallGrade;
    }

    public String getResultStatus() {
        return resultStatus;
    }

    public void setResultStatus(String resultStatus) {
        this.resultStatus = resultStatus;
    }

    public Double getSgpa() {
        return sgpa;
    }

    public void setSgpa(Double sgpa) {
        this.sgpa = sgpa;
    }

    public LocalDate getDeclarationDate() {
        return declarationDate;
    }

    public void setDeclarationDate(LocalDate declarationDate) {
        this.declarationDate = declarationDate;
    }
}
