package com.cydeo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StudentController {


    @RequestMapping("/student")
    public String getStudentInfo(){

        //we are getting information from database for the user
        String studentName = "Harold";

        return "student/welcome.html";
    }

}
