package com.cydeo.controller;


import com.cydeo.dto.CourseDTO;
import com.cydeo.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {

        private final CourseService courseService;

        public CourseController(CourseService courseService) {
            this.courseService = courseService;
        }

        //localhost:8080/course/all -> return all courses
        @GetMapping("/all")
        public List<CourseDTO> getAllCourses(){

            return courseService.getCourses();
        }

        //localhost:8080/course/1 2 3
        @GetMapping("/{id}")
        public CourseDTO getCourseById(@PathVariable("id") Long id){

            return courseService.getCourseById(id);
        }

        //localhost:8080/course
        @PostMapping
        public CourseDTO createCourse(@RequestBody CourseDTO courseDTO){

            return courseService.createCourse(courseDTO);
        }

        //localhost:8080/course/:id 1 2 3
        @PutMapping("/{id}")
        public void updateCourseById(@PathVariable("id") Long id, @RequestBody CourseDTO courseDTO){

            courseService.updateCourse(id,courseDTO);
        }

        //localhost:8080/course/:id 1 2 3
        @DeleteMapping("/{id}")
        public void deleteCourseById(@PathVariable("id") Long id){

            courseService.deleteCourseById(id);
        }


        //Get Courses based on Category
        //course/category/{name}

        @GetMapping("/category/{name}")
        public List<CourseDTO> getCoursesByCategory(@PathVariable("name") String categoryName){
            //we need a business that filters courses by category name
            return courseService.getCoursesByCategory(categoryName);

        }













}
