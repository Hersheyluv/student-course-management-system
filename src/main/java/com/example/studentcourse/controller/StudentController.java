package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Student;
import com.example.studentcourse.service.CourseService;
import com.example.studentcourse.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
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
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentService.findAll());
        return "students/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseService.findAll());
        return "students/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("student") Student student,
                         BindingResult bindingResult,
                         @RequestParam(required = false) Long courseId,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        restoreSelectedCourse(student, courseId);
        if (courseId == null) {
            bindingResult.rejectValue("course", "required", "Course is required.");
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("courses", courseService.findAll());
            return "students/form";
        }
        try {
            studentService.save(student, courseId);
            redirectAttributes.addFlashAttribute("successMessage", "Student created successfully.");
            return "redirect:/students";
        } catch (DataIntegrityViolationException ex) {
            bindingResult.rejectValue("email", "duplicate", "Email address must be unique.");
            model.addAttribute("courses", courseService.findAll());
            return "students/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.findById(id));
        model.addAttribute("courses", courseService.findAll());
        return "students/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("student") Student student,
                         BindingResult bindingResult,
                         @RequestParam(required = false) Long courseId,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        student.setId(id);
        restoreSelectedCourse(student, courseId);
        if (courseId == null) {
            bindingResult.rejectValue("course", "required", "Course is required.");
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("courses", courseService.findAll());
            return "students/form";
        }
        try {
            studentService.update(id, student, courseId);
            redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully.");
            return "redirect:/students";
        } catch (DataIntegrityViolationException ex) {
            bindingResult.rejectValue("email", "duplicate", "Email address must be unique.");
            model.addAttribute("courses", courseService.findAll());
            return "students/form";
        }
    }

    @GetMapping("/course-details")
    public String courseDetails(Model model) {
        model.addAttribute("details", studentService.findStudentCourseDetails());
        return "students/course-details";
    }

    private void restoreSelectedCourse(Student student, Long courseId) {
        if (courseId != null) {
            student.setCourse(courseService.findById(courseId));
        }
    }
}
