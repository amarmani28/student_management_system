package com.students.studentmanagement.controller;

import com.students.studentmanagement.dto.DashboardStatsDTO;
import com.students.studentmanagement.service.DashboardService;
import com.students.studentmanagement.service.EnrollmentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final EnrollmentService enrollmentService;
    private final DashboardService dashboardService;

    public DashboardController(
            EnrollmentService enrollmentService,
            DashboardService dashboardService) {

        this.enrollmentService = enrollmentService;
        this.dashboardService = dashboardService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        DashboardStatsDTO stats =
                dashboardService.getDashboardStats();

        model.addAttribute("totalStudents",
                stats.getTotalStudents());

        model.addAttribute("totalCourses",
                stats.getTotalCourses());

        model.addAttribute("topCourse",
                stats.getTopPerformingCourse());

        model.addAttribute("enrolledThisMonth",
                stats.getStudentsEnrolledThisMonth());

        model.addAttribute("recentStudents",
                enrollmentService.getRecentlyEnrolledStudents());

        return "dashboard";
    }
}