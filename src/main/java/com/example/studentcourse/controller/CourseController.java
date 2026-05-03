package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.service.CourseService;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "courses/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());
        return "courses/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("course") Course course,
                         BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "courses/form";
        }
        try {
            courseService.save(course);
            redirectAttributes.addFlashAttribute("successMessage", "Course created successfully.");
            return "redirect:/courses";
        } catch (DataIntegrityViolationException ex) {
            bindingResult.rejectValue("code", "duplicate", "Course code must be unique.");
            return "courses/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.findById(id));
        return "courses/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("course") Course course,
                         BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        course.setId(id);
        if (bindingResult.hasErrors()) {
            return "courses/form";
        }
        try {
            courseService.update(id, course);
            redirectAttributes.addFlashAttribute("successMessage", "Course updated successfully.");
            return "redirect:/courses";
        } catch (DataIntegrityViolationException ex) {
            bindingResult.rejectValue("code", "duplicate", "Course code must be unique.");
            return "courses/form";
        }
    }
}
