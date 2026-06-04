package com.pucollege.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.dto.DashboardResponse;
import com.pucollege.repository.*;

@Service
public class DashboardService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private ClassRoomRepository classRoomRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private FeePaymentRepository feePaymentRepository;

    public DashboardResponse getDashboardData() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalStudents(studentRepository.count());
        response.setTotalTeachers(teacherRepository.count());
        response.setTotalSubjects(subjectRepository.count());
        response.setTotalClasses(classRoomRepository.count());
        response.setTotalAttendanceRecords(attendanceRepository.count());
        response.setTotalFeePayments(feePaymentRepository.count());

        return response;
    }
}