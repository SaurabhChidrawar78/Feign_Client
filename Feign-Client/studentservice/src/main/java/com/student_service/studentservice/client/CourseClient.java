package com.student_service.studentservice.client;


import com.student_service.studentservice.dto.Course;
import com.student_service.studentservice.dto.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "courseservice", url = "${application.services.course.url}")
public interface CourseClient {

    @GetMapping
    List<Course> courses();

    @GetMapping("/{id}")
    Course course(@PathVariable int id);

    @PostMapping("/{id}/ratings")
    Course submitRating(@PathVariable int id, @RequestBody Rating rating);
}
