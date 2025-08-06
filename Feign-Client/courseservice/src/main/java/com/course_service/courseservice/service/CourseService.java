package com.course_service.courseservice.service;

import com.course_service.courseservice.dto.Course;
import com.course_service.courseservice.dto.Rating;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final List<Course> COURSES = new ArrayList<>();

    @PostConstruct
    public void init() {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = new ClassPathResource("courses.json").getInputStream()) {
            Course[] courses = mapper.readValue(is, Course[].class);
            for (Course course : courses) {
                COURSES.add(course);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Optional<Course> getCourseById(int courseId) {
        return COURSES.stream().filter(course -> course.getId() == courseId).findFirst();
    }

    public List<Course> getAllCourses() {
        return COURSES;
    }

    public Optional<Course> addRating(int courseId, Rating rating) {
        Optional<Course> optionalCourse = getCourseById(courseId);
        optionalCourse.ifPresent(course -> course.getRatings().add(rating));
        return optionalCourse;
    }
}
