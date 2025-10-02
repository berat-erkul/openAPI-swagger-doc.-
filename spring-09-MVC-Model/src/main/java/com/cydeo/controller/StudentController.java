package com.cydeo.controller;

import com.cydeo.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Controller
public class StudentController {

    @RequestMapping("/welcome")
    public String welcomePage(Model model){

        model.addAttribute("name","Harold");
        model.addAttribute("course","MVC");

        String studentName = "Mike";

        model.addAttribute("sName",studentName);

        int studentId = new Random().nextInt();

        model.addAttribute("id",studentId);

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);

        model.addAttribute("numbers",numbers);

        List<String> names = new ArrayList<>();

        names.add("Mike");
        names.add("Harold");
        names.add("John");

        model.addAttribute("names",names);

        Student student1 = new Student(1,"Mike","Smith");

        model.addAttribute("student",student1);

        return "student/welcome";
    }
}
