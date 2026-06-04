package com.pucollege.dto;

public class DashboardResponse {

    private Long totalStudents;
    private Long totalTeachers;
    private Long totalSubjects;
    private Long totalClasses;
    private Long totalAttendanceRecords;
    private Long totalFeePayments;

    public DashboardResponse() {
    }

    public Long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(Long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public Long getTotalTeachers() {
        return totalTeachers;
    }

    public void setTotalTeachers(Long totalTeachers) {
        this.totalTeachers = totalTeachers;
    }

    public Long getTotalSubjects() {
        return totalSubjects;
    }

    public void setTotalSubjects(Long totalSubjects) {
        this.totalSubjects = totalSubjects;
    }

    public Long getTotalClasses() {
        return totalClasses;
    }

    public void setTotalClasses(Long totalClasses) {
        this.totalClasses = totalClasses;
    }

    public Long getTotalAttendanceRecords() {
        return totalAttendanceRecords;
    }

    public void setTotalAttendanceRecords(Long totalAttendanceRecords) {
        this.totalAttendanceRecords = totalAttendanceRecords;
    }

    public Long getTotalFeePayments() {
        return totalFeePayments;
    }

    public void setTotalFeePayments(Long totalFeePayments) {
        this.totalFeePayments = totalFeePayments;
    }
}