package com.university.erp.dto;

import java.time.LocalDate;
import java.util.List;

public class MarksheetDTO {
    private String institutionName = "APEX INSTITUTE OF TECHNOLOGY & SCIENCE";
    private String institutionSubHeader = "Accredited 'A++' Grade by NAAC | Approved by AICTE & UGC";
    private String institutionAddress = "Apex Knowledge Campus, Innovation Boulevard, Silicon Valley 560100";
    private String logoUrl = "/img/university-logo.png";

    // Student Information
    private Long studentId;
    private String usn;
    private String studentName;
    private String departmentName;
    private String departmentCode;
    private Integer semester;
    private String academicYear;
    private String email;
    private String phone;

    // Examination Details
    private Long examId;
    private String examName;
    private String examCode;

    // Marks List
    private List<SubjectMarkItem> subjectMarks;

    // Aggregates
    private double totalMarksObtained;
    private double totalMaxMarks;
    private double overallPercentage;
    private String overallGrade;
    private String resultStatus;
    private double sgpa;
    private LocalDate declarationDate;

    public static class SubjectMarkItem {
        private Long marksId;
        private Long subjectId;
        private String subjectCode;
        private String subjectName;
        private int credits;
        private int maxInternalMarks;
        private int maxExternalMarks;
        private int maxTotalMarks;
        private double internalMarks;
        private double externalMarks;
        private double totalMarks;
        private double percentage;
        private String grade;
        private String status;

        public SubjectMarkItem() {}

        public Long getMarksId() { return marksId; }
        public void setMarksId(Long marksId) { this.marksId = marksId; }
        public Long getSubjectId() { return subjectId; }
        public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
        public String getSubjectCode() { return subjectCode; }
        public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
        public String getSubjectName() { return subjectName; }
        public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
        public int getCredits() { return credits; }
        public void setCredits(int credits) { this.credits = credits; }
        public int getMaxInternalMarks() { return maxInternalMarks; }
        public void setMaxInternalMarks(int maxInternalMarks) { this.maxInternalMarks = maxInternalMarks; }
        public int getMaxExternalMarks() { return maxExternalMarks; }
        public void setMaxExternalMarks(int maxExternalMarks) { this.maxExternalMarks = maxExternalMarks; }
        public int getMaxTotalMarks() { return maxTotalMarks; }
        public void setMaxTotalMarks(int maxTotalMarks) { this.maxTotalMarks = maxTotalMarks; }
        public double getInternalMarks() { return internalMarks; }
        public void setInternalMarks(double internalMarks) { this.internalMarks = internalMarks; }
        public double getExternalMarks() { return externalMarks; }
        public void setExternalMarks(double externalMarks) { this.externalMarks = externalMarks; }
        public double getTotalMarks() { return totalMarks; }
        public void setTotalMarks(double totalMarks) { this.totalMarks = totalMarks; }
        public double getPercentage() { return percentage; }
        public void setPercentage(double percentage) { this.percentage = percentage; }
        public String getGrade() { return grade; }
        public void setGrade(String grade) { this.grade = grade; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    public MarksheetDTO() {}

    public String getInstitutionName() { return institutionName; }
    public void setInstitutionName(String institutionName) { this.institutionName = institutionName; }
    public String getInstitutionSubHeader() { return institutionSubHeader; }
    public void setInstitutionSubHeader(String institutionSubHeader) { this.institutionSubHeader = institutionSubHeader; }
    public String getInstitutionAddress() { return institutionAddress; }
    public void setInstitutionAddress(String institutionAddress) { this.institutionAddress = institutionAddress; }
    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
    public String getDepartmentCode() { return departmentCode; }
    public void setDepartmentCode(String departmentCode) { this.departmentCode = departmentCode; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Long getExamId() { return examId; }
    public void setExamId(Long examId) { this.examId = examId; }
    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }
    public String getExamCode() { return examCode; }
    public void setExamCode(String examCode) { this.examCode = examCode; }

    public List<SubjectMarkItem> getSubjectMarks() { return subjectMarks; }
    public void setSubjectMarks(List<SubjectMarkItem> subjectMarks) { this.subjectMarks = subjectMarks; }

    public double getTotalMarksObtained() { return totalMarksObtained; }
    public void setTotalMarksObtained(double totalMarksObtained) { this.totalMarksObtained = totalMarksObtained; }
    public double getTotalMaxMarks() { return totalMaxMarks; }
    public void setTotalMaxMarks(double totalMaxMarks) { this.totalMaxMarks = totalMaxMarks; }
    public double getOverallPercentage() { return overallPercentage; }
    public void setOverallPercentage(double overallPercentage) { this.overallPercentage = overallPercentage; }
    public String getOverallGrade() { return overallGrade; }
    public void setOverallGrade(String overallGrade) { this.overallGrade = overallGrade; }
    public String getResultStatus() { return resultStatus; }
    public void setResultStatus(String resultStatus) { this.resultStatus = resultStatus; }
    public double getSgpa() { return sgpa; }
    public void setSgpa(double sgpa) { this.sgpa = sgpa; }
    public LocalDate getDeclarationDate() { return declarationDate; }
    public void setDeclarationDate(LocalDate declarationDate) { this.declarationDate = declarationDate; }
}
