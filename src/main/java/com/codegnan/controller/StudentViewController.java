package com.codegnan.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.codegnan.dto.StudentDto;
import com.codegnan.exception.StudentNotFoundException;
import com.codegnan.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentViewController {

    private final StudentService ssr;

    public StudentViewController(StudentService ssr) {
        this.ssr = ssr;
    }

    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", ssr.findAllStudents());
        return "students";
    }

    @GetMapping("/add")
    public String addStudentPage(Model model) {
        model.addAttribute("student", new StudentDto());
        return "add-student";
    }

    @PostMapping("/add")
    public String saveStudent(@ModelAttribute("student") StudentDto student) {
        ssr.save(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String editStudentPage(@PathVariable Long id, Model model)
            throws StudentNotFoundException {
        model.addAttribute("student", ssr.findById(id));
        return "edit-student";
    }

    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @ModelAttribute("student") StudentDto studentDto)
            throws StudentNotFoundException {

        ssr.update(id, studentDto);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id)
            throws StudentNotFoundException {
        ssr.deleteById(id);
        return "redirect:/students";
    }
}
