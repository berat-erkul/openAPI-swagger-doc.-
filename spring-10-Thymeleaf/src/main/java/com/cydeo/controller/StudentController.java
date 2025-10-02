package com.cydeo.controller;

import com.cydeo.bootstrap.DataGenerator;
import com.cydeo.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {

    //localhost:8080/student/register
    @RequestMapping(value = "/register",method = RequestMethod.GET)
    @GetMapping("/register")
    public String register(Model model){
        List<Student> students = DataGenerator.createStudents();

        model.addAttribute("students",students);

        return "student/register";
    }

    //localhost:8080/student/welcome
    @RequestMapping(value = "/welcome",method = RequestMethod.POST)
    @PostMapping("/welcome")
    public String welcomePage(@RequestParam(required = false) String name){
        System.out.println(name);
        return "student/welcome";
    }
    //localhost:8080/student/student-list
    @RequestMapping("/student-list")
    public String getStudentList(Model model){

        model.addAttribute("studentList",DataGenerator.createStudents());

        return "student/student-list";
    }













}
