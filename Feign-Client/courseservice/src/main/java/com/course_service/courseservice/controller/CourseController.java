    package com.course_service.courseservice.controller;

    import com.course_service.courseservice.dto.Course;
    import com.course_service.courseservice.dto.Rating;
    import com.course_service.courseservice.service.CourseService;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.*;

    @RestController
    @RequestMapping("/api/courses")
    public class CourseController {
        @Autowired
        private CourseService courseService;

        @GetMapping
        public ResponseEntity<List<Course>> getAllCourses() {
            List<Course> courses = courseService.getAllCourses();
            return ResponseEntity.ok(courses);
        }

        @GetMapping("/{id}")
        public ResponseEntity<Course> getCourseById(@PathVariable int id) {
            Optional<Course> course = courseService.getCourseById(id);
            return course.map(ResponseEntity::ok)
                         .orElseGet(() -> ResponseEntity.notFound().build());
        }

        @PostMapping("/{id}/ratings")
        public ResponseEntity<Course> addRatingToCourse(@PathVariable int id, @RequestBody Rating rating) {
            Optional<Course> updatedCourse = courseService.addRating(id,rating);
            return updatedCourse.map(ResponseEntity::ok)
                                .orElseGet(() -> ResponseEntity.notFound().build());
        }
    }
