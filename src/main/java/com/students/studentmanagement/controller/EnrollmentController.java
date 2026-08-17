package com.students.studentmanagement.controller;

import com.students.studentmanagement.dto.EnrollmentDTO;
import com.students.studentmanagement.dto.EnrollmentSummaryDTO;
import com.students.studentmanagement.service.CourseService;
import com.students.studentmanagement.service.EnrollmentService;
import com.students.studentmanagement.service.StudentService;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping({"/enrollments", "/enroll-course"})
public class EnrollmentController {

    private static final Logger log =
            LoggerFactory.getLogger(EnrollmentController.class);

    private final CourseService courseService;
    private final StudentService studentService;
    private final EnrollmentService enrollmentService;

    public EnrollmentController(
            CourseService courseService,
            StudentService studentService,
            EnrollmentService enrollmentService) {

        this.courseService = courseService;
        this.studentService = studentService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping({"", "/showEnroll"})
    public String showEnroll(Model model) {

        log.info("Get /enrollments/showEnroll - showing enrollment page.");

        model.addAttribute("enrollmentDto", new EnrollmentDTO());

        model.addAttribute(
                "courses",
                courseService.getAllCourses()
        );

        model.addAttribute(
                "studentList",
                studentService.getAllStudents()
        );

        return "enroll-course";
    }

    @GetMapping("/enrollmentList")
    public String enrollmentList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            Model model,
            @RequestParam(value = "message", required = false) String message) {

        log.info("Get /enrollmentList - showing enrolled student list page");

        Page<EnrollmentSummaryDTO> students =
                enrollmentService.getEnrolledStudents(page, size);

        model.addAttribute("enrolledStudents", students);
        model.addAttribute("message", message);

        return "enrolled-students";
    }

    @PostMapping("/enrollCourse")
    public String enrollCourse(
            @Valid @ModelAttribute("enrollmentDto")
            EnrollmentDTO enrollmentDTO,

            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        log.info("Post /enrollments/enrollCourse - enrollment request received.");

        if (bindingResult.hasErrors()) {

            model.addAttribute(
                    "courses",
                    courseService.getAllCourses()
            );

            model.addAttribute(
                    "studentList",
                    studentService.getAllStudents()
            );

            return "enroll-course";
        }

        enrollmentService.enrollStudentToCourses(enrollmentDTO);

        redirectAttributes.addAttribute(
                "message",
                "Enrollment successfully!!"
        );

        log.info(
                "Post /enrollments/enrollCourse - Enrollment successfully."
        );

        return "redirect:/enrollments/enrollmentList";
    }

    @GetMapping("/getStudentEnrollmentDetails/{id}")
    public String getStudentEnrollmentDetails(
            @PathVariable Long id,
            Model model,
            @RequestParam(defaultValue = "enrollments") String source) {

        EnrollmentSummaryDTO enrollmentSummaryDTO =
                enrollmentService.findEnrolledStudentCourseDetails(id);

        model.addAttribute(
                "enrollmentSummaryDTO",
                enrollmentSummaryDTO
        );

        model.addAttribute("source", source);

        return "enrollment-details";
    }
}