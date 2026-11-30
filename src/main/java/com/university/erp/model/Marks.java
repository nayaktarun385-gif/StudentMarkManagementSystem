package com.university.erp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "marks", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_id", "subject_id", "examination_id"})
})
public class Marks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student is required")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @NotNull(message = "Subject is required")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @NotNull(message = "Examination is required")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "examination_id", nullable = false)
    private Examination examination;

    @Column(name = "internal_marks", nullable = false)
    private Double internalMarks = 0.0;

    @Column(name = "external_marks", nullable = false)
    private Double externalMarks = 0.0;

    @Column(name = "total_marks", nullable = false)
    private Double totalMarks = 0.0;

    @Column(nullable = false)
    private Double percentage = 0.0;

    @Column(nullable = false, length = 10)
    private String grade = "F";

    @Column(nullable = false, length = 20)
    private String status = "PENDING"; // PASS, FAIL, PENDING

    public Marks() {
    }

    public Marks(Student student, Subject subject, Examination examination, Double internalMarks, Double externalMarks) {
        this.student = student;
        this.subject = subject;
        this.examination = examination;
        this.internalMarks = internalMarks != null ? internalMarks : 0.0;
        this.externalMarks = externalMarks != null ? externalMarks : 0.0;
        calculateTotalAndGrade();
    }

    @PrePersist
    @PreUpdate
    public void calculateTotalAndGrade() {
        double safeInternal = this.internalMarks != null ? this.internalMarks : 0.0;
        double safeExternal = this.externalMarks != null ? this.externalMarks : 0.0;
        this.totalMarks = Math.round((safeInternal + safeExternal) * 10.0) / 10.0;

        double maxTotal = 100.0;
        if (this.subject != null) {
            int maxInt = this.subject.getMaxInternalMarks() != null ? this.subject.getMaxInternalMarks() : 40;
            int maxExt = this.subject.getMaxExternalMarks() != null ? this.subject.getMaxExternalMarks() : 60;
            maxTotal = maxInt + maxExt;
        }

        if (maxTotal > 0) {
            this.percentage = Math.round(((this.totalMarks / maxTotal) * 100.0) * 10.0) / 10.0;
        } else {
            this.percentage = this.totalMarks;
        }

        int passingMarks = 40;
        if (this.subject != null && this.subject.getPassingMarks() != null) {
            passingMarks = this.subject.getPassingMarks();
        }

        if (this.totalMarks >= passingMarks) {
            this.status = "PASS";
            if (this.percentage >= 90) {
                this.grade = "A+";
            } else if (this.percentage >= 80) {
                this.grade = "A";
            } else if (this.percentage >= 70) {
                this.grade = "B+";
            } else if (this.percentage >= 60) {
                this.grade = "B";
            } else if (this.percentage >= 50) {
                this.grade = "C";
            } else {
                this.grade = "P";
            }
        } else {
            this.status = "FAIL";
            this.grade = "F";
        }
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

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Examination getExamination() {
        return examination;
    }

    public void setExamination(Examination examination) {
        this.examination = examination;
    }

    public Double getInternalMarks() {
        return internalMarks;
    }

    public void setInternalMarks(Double internalMarks) {
        this.internalMarks = internalMarks;
    }

    public Double getExternalMarks() {
        return externalMarks;
    }

    public void setExternalMarks(Double externalMarks) {
        this.externalMarks = externalMarks;
    }

    public Double getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Double totalMarks) {
        this.totalMarks = totalMarks;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
