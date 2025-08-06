package com.student_service.studentservice.service;

import com.student_service.studentservice.client.CourseClient;
import com.student_service.studentservice.dto.Course;
import com.student_service.studentservice.dto.Rating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private CourseClient courseClient;

    public Course searchCourse(int courseId) {
        // Call the CourseClient to search for the course by ID
        return courseClient.course(courseId);
    }
    public List<Course> getAllCourses() {
        // Call the CourseClient to get all courses
        return courseClient.courses();
    }
    public Course submitRating(int courseId, Rating rating){
        return courseClient.submitRating(courseId,rating);
    }


}
