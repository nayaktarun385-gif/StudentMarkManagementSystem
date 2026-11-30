package com.university.erp.dto;

import com.university.erp.model.Result;
import com.university.erp.model.Student;

import java.util.List;
import java.util.Map;

public class DashboardStatsDTO {
    private long totalStudents;
    private long totalTeachers;
    private long totalDepartments;
    private long totalSubjects;
    private long totalExaminations;
    private double averageMarks;
    private double passPercentage;
    private double failPercentage;

    // Chart Data
    private Map<String, Object> performanceLineChart;
    private Map<String, Object> subjectMarksBarChart;
    private Map<String, Object> passFailDoughnutChart;

    // Recent activities
    private List<Student> recentStudents;
    private List<Result> recentResults;

    public DashboardStatsDTO() {
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalTeachers() {
        return totalTeachers;
    }

    public void setTotalTeachers(long totalTeachers) {
        this.totalTeachers = totalTeachers;
    }

    public long getTotalDepartments() {
        return totalDepartments;
    }

    public void setTotalDepartments(long totalDepartments) {
        this.totalDepartments = totalDepartments;
    }

    public long getTotalSubjects() {
        return totalSubjects;
    }

    public void setTotalSubjects(long totalSubjects) {
        this.totalSubjects = totalSubjects;
    }

    public long getTotalExaminations() {
        return totalExaminations;
    }

    public void setTotalExaminations(long totalExaminations) {
        this.totalExaminations = totalExaminations;
    }

    public double getAverageMarks() {
        return averageMarks;
    }

    public void setAverageMarks(double averageMarks) {
        this.averageMarks = averageMarks;
    }

    public double getPassPercentage() {
        return passPercentage;
    }

    public void setPassPercentage(double passPercentage) {
        this.passPercentage = passPercentage;
    }

    public double getFailPercentage() {
        return failPercentage;
    }

    public void setFailPercentage(double failPercentage) {
        this.failPercentage = failPercentage;
    }

    public Map<String, Object> getPerformanceLineChart() {
        return performanceLineChart;
    }

    public void setPerformanceLineChart(Map<String, Object> performanceLineChart) {
        this.performanceLineChart = performanceLineChart;
    }

    public Map<String, Object> getSubjectMarksBarChart() {
        return subjectMarksBarChart;
    }

    public void setSubjectMarksBarChart(Map<String, Object> subjectMarksBarChart) {
        this.subjectMarksBarChart = subjectMarksBarChart;
    }

    public Map<String, Object> getPassFailDoughnutChart() {
        return passFailDoughnutChart;
    }

    public void setPassFailDoughnutChart(Map<String, Object> passFailDoughnutChart) {
        this.passFailDoughnutChart = passFailDoughnutChart;
    }

    public List<Student> getRecentStudents() {
        return recentStudents;
    }

    public void setRecentStudents(List<Student> recentStudents) {
        this.recentStudents = recentStudents;
    }

    public List<Result> getRecentResults() {
        return recentResults;
    }

    public void setRecentResults(List<Result> recentResults) {
        this.recentResults = recentResults;
    }
}
