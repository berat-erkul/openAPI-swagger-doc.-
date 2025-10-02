package com.cydeo.controller;

import com.cydeo.dto.CourseDTO;
import com.cydeo.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/course")
public class CourseController_ResponseEntity {

    private final CourseService courseService;

    public CourseController_ResponseEntity(CourseService courseService) {
        this.courseService = courseService;
    }


    //localhost:8080/api/v2/course/all -> return all courses
    //I want to add 2 headers and change status code 202 Accepted
    @GetMapping("/all")
    public ResponseEntity<List<CourseDTO>> getAllCourses(){

        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .header("Version","Cydeo V2")
                .header("Operation","Get List Courses")
                .body(courseService.getCourses());
    }

    //localhost:8080/api/v2/course/:id
    //Status code 200
    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getCourseById(@PathVariable("id") Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(courseService.getCourseById(id));
    }

    //Get Courses based on Category
    //course/category/{name}
    //Status code 200
    @GetMapping("/category/{name}")
    public ResponseEntity<List<CourseDTO>> getCoursesByCategory(@PathVariable("name") String categoryName){
        //we need a business that filters courses by category name
        return ResponseEntity.ok(courseService.getCoursesByCategory(categoryName));

    }

    //course -> status code 201 , header -> Operation Create , body ->CourseDTO
    @PostMapping
    public ResponseEntity<CourseDTO> createCourse(@RequestBody CourseDTO courseDTO){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Operation","Create")
                .body(courseService.createCourse(courseDTO));
    }

    //localhost:8080/course/:id 1 2 3
    //Status code 204 No Content
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateCourseById(@PathVariable("id") Long id, @RequestBody CourseDTO courseDTO){

        courseService.updateCourse(id,courseDTO);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    //localhost:8080/course/:id 1 2 3
    //Status code 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourseById(@PathVariable("id") Long id){

        courseService.deleteCourseById(id);
        return ResponseEntity.noContent().build();
    }

}
