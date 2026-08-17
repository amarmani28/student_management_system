package com.students.studentmanagement.service;

import java.util.List;

import com.students.studentmanagement.dto.EnrollmentDTO;
import com.students.studentmanagement.dto.EnrollmentSummaryDTO;
import org.springframework.data.domain.Page;
public interface EnrollmentService {

    void enrollStudentToCourses(EnrollmentDTO enrollmentDTO);

    Page<EnrollmentSummaryDTO> getEnrolledStudents(int page, int size);

    EnrollmentSummaryDTO findEnrolledStudentCourseDetails(Long studentId);

    List<EnrollmentSummaryDTO> getRecentlyEnrolledStudents();

}
