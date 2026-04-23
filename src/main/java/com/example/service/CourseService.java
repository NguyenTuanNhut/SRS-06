package com.example.service;

import com.example.model.Course;
import com.example.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseByCode(String code) {
        return courseRepository.findByCode(code);
    }

    public List<Course> filterCourses(String level, Double maxPrice) {
        return courseRepository.filterCourses(level, maxPrice);
    }

    public void updateCourse(Course course) {
        courseRepository.update(course);
    }

    public boolean deleteCourse(String code) {
        return courseRepository.delete(code);
    }
}
