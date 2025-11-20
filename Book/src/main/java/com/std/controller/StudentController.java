package com.std.controller;

import com.std.entity.Student;
import com.std.entity.MyStudentList;
import com.std.service.StudentService;
import com.std.service.MyStudentListService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @Autowired
    private MyStudentListService myStudentService;

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/student_register")
    public String studentRegister() {
        return "studentRegister";
    }

    @GetMapping("/students_list")
    public ModelAndView getAllStudents() {
        List<Student> list = service.getAllStudents();
        return new ModelAndView("students_list", "student", list);
    }

    @PostMapping("/save")
    public String addStudent(@ModelAttribute Student s) {
        service.save(s);
        return "redirect:/students_list";
    }

    @GetMapping("/my_students")
    public String getMyStudents(Model model) {
        List<MyStudentList> list = myStudentService.getAllMyStudents();
        model.addAttribute("student", list);
        return "myStudents";
    }

    @RequestMapping("/mylist/{id}")
    public String getMyList(@PathVariable("id") int id) {
        Student s = service.getStudentById(id);

        MyStudentList ms = new MyStudentList(
                s.getId(),
                s.getName(),
                s.getDepartment(),
                s.getAge(),
                s.getAddress(),
                s.getMobile()
        );

        myStudentService.saveMyStudents(ms);
        return "redirect:/my_students";
    }

    @RequestMapping("/editStudent/{id}")
    public String editStudent(@PathVariable("id") int id, Model model) {
        Student s = service.getStudentById(id);
        model.addAttribute("student", s);
        return "studentEdit";
    }

    @RequestMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable("id") int id) {
        service.deleteById(id);
        return "redirect:/students_list";
    }
    @RequestMapping("/deleteMyStudent/{id}")
    public String deleteMyStudent(@PathVariable("id") int id) {
        myStudentService.deleteById(id);
        return "redirect:/my_students";
    }

}
