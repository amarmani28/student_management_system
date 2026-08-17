package com.students.studentmanagement.controller;

import com.students.studentmanagement.dto.StudentDTO;
import com.students.studentmanagement.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(
            StudentService studentService) {

        this.studentService = studentService;
    }

    @GetMapping("/new")
    public String showCreateStudent(
            Model model) {

        model.addAttribute(
                "studentDto",
                new StudentDTO()
        );

        return "add-student";
    }

    @GetMapping({"", "/list"})
    public String listStudent(
            @RequestParam(
                    defaultValue = "0"
            ) int page,

            @RequestParam(
                    defaultValue = "3"
            ) int size,

            Model model) {

        Page<StudentDTO> students =
                studentService.getStudents(
                        page,
                        size
                );

        model.addAttribute(
                "students",
                students
        );

        model.addAttribute(
                "currentPage",
                page
        );

        model.addAttribute(
                "pageSize",
                size
        );

        model.addAttribute(
                "totalPages",
                students.getTotalPages()
        );

        return "students";
    }

    @PostMapping("/save")
    public String createStudent(
            @Valid
            @ModelAttribute("studentDto")
            StudentDTO studentDTO,

            BindingResult bindingResult,

            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "add-student";
        }

        if (studentService.existsByEmailIgnoreCase(
                studentDTO.getEmail())) {

            bindingResult.rejectValue(
                    "email",
                    null,
                    "Email must be unique"
            );

            return "add-student";
        }

        studentService.createStudent(
                studentDTO
        );

        redirectAttributes.addFlashAttribute(
                "message",
                "Student is added successfully!!"
        );

        return "redirect:/students/list";
    }

    @GetMapping("/{id}")
    public String getStudentById(
            @PathVariable Long id,
            Model model) {

        StudentDTO student =
                studentService.getStudentById(id);

        model.addAttribute(
                "student",
                student
        );

        return "view-student";
    }

    @GetMapping("/{id}/edit")
    public String editStudent(
            @PathVariable Long id,
            Model model) {

        StudentDTO student =
                studentService.getStudentById(id);

        model.addAttribute(
                "studentDto",
                student
        );

        return "edit-student";
    }

    @PostMapping("/{id}/update")
    public String updateStudent(
            @PathVariable Long id,

            @Valid
            @ModelAttribute("studentDto")
            StudentDTO studentDTO,

            BindingResult bindingResult,

            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "edit-student";
        }

        if (studentService
                .existsByEmailIgnoreCaseAndIdNot(
                        studentDTO.getEmail(),
                        id)) {

            bindingResult.rejectValue(
                    "email",
                    null,
                    "Email must be unique"
            );

            return "edit-student";
        }

        studentService.updateStudent(
                id,
                studentDTO
        );

        redirectAttributes.addFlashAttribute(
                "message",
                "Student is updated successfully!!"
        );

        return "redirect:/students/list";
    }
    @GetMapping("/{id}/delete")
    public String deleteStudent(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        studentService.deleteStudent(id);

        redirectAttributes.addFlashAttribute(
                "message",
                "Student is deleted successfully!!"
        );

        return "redirect:/students/list";
    }
}