package com.student_service.studentservice.controller;

import com.student_service.studentservice.dto.Course;
import com.student_service.studentservice.dto.Rating;
import com.student_service.studentservice.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/search/{courseId}")
    public Course getStudentByCourseId(@PathVariable int courseId) {
        return studentService.searchCourse(courseId);
    }

    @GetMapping("/courses")
    public List<Course> getAllCourses() {
        return studentService.getAllCourses();
    }
    @PostMapping("/courses/{courseId}/ratings")
    public Course addRatingToCourse(@PathVariable int courseId, @RequestBody Rating rating) {
        return studentService.submitRating(courseId, rating);
    }

}
