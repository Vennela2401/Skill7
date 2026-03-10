package com.klu.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.model.UserDetails;
import com.klu.service.CourseService;

@RestController
@RequestMapping("/courses")
public class UseController {

    @Autowired
    private CourseService service;

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody UserDetails course){
        UserDetails saved = service.addCourse(course);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserDetails>> getAllCourses(){
        return new ResponseEntity<>(service.getAllCourses(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable Long id){

        Optional<UserDetails> course = service.getCourseById(id);

        if(course.isPresent())
            return new ResponseEntity<>(course.get(), HttpStatus.OK);
        else
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    @PutMapping
    public ResponseEntity<?> updateCourse(@RequestBody UserDetails course){
        UserDetails updated = service.updateCourse(course);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id){

        Optional<UserDetails> course = service.getCourseById(id);

        if(course.isPresent()){
            service.deleteCourse(id);
            return new ResponseEntity<>("Course Deleted Successfully", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<List<UserDetails>> searchCourse(@PathVariable String title){
        return new ResponseEntity<>(service.searchByTitle(title), HttpStatus.OK);
    }
}