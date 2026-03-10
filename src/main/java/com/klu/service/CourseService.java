package com.klu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.UserDetails;
import com.klu.repository.UseRepo;

@Service
public class CourseService {

    @Autowired
    private UseRepo repo;

    public UserDetails addCourse(UserDetails course) {
        return repo.save(course);
    }

    public List<UserDetails> getAllCourses() {
        return repo.findAll();
    }

    public Optional<UserDetails> getCourseById(Long id) {
        return repo.findById(id);
    }

    public UserDetails updateCourse(UserDetails course) {
        return repo.save(course);
    }

    public void deleteCourse(Long id) {
        repo.deleteById(id);
    }

    public List<UserDetails> searchByTitle(String title) {
        return repo.findByTitle(title);
    }
}