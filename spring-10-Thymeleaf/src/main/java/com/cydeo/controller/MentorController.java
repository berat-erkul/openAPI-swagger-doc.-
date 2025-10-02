package com.cydeo.controller;

import com.cydeo.model.Mentor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/mentor")
public class MentorController {

    //localhost:8080/mentor/register
    @GetMapping("/register")
    public String register(Model model){

        //provide empty object(Mentor) that you want user to fill
        model.addAttribute("mentor",new Mentor());

        //provide needed information for the dropdown(s)
        List<String> batchList = Arrays.asList("JD1","JD2","JD3","JD4");

        model.addAttribute("batchList",batchList);

        //create connection between form and empty object
        //get the filled object to our application

        return "mentor/mentor-register";
    }
    //localhost:8080/mentor/confirm
    @PostMapping("/confirm")
    public String submitForm(@ModelAttribute("mentor") Mentor mentor){

        System.out.println(mentor); //save it to the database

        return "redirect:/mentor/register";
    }


}
